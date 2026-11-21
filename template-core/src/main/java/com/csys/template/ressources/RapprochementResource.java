package com.csys.template.ressources;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpSession;
import javax.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/rapprochement")
public class RapprochementResource {

    private static final String[] MODEL_FIELDS = {
        "reference", "libelle", "date_operation", "debit", "credit"
    };
    private static final String[] LEDGER_ID_FIELDS = {
        "datMvt", "codJou", "codEcr", "CodeSoc", "OrdLig"
    };

    private final JdbcTemplate jdbc;

    public RapprochementResource(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/donnees")
    public Map<String, Object> getData(HttpSession session) {
        String company = context(session, "SOCIETE_ACTIVE");
        String year = context(session, "EXERCICE_ACTIF");
        List<Map<String, Object>> accounts = jdbc.queryForList(
                "SELECT numCompteB AS code, COALESCE(desCompteB, numCompteB) AS label "
                + "FROM dbo.compteBancaire WHERE CodeSoc = ? ORDER BY numCompteB", company);
        List<String> accountCodes = new ArrayList<>();
        for (Map<String, Object> account : accounts) {
            accountCodes.add(String.valueOf(account.get("code")));
        }

        List<Map<String, Object>> ledger = jdbc.queryForList(
                "SELECT CONVERT(varchar(10), c.datMvt, 23) AS movementDate, c.codJou, c.codEcr, "
                + "c.CodeSoc, c.NumCpt, c.OrdLig, c.libMvt, c.refImp, "
                + "COALESCE(c.creCpt, 0) - COALESCE(c.debCpt, 0) AS amount, "
                + "COALESCE(e.codRap, '') AS matchCode "
                + "FROM dbo.CptMvtBr c LEFT JOIN dbo.Ent_Ecriture e "
                + "ON CONVERT(date, e.DatMvt) = c.datMvt AND e.CodJou = c.codJou AND e.CodEcr = c.codEcr AND e.CodeSoc = c.CodeSoc "
                + "WHERE c.CodeSoc = ? AND c.exercice = ? "
                + "AND c.NumCpt IN (SELECT numCompteB FROM dbo.compteBancaire WHERE CodeSoc = ?) "
                + "ORDER BY c.datMvt, c.codJou, c.codEcr, c.OrdLig", company, year, company);
        List<Map<String, Object>> bankRows = jdbc.queryForList(
                "SELECT CONVERT(varchar(10), [Date], 23) AS movementDate, CAST(code AS varchar(32)) AS movementId, "
                + "NumCpt, COALESCE(Mode_P, '') AS operation, COALESCE(Reference, '') AS reference, "
                + "Montant AS amount, COALESCE(isfraisBanc, 0) AS fee, COALESCE(Code_Inject, '') AS injection, "
                + "COALESCE(NULLIF(Lettre, '0'), '') AS letter, COALESCE(Rap, '0') AS matchCode "
                + "FROM dbo.Releve_Banque WHERE CodeSoc = ? AND Exercice = ? "
                + "AND NumCpt IN (SELECT numCompteB FROM dbo.compteBancaire WHERE CodeSoc = ?) "
                + "ORDER BY [Date], code", company, year, company);
        List<Map<String, Object>> injections = jdbc.queryForList(
                "SELECT Code_Inject AS injection, NumCpt, CONVERT(varchar(10), Date_Inject, 23) AS injectionDate, "
                + "COALESCE(User_Inject, '') AS userName, CONVERT(varchar(10), date_du, 23) AS startDate, "
                + "CONVERT(varchar(10), date_au, 23) AS endDate "
                + "FROM dbo.Releve_Entete WHERE CodeSoc = ? AND sd = 0 "
                + "AND YEAR(COALESCE(Mois_Inject, Date_Inject)) = ? "
                + "AND NumCpt IN (SELECT numCompteB FROM dbo.compteBancaire WHERE CodeSoc = ?) "
                + "ORDER BY Date_Inject DESC, Code_Inject", company, year, company);
        List<Map<String, Object>> reconciliations = jdbc.queryForList(
                "SELECT CodeRap AS reconciliationId, NumCPt, CONVERT(varchar(10), DateC, 23) AS reconciliationDate, "
                + "COALESCE(MntC, 0) AS accountingAmount, COALESCE(MntB, 0) AS bankAmount "
                + "FROM dbo.Rapprochement WHERE Exercice = ? "
                + "AND NumCPt IN (SELECT numCompteB FROM dbo.compteBancaire WHERE CodeSoc = ?) "
                + "ORDER BY Num, CodeRap", year, company);
        List<Map<String, Object>> motifs = jdbc.queryForList(
                "SELECT CAST(code AS varchar(32)) AS code, DescriptMotif AS label "
                + "FROM dbo.MotifDiffMntRapproch WHERE CodeSoc = ? OR CodeSoc IS NULL ORDER BY code", company);
        List<Map<String, Object>> modelRows = jdbc.queryForList(
                "SELECT Banque, indexColonne, indexColonneExtrait FROM dbo.prmExtrait WHERE CodeSoc = ?", company);
        List<Map<String, Object>> openingRows = jdbc.queryForList(
                "SELECT NumCpt, CONVERT(varchar(10), COALESCE(date_du, Date_Inject), 23) AS openingDate, Solde "
                + "FROM dbo.Releve_Entete WHERE CodeSoc = ? AND sd = 1", company);

        for (Map<String, Object> row : ledger) {
            String id = ledgerId(row);
            row.put("id", id);
            row.put("bank", row.get("NumCpt"));
            row.put("libelle", row.get("libMvt"));
            row.put("date", row.get("movementDate"));
            row.put("ref", row.get("refImp"));
            row.put("montant", ((BigDecimal) row.get("amount")).doubleValue());
            row.put("status", openMatch(row.get("matchCode")) ? "open" : "matched");
            row.put("matchId", row.get("matchCode"));
        }
        for (Map<String, Object> row : bankRows) {
            row.put("id", String.valueOf(row.get("movementId")));
            row.put("bank", row.get("NumCpt"));
            row.put("op", row.get("operation"));
            row.put("date", row.get("movementDate"));
            row.put("ref", row.get("reference"));
            row.put("montant", ((BigDecimal) row.get("amount")).doubleValue());
            row.put("frais", row.get("fee"));
            row.put("inj", row.get("injection"));
            row.put("status", openMatch(row.get("matchCode")) ? "open" : "matched");
            row.put("lettre", row.get("letter"));
            row.put("matchId", row.get("matchCode"));
        }
        for (Map<String, Object> row : injections) {
            row.put("n", row.get("injection"));
            row.put("bank", row.get("NumCpt"));
            row.put("dateInj", row.get("injectionDate"));
            row.put("user", row.get("userName"));
            row.put("du", row.get("startDate"));
            row.put("au", row.get("endDate"));
        }

        Map<String, Map<String, Object>> ledgerByMatch = indexByMatch(ledger);
        Map<String, Map<String, Object>> bankByMatch = indexByMatch(bankRows);
        List<Map<String, Object>> matches = new ArrayList<>();
        for (Map<String, Object> row : reconciliations) {
            String code = String.valueOf(row.get("reconciliationId"));
            List<String> accIds = ledgerByMatch.containsKey(code)
                    ? (List<String>) ledgerByMatch.get(code).get("ids") : new ArrayList<>();
            List<String> bankIds = bankByMatch.containsKey(code)
                    ? (List<String>) bankByMatch.get(code).get("ids") : new ArrayList<>();
            Map<String, Object> match = new LinkedHashMap<>();
            match.put("id", code);
            match.put("date", row.get("reconciliationDate"));
            match.put("bank", row.get("NumCPt"));
            match.put("accIds", accIds);
            match.put("bnkIds", bankIds);
            match.put("ecart", ((BigDecimal) row.get("accountingAmount")).doubleValue()
                    - ((BigDecimal) row.get("bankAmount")).doubleValue());
            match.put("motif", "");
            matches.add(match);
        }

        Map<String, Map<String, Object>> models = new HashMap<>();
        for (String code : accountCodes) {
            Map<String, Object> model = new LinkedHashMap<>();
            model.put("sep", "auto");
            model.put("pos", new int[]{1, 2, 3, 4, 5});
            models.put(code, model);
        }
        for (Map<String, Object> row : modelRows) {
            Map<String, Object> model = models.get(String.valueOf(row.get("Banque")));
            if (model == null) {
                continue;
            }
            int[] positions = (int[]) model.get("pos");
            int index = modelIndex(String.valueOf(row.get("indexColonne")));
            if (index >= 0) {
                positions[index] = Integer.parseInt(String.valueOf(row.get("indexColonneExtrait")));
            }
        }
        Map<String, Map<String, Object>> openingBalances = new HashMap<>();
        for (Map<String, Object> row : openingRows) {
            BigDecimal balance = (BigDecimal) row.get("Solde");
            Map<String, Object> opening = new LinkedHashMap<>();
            opening.put("date", row.get("openingDate"));
            opening.put("d", balance.signum() < 0 ? balance.abs().toPlainString() : "");
            opening.put("c", balance.signum() >= 0 ? balance.toPlainString() : "");
            openingBalances.put(String.valueOf(row.get("NumCpt")), opening);
        }

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("banks", accounts);
        result.put("acc", ledger);
        result.put("bnk", bankRows);
        result.put("injections", injections);
        result.put("matches", matches);
        result.put("motifs", motifs);
        result.put("models", models);
        result.put("soldes", openingBalances);
        result.put("seq", new LinkedHashMap<String, Integer>());
        return result;
    }

    @PutMapping("/modele")
    @Transactional
    public void saveModel(@Valid @RequestBody ModelRequest request, HttpSession session) {
        String company = context(session, "SOCIETE_ACTIVE");
        requireAccount(company, request.bank);
        if (request.pos == null || request.pos.length != MODEL_FIELDS.length) {
            throw badRequest("Le modèle d’extrait est incomplet.");
        }
        jdbc.update("DELETE FROM dbo.prmExtrait WHERE CodeSoc = ? AND Banque = ?", company, request.bank);
        for (int i = 0; i < MODEL_FIELDS.length; i++) {
            int position = request.pos[i];
            if (position < 1 || position > 9) {
                throw badRequest("Les colonnes du modèle doivent être comprises entre 1 et 9.");
            }
            jdbc.update("INSERT INTO dbo.prmExtrait (indexColonne, indexColonneExtrait, Banque, CodeSoc) VALUES (?, ?, ?, ?)",
                    MODEL_FIELDS[i], String.valueOf(position), request.bank, company);
        }
    }

    @DeleteMapping("/mouvements")
    @Transactional
    public void deleteMovements(@Valid @RequestBody IdsRequest request, HttpSession session) {
        String company = context(session, "SOCIETE_ACTIVE");
        String year = context(session, "EXERCICE_ACTIF");
        if (request.ids == null || request.ids.isEmpty()) {
            throw badRequest("Aucun mouvement sélectionné.");
        }
        for (Long id : request.ids) {
            int deleted = jdbc.update("DELETE FROM dbo.Releve_Banque WHERE code = ? AND CodeSoc = ? "
                    + "AND Exercice = ? AND COALESCE(Rap, '0') = '0'", id, company, year);
            if (deleted == 0) {
                throw new ResponseStatusException(HttpStatus.CONFLICT,
                        "Un mouvement est introuvable ou déjà rapproché.");
            }
        }
    }

    @PutMapping("/solde")
    @Transactional
    public void saveOpeningBalance(@Valid @RequestBody OpeningBalanceRequest request, HttpSession session) {
        String company = context(session, "SOCIETE_ACTIVE");
        requireAccount(company, request.bank);
        LocalDate date = parseDate(request.date);
        BigDecimal debit = amount(request.debit);
        BigDecimal credit = amount(request.credit);
        if (debit.signum() > 0 && credit.signum() > 0) {
            throw badRequest("Le solde de départ doit être au débit ou au crédit, pas les deux.");
        }
        BigDecimal balance = credit.subtract(debit);
        String user = currentUser(10);
        int updated = jdbc.update("UPDATE dbo.Releve_Entete SET Date_Inject = ?, Mois_Inject = ?, Solde = ?, "
                + "User_Inject = ?, date_du = ?, date_au = ? WHERE CodeSoc = ? AND NumCpt = ? AND sd = 1",
                java.sql.Date.valueOf(date), java.sql.Date.valueOf(date.withDayOfMonth(1)), balance,
                user, java.sql.Date.valueOf(date), java.sql.Date.valueOf(date), company, request.bank);
        if (updated == 0) {
            String code = nextOpeningBalanceCode(company);
            jdbc.update("INSERT INTO dbo.Releve_Entete "
                    + "(Code_Inject, Date_Inject, NumCpt, Mois_Inject, Solde, User_Inject, sd, CodeSoc, date_du, date_au, CodeTier) "
                    + "VALUES (?, GETDATE(), ?, ?, ?, ?, 1, ?, ?, ?, '')",
                    code, request.bank, java.sql.Date.valueOf(date.withDayOfMonth(1)), balance, user,
                    company, java.sql.Date.valueOf(date), java.sql.Date.valueOf(date));
        }
    }

    @PostMapping("/injections")
    @Transactional
    public Map<String, String> importStatement(@Valid @RequestBody ImportRequest request, HttpSession session) {
        String company = context(session, "SOCIETE_ACTIVE");
        int year = parseYear(context(session, "EXERCICE_ACTIF"));
        requireAccount(company, request.bank);
        if (request.lines == null || request.lines.isEmpty()) {
            throw badRequest("L’extrait ne contient aucune ligne.");
        }
        LocalDate start = parseDate(request.startDate);
        LocalDate end = parseDate(request.endDate);
        if (start.isAfter(end) || start.getYear() != year || end.getYear() != year) {
            throw badRequest("La période de l’extrait ne correspond pas à l’exercice actif.");
        }
        String user = currentUser(10);
        Long next = jdbc.queryForObject("SELECT COALESCE(MAX(TRY_CONVERT(bigint, Code_Inject)), 0) + 1 "
                + "FROM dbo.Releve_Entete WITH (UPDLOCK, HOLDLOCK) WHERE CodeSoc = ?", Long.class, company);
        if (next == null || next < 1 || Long.toString(next).length() > 10) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La séquence des injections est saturée.");
        }
        String injectionCode = String.format("%05d", next);
        jdbc.update("INSERT INTO dbo.Releve_Entete "
                + "(Code_Inject, Date_Inject, NumCpt, Mois_Inject, Solde, User_Inject, sd, CodeSoc, date_du, date_au, CodeTier) "
                + "VALUES (?, GETDATE(), ?, ?, ?, ?, 0, ?, ?, ?, '')",
                injectionCode, request.bank, java.sql.Date.valueOf(start.withDayOfMonth(1)),
                amount(request.balance), user, company, java.sql.Date.valueOf(start), java.sql.Date.valueOf(end));
        for (ImportLine line : request.lines) {
            LocalDate movementDate = parseDate(line.date);
            if (movementDate.isBefore(start) || movementDate.isAfter(end) || movementDate.getYear() != year) {
                throw badRequest("Une opération se trouve hors de la période d’extrait.");
            }
            BigDecimal debit = amount(line.debit);
            BigDecimal credit = amount(line.credit);
            if (debit.signum() > 0 && credit.signum() > 0) {
                throw badRequest("Une ligne d’extrait ne peut pas contenir un débit et un crédit simultanément.");
            }
            insertBankMovement(company, year, request.bank, injectionCode, line.reference,
                    line.label, credit.subtract(debit), false, user, movementDate);
        }
        Map<String, String> response = new HashMap<>();
        response.put("code", injectionCode);
        return response;
    }

    @DeleteMapping("/injections/{code}")
    @Transactional
    public void cancelInjection(@PathVariable String code, HttpSession session) {
        String company = context(session, "SOCIETE_ACTIVE");
        Integer matched = jdbc.queryForObject("SELECT COUNT(*) FROM dbo.Releve_Banque "
                + "WHERE CodeSoc = ? AND Code_Inject = ? AND COALESCE(Rap, '0') <> '0'", Integer.class, company, code);
        if (matched != null && matched > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "L’injection contient des mouvements rapprochés.");
        }
        int deleted = jdbc.update("DELETE FROM dbo.Releve_Entete WHERE CodeSoc = ? AND Code_Inject = ? AND sd = 0", company, code);
        if (deleted == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Injection introuvable.");
        }
        jdbc.update("DELETE FROM dbo.Releve_Banque WHERE CodeSoc = ? AND Code_Inject = ?", company, code);
    }

    @PostMapping("/mouvements")
    @Transactional
    public void createMovement(@Valid @RequestBody MovementRequest request, HttpSession session) {
        String company = context(session, "SOCIETE_ACTIVE");
        int year = parseYear(context(session, "EXERCICE_ACTIF"));
        requireAccount(company, request.bank);
        validateMovement(request, year);
        insertBankMovement(company, year, request.bank, "", request.reference, request.operation,
                signedAmount(request.amount, request.direction), request.fee, currentUser(),
                parseDate(request.date));
    }

    @PutMapping("/mouvements/{id}")
    @Transactional
    public void updateMovement(@PathVariable long id, @Valid @RequestBody MovementRequest request, HttpSession session) {
        String company = context(session, "SOCIETE_ACTIVE");
        int year = parseYear(context(session, "EXERCICE_ACTIF"));
        validateMovement(request, year);
        requireAccount(company, request.bank);
        int updated = jdbc.update("UPDATE dbo.Releve_Banque SET [Date] = ?, Mode_P = ?, Montant = ?, "
                + "Reference = ?, libelle = ?, Sens = ?, isfraisBanc = ? "
                + "WHERE code = ? AND CodeSoc = ? AND NumCpt = ? AND Exercice = ? AND COALESCE(Rap, '0') = '0'",
                java.sql.Date.valueOf(parseDate(request.date)), request.operation,
                signedAmount(request.amount, request.direction), request.reference, request.operation,
                "enc".equals(request.direction) ? "E" : "S", request.fee, id, company, request.bank, String.valueOf(year));
        if (updated == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Mouvement introuvable ou déjà rapproché.");
        }
    }

    @DeleteMapping("/mouvements/{id}")
    @Transactional
    public void deleteMovement(@PathVariable long id, HttpSession session) {
        String company = context(session, "SOCIETE_ACTIVE");
        int deleted = jdbc.update("DELETE FROM dbo.Releve_Banque WHERE code = ? AND CodeSoc = ? "
                + "AND Exercice = ? AND COALESCE(Rap, '0') = '0'",
                id, company, context(session, "EXERCICE_ACTIF"));
        if (deleted == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Mouvement introuvable ou déjà rapproché.");
        }
    }

    @PutMapping("/mouvements/frais")
    @Transactional
    public void markFees(@Valid @RequestBody FeeRequest request, HttpSession session) {
        String company = context(session, "SOCIETE_ACTIVE");
        if (request.ids == null || request.ids.isEmpty()) {
            throw badRequest("Aucun mouvement sélectionné.");
        }
        for (Long id : request.ids) {
            int updated = jdbc.update("UPDATE dbo.Releve_Banque SET isfraisBanc = ? "
                    + "WHERE code = ? AND CodeSoc = ? AND Exercice = ?",
                    request.fee, id, company, context(session, "EXERCICE_ACTIF"));
            if (updated == 0) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Un mouvement sélectionné est introuvable.");
            }
        }
    }

    @PutMapping("/mouvements/lettre")
    @Transactional
    public void setLetter(@Valid @RequestBody LetterRequest request, HttpSession session) {
        String company = context(session, "SOCIETE_ACTIVE");
        if (request.ids == null || request.ids.isEmpty() || request.letter == null || request.letter.length() > 10) {
            throw badRequest("La lettre ou la sélection est invalide.");
        }
        for (Long id : request.ids) {
            int updated = jdbc.update("UPDATE dbo.Releve_Banque SET Lettre = ? "
                    + "WHERE code = ? AND CodeSoc = ? AND Exercice = ?",
                    request.letter.isEmpty() ? "0" : request.letter, id, company, context(session, "EXERCICE_ACTIF"));
            if (updated == 0) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Un mouvement sélectionné est introuvable.");
            }
        }
    }

    @PostMapping("/rapprochements")
    @Transactional
    public Map<String, String> reconcile(@Valid @RequestBody MatchRequest request, HttpSession session) {
        String company = context(session, "SOCIETE_ACTIVE");
        String year = context(session, "EXERCICE_ACTIF");
        requireAccount(company, request.bank);
        if (request.accIds == null || request.accIds.isEmpty() || request.bnkIds == null || request.bnkIds.isEmpty()) {
            throw badRequest("Sélection comptable et bancaire requise.");
        }
        if (new HashSet<>(request.accIds).size() != request.accIds.size()
                || new HashSet<>(request.bnkIds).size() != request.bnkIds.size()) {
            throw badRequest("La sélection contient des mouvements en double.");
        }
        for (String id : request.accIds) {
            if (id == null || id.trim().isEmpty()) {
                throw badRequest("Identifiant d’écriture comptable invalide.");
            }
        }
        for (Long id : request.bnkIds) {
            if (id == null || id <= 0) {
                throw badRequest("Identifiant d’opération bancaire invalide.");
            }
        }
        List<Map<String, Object>> accounting = new ArrayList<>();
        for (String id : request.accIds) {
            String[] key = decodeLedgerId(id);
            List<Map<String, Object>> rows = jdbc.queryForList(
                    "SELECT CONVERT(varchar(10), c.datMvt, 23) AS movementDate,c.codJou,c.codEcr,c.libMvt,c.refImp,"
                    + "COALESCE(c.creCpt,0)-COALESCE(c.debCpt,0) AS amount,COALESCE(e.codRap,'') AS matchCode "
                    + "FROM dbo.CptMvtBr c LEFT JOIN dbo.Ent_Ecriture e "
                    + "ON CONVERT(date,e.DatMvt)=c.datMvt AND e.CodJou=c.codJou AND e.CodEcr=c.codEcr AND e.CodeSoc=c.CodeSoc "
                    + "WHERE c.datMvt=? AND c.codJou=? AND c.codEcr=? AND c.CodeSoc=? "
                    + "AND c.OrdLig=? AND c.NumCpt=? AND c.exercice=?",
                    java.sql.Date.valueOf(LocalDate.parse(key[0])), key[1], key[2], company, key[4], request.bank, year);
            if (rows.size() != 1 || !openMatch(rows.get(0).get("matchCode"))) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Une écriture comptable n’est plus disponible.");
            }
            accounting.add(rows.get(0));
        }
        List<Map<String, Object>> bank = new ArrayList<>();
        for (Long id : request.bnkIds) {
            List<Map<String, Object>> rows = jdbc.queryForList(
                    "SELECT CAST(code AS varchar(32)) AS movementId,CONVERT(varchar(10),[Date],23) AS movementDate,"
                    + "COALESCE(Mode_P,'') AS mode,COALESCE(Reference,'') AS reference,COALESCE(libelle,'') AS label,"
                    + "Montant AS amount,COALESCE(Rap,'0') AS matchCode FROM dbo.Releve_Banque "
                    + "WHERE code=? AND CodeSoc=? AND NumCpt=? AND Exercice=?",
                    id, company, request.bank, year);
            if (rows.size() != 1 || !openMatch(rows.get(0).get("matchCode"))) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Une opération bancaire n’est plus disponible.");
            }
            bank.add(rows.get(0));
        }
        BigDecimal accountingTotal = accounting.stream()
                .map(row -> (BigDecimal) row.get("amount")).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal bankTotal = bank.stream()
                .map(row -> (BigDecimal) row.get("amount")).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal difference = accountingTotal.subtract(bankTotal);
        if (difference.signum() != 0 && (request.motifCode == null || request.motifCode.isEmpty())) {
            throw badRequest("Un motif est obligatoire pour valider un écart.");
        }
        if (difference.signum() != 0) {
            Integer motifCount = jdbc.queryForObject("SELECT COUNT(*) FROM dbo.MotifDiffMntRapproch "
                    + "WHERE CAST(code AS varchar(32)) = ? AND (CodeSoc = ? OR CodeSoc IS NULL)",
                    Integer.class, request.motifCode, company);
            if (motifCount == null || motifCount == 0) {
                throw badRequest("Le motif sélectionné est introuvable.");
            }
        }
        String code = nextReconciliationCode();
        Map<String, Object> firstAccounting = accounting.get(0);
        Map<String, Object> firstBank = bank.get(0);
        jdbc.update("INSERT INTO dbo.Rapprochement "
                + "(CodeRap,DateC,PieceC,LibelleC,DateB,PieceB,ModeB,Montant,CodJou,NumCPt,Exercice,"
                + "Mode_PC,ReferenceC,MntC,Mode_PB,ReferenceB,MntB,CptBan,UserID) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,0)",
                code, java.sql.Date.valueOf(LocalDate.parse(String.valueOf(firstAccounting.get("movementDate")))),
                join(accounting, "codEcr", 50), join(accounting, "libMvt", 50),
                java.sql.Date.valueOf(LocalDate.parse(String.valueOf(firstBank.get("movementDate")))),
                join(bank, "movementId", 50), join(bank, "mode", 50), difference.abs(),
                firstAccounting.get("codJou"), request.bank, year, "",
                join(accounting, "refImp", 20), accountingTotal, "",
                join(bank, "reference", 20), bankTotal, request.bank);
        for (Long id : request.bnkIds) {
            int updated = jdbc.update("UPDATE dbo.Releve_Banque SET Rap = ? WHERE code = ? AND CodeSoc = ? AND NumCpt = ? "
                    + "AND Exercice = ? AND COALESCE(Rap, '0') = '0'",
                    code, id, company, request.bank, year);
            if (updated != 1) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Impossible de marquer une opération bancaire.");
            }
        }
        for (String id : request.accIds) {
            String[] key = decodeLedgerId(id);
            int updated = jdbc.update("UPDATE dbo.Ent_Ecriture SET codRap = ? "
                    + "WHERE CONVERT(date, DatMvt) = ? AND CodJou = ? AND CodEcr = ? AND CodeSoc = ? AND COALESCE(codRap,'') IN ('','0')",
                    code, java.sql.Date.valueOf(LocalDate.parse(key[0])), key[1], key[2], company);
            if (updated == 0) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Impossible de marquer une écriture comptable.");
            }
        }
        Map<String, String> response = new HashMap<>();
        response.put("code", code);
        return response;
    }

    @DeleteMapping("/rapprochements/{bank}/{code}")
    @Transactional
    public void undoReconciliation(@PathVariable String bank, @PathVariable String code, HttpSession session) {
        String company = context(session, "SOCIETE_ACTIVE");
        String year = context(session, "EXERCICE_ACTIF");
        List<Map<String, Object>> rows = jdbc.queryForList(
                "SELECT NumCPt FROM dbo.Rapprochement WHERE CodeRap = ? AND Exercice = ? AND NumCPt = ? "
                + "AND NumCPt IN (SELECT numCompteB FROM dbo.compteBancaire WHERE CodeSoc = ?)",
                code, year, bank, company);
        if (rows.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Rapprochement introuvable.");
        }
        jdbc.update("UPDATE dbo.Releve_Banque SET Rap = '0' WHERE CodeSoc = ? AND Exercice = ? AND Rap = ? AND NumCpt = ?",
                company, year, code, bank);
        jdbc.update("UPDATE dbo.Ent_Ecriture SET codRap = '' WHERE codRap = ? AND CodeSoc = ?", code, company);
        jdbc.update("DELETE FROM dbo.Rapprochement WHERE CodeRap = ? AND Exercice = ? AND NumCPt = ?", code, year, bank);
    }

    @PostMapping("/motifs")
    @Transactional
    public void createMotif(@Valid @RequestBody MotifRequest request, HttpSession session) {
        String company = context(session, "SOCIETE_ACTIVE");
        String label = requiredText(request.label, "Le libellé du motif est requis.");
        if (label.length() > 150) {
            throw badRequest("Le libellé du motif dépasse la longueur admise par COMPTATIZ.");
        }
        jdbc.update("INSERT INTO dbo.MotifDiffMntRapproch (DescriptMotif, CodeSoc, userCreation, dateCreation) "
                + "VALUES (?, ?, ?, GETDATE())", label, company, currentUser(30));
    }

    @PutMapping("/motifs/{code}")
    @Transactional
    public void updateMotif(@PathVariable long code, @Valid @RequestBody MotifRequest request, HttpSession session) {
        String label = requiredText(request.label, "Le libellé du motif est requis.");
        if (label.length() > 150) {
            throw badRequest("Le libellé du motif dépasse la longueur admise par COMPTATIZ.");
        }
        int updated = jdbc.update("UPDATE dbo.MotifDiffMntRapproch SET DescriptMotif = ?, userCreation = ?, "
                + "dateCreation = GETDATE() WHERE code = ? AND CodeSoc = ?",
                label, currentUser(30), code, context(session, "SOCIETE_ACTIVE"));
        if (updated == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Motif introuvable.");
        }
    }

    @DeleteMapping("/motifs/{code}")
    @Transactional
    public void deleteMotif(@PathVariable long code, HttpSession session) {
        int deleted = jdbc.update("DELETE FROM dbo.MotifDiffMntRapproch WHERE code = ? AND CodeSoc = ?",
                code, context(session, "SOCIETE_ACTIVE"));
        if (deleted == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Motif introuvable.");
        }
    }

    private void insertBankMovement(String company, int year, String bank, String injection,
                                    String reference, String label, BigDecimal amount, boolean fee,
                                    String user, LocalDate date) {
        if (user.length() > 10) {
            throw badRequest("L’identifiant utilisateur dépasse 10 caractères, la limite de COMPTATIZ.");
        }
        if (reference != null && reference.length() > 50) {
            throw badRequest("La référence dépasse 50 caractères, la limite de COMPTATIZ.");
        }
        if (label != null && label.length() > 50) {
            throw badRequest("Le libellé dépasse 50 caractères, la limite de COMPTATIZ.");
        }
        jdbc.update("INSERT INTO dbo.Releve_Banque "
                + "([Date],Mode_P,Montant,Rap,NumCpt,Exercice,CptBan,Reference,TypMvt,Lettre,NatLet,TypeLet,"
                + "libelle,CodeSoc,Code_Inject,isfraisBanc,UserName,NumVir,CodeTier) "
                + "VALUES (?,?,?,'0',?,?,?,?,'I','0','','',?,?,?, ?,?,?, '', '')",
                java.sql.Date.valueOf(date), label, amount, bank, String.valueOf(year), bank,
                reference == null ? "" : reference, label == null ? "" : label,
                company, injection, fee, user);
    }

    private void validateMovement(MovementRequest request, int year) {
        String operation = requiredText(request.operation, "Le libellé de l’opération est requis.");
        if (operation.length() > 50) {
            throw badRequest("Le libellé de l’opération dépasse 50 caractères, la limite de COMPTATIZ.");
        }
        if (request.reference != null && request.reference.length() > 50) {
            throw badRequest("La référence dépasse 50 caractères, la limite de COMPTATIZ.");
        }
        LocalDate date = parseDate(request.date);
        if (date.getYear() != year) {
            throw badRequest("La date de l’opération ne correspond pas à l’exercice actif.");
        }
        if (request.amount == null || request.amount.signum() <= 0) {
            throw badRequest("Le montant doit être supérieur à zéro.");
        }
        if (!"enc".equals(request.direction) && !"dec".equals(request.direction)) {
            throw badRequest("Le sens de l’opération est invalide.");
        }
    }

    private BigDecimal signedAmount(BigDecimal amount, String direction) {
        BigDecimal value = amount(amount);
        return "dec".equals(direction) ? value.negate() : value;
    }

    private BigDecimal amount(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }

    private LocalDate parseDate(String value) {
        try {
            return LocalDate.parse(value);
        } catch (RuntimeException exception) {
            throw badRequest("Date invalide.");
        }
    }

    private int parseYear(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            throw badRequest("Exercice invalide.");
        }
    }

    private void requireAccount(String company, String account) {
        if (account == null || account.length() > 10) {
            throw badRequest("Le code du compte doit contenir au maximum 10 caractères pour COMPTATIZ.");
        }
        Integer count = jdbc.queryForObject("SELECT COUNT(*) FROM dbo.compteBancaire WHERE CodeSoc = ? AND numCompteB = ?",
                Integer.class, company, account);
        if (count == null || count == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Compte bancaire introuvable.");
        }
    }

    private String context(HttpSession session, String key) {
        Object value = session.getAttribute(key);
        if (!(value instanceof String) || ((String) value).trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le contexte société/exercice est absent.");
        }
        return ((String) value).trim();
    }

    private String currentUser() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    private String currentUser(int maxLength) {
        String user = currentUser();
        if (user.length() > maxLength) {
            throw badRequest("L’identifiant utilisateur dépasse " + maxLength + " caractères, la limite de COMPTATIZ.");
        }
        return user;
    }

    private String requiredText(String value, String message) {
        if (value == null || value.trim().isEmpty()) {
            throw badRequest(message);
        }
        return value.trim();
    }

    private ResponseStatusException badRequest(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }

    private String ledgerId(Map<String, Object> row) {
        String value = String.join("\n",
                String.valueOf(row.get("movementDate")),
                String.valueOf(row.get("codJou")),
                String.valueOf(row.get("codEcr")),
                String.valueOf(row.get("CodeSoc")),
                String.valueOf(row.get("OrdLig")));
        return Base64.getUrlEncoder().withoutPadding().encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    private String[] decodeLedgerId(String id) {
        try {
            String[] fields = new String(Base64.getUrlDecoder().decode(id), StandardCharsets.UTF_8).split("\n", -1);
            if (fields.length != LEDGER_ID_FIELDS.length) {
                throw badRequest("Identifiant d’écriture comptable invalide.");
            }
            return fields;
        } catch (IllegalArgumentException exception) {
            throw badRequest("Identifiant d’écriture comptable invalide.");
        }
    }

    private boolean openMatch(Object matchCode) {
        return matchCode == null || String.valueOf(matchCode).isEmpty() || "0".equals(String.valueOf(matchCode));
    }

    private String nextReconciliationCode() {
        Long next = jdbc.queryForObject("SELECT COALESCE(MAX(TRY_CONVERT(bigint, CodeRap)), 0) + 1 "
                + "FROM dbo.Rapprochement WITH (UPDLOCK, HOLDLOCK)", Long.class);
        if (next == null || next < 1 || next > 9999) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La séquence de rapprochement est saturée.");
        }
        return String.format("%04d", next);
    }

    private String nextOpeningBalanceCode(String company) {
        Long next = jdbc.queryForObject("SELECT COALESCE(MAX(TRY_CONVERT(bigint, SUBSTRING(Code_Inject, 3, 8))), 0) + 1 "
                + "FROM dbo.Releve_Entete WITH (UPDLOCK, HOLDLOCK) "
                + "WHERE CodeSoc = ? AND Code_Inject LIKE 'SD%'", Long.class, company);
        if (next == null || next > 99999999) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La séquence des soldes de départ est saturée.");
        }
        return String.format("SD%08d", next);
    }

    private Map<String, Map<String, Object>> indexByMatch(List<Map<String, Object>> rows) {
        Map<String, Map<String, Object>> index = new HashMap<>();
        for (Map<String, Object> row : rows) {
            String code = String.valueOf(row.get("matchCode"));
            if (openMatch(code)) {
                continue;
            }
            Map<String, Object> group = index.computeIfAbsent(code, ignored -> {
                Map<String, Object> value = new HashMap<>();
                value.put("ids", new ArrayList<String>());
                return value;
            });
            ((List<String>) group.get("ids")).add(String.valueOf(row.get("id")));
        }
        return index;
    }

    private int modelIndex(String field) {
        for (int i = 0; i < MODEL_FIELDS.length; i++) {
            if (MODEL_FIELDS[i].equals(field)) {
                return i;
            }
        }
        return -1;
    }

    private String join(List<Map<String, Object>> rows, String key, int maxLength) {
        StringBuilder result = new StringBuilder();
        for (Map<String, Object> row : rows) {
            String value = String.valueOf(row.get(key) == null ? "" : row.get(key));
            if (value.isEmpty()) {
                continue;
            }
            if (result.length() > 0) {
                result.append("; ");
            }
            if (result.length() + value.length() > maxLength) {
                throw badRequest("La sélection dépasse la capacité de stockage du rapprochement.");
            }
            result.append(value);
        }
        return result.toString();
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ModelRequest {
        public String bank;
        public String separator;
        public int[] pos;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class OpeningBalanceRequest {
        public String bank;
        public String date;
        public BigDecimal debit;
        public BigDecimal credit;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ImportRequest {
        public String bank;
        public String startDate;
        public String endDate;
        public BigDecimal balance;
        public List<ImportLine> lines;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ImportLine {
        public String date;
        public String reference;
        public String label;
        public BigDecimal debit;
        public BigDecimal credit;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class MovementRequest {
        public String bank;
        public String operation;
        public String date;
        public String reference;
        public BigDecimal amount;
        public String direction;
        public boolean fee;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class FeeRequest {
        public List<Long> ids;
        public boolean fee;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class IdsRequest {
        public List<Long> ids;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class LetterRequest {
        public List<Long> ids;
        public String letter;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class MatchRequest {
        public String bank;
        public List<String> accIds;
        public List<Long> bnkIds;
        public String motifCode;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class MotifRequest {
        public String label;
    }
}
