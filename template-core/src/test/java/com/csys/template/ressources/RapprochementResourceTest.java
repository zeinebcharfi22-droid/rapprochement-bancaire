package com.csys.template.ressources;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpSession;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

class RapprochementResourceTest {

    @AfterEach
    void clearSecurityContext() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void identifiesAccountingLinesByOrderNumber() {
        RecordingJdbcTemplate jdbc = new RecordingJdbcTemplate();
        RapprochementResource resource = new RapprochementResource(jdbc);
        HttpSession session = session();

        String firstId = firstAccountingId(resource, session);
        jdbc.orderLine = "000002";
        String secondId = firstAccountingId(resource, session);

        assertNotEquals(firstId, secondId);
    }

    @Test
    void doesNotInsertComputedBankMovementColumn() {
        RecordingJdbcTemplate jdbc = new RecordingJdbcTemplate();
        RapprochementResource resource = new RapprochementResource(jdbc);
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("alice", "unused"));

        RapprochementResource.MovementRequest request = new RapprochementResource.MovementRequest();
        request.bank = "123";
        request.operation = "Virement";
        request.date = "2026-11-21";
        request.reference = "REF-1";
        request.amount = new BigDecimal("12.50");
        request.direction = "enc";

        resource.createMovement(request, session());

        RecordedUpdate insert = jdbc.lastUpdate();
        assertFalse(insert.sql.contains("Sens,"));
        assertEquals(12, insert.arguments.length);
    }

    @Test
    void doesNotUpdateComputedBankMovementColumn() {
        RecordingJdbcTemplate jdbc = new RecordingJdbcTemplate();
        RapprochementResource resource = new RapprochementResource(jdbc);

        RapprochementResource.MovementRequest request = new RapprochementResource.MovementRequest();
        request.bank = "123";
        request.operation = "Virement";
        request.date = "2026-11-21";
        request.reference = "REF-1";
        request.amount = new BigDecimal("12.50");
        request.direction = "enc";

        resource.updateMovement(1L, request, session());

        RecordedUpdate update = jdbc.lastUpdate();
        assertFalse(update.sql.contains("Sens ="));
        assertEquals(10, update.arguments.length);
    }

    @Test
    void storesOpeningBalanceWithTenCharacterInjectionCode() {
        RecordingJdbcTemplate jdbc = new RecordingJdbcTemplate();
        RapprochementResource resource = new RapprochementResource(jdbc);
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("alice", "unused"));

        RapprochementResource.OpeningBalanceRequest request =
                new RapprochementResource.OpeningBalanceRequest();
        request.bank = "123";
        request.date = "2026-01-01";
        request.debit = BigDecimal.ZERO;
        request.credit = new BigDecimal("100.00");

        resource.saveOpeningBalance(request, session());

        RecordedUpdate insert = jdbc.lastUpdate();
        assertEquals("SD00000001", insert.arguments[0]);
    }

    @SuppressWarnings("unchecked")
    private String firstAccountingId(RapprochementResource resource, HttpSession session) {
        Map<String, Object> response = resource.getData(session);
        List<Map<String, Object>> rows = (List<Map<String, Object>>) response.get("acc");
        return String.valueOf(rows.get(0).get("id"));
    }

    private MockHttpSession session() {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("SOCIETE_ACTIVE", "ABC");
        session.setAttribute("EXERCICE_ACTIF", "2026");
        return session;
    }

    private static class RecordingJdbcTemplate extends JdbcTemplate {

        private String orderLine = "000001";
        private final List<RecordedUpdate> updates = new ArrayList<>();

        @Override
        public <T> T queryForObject(String sql, Class<T> requiredType, Object... args) {
            if (requiredType == Integer.class) {
                return requiredType.cast(1);
            }
            if (requiredType == Long.class) {
                return requiredType.cast(1L);
            }
            throw new IllegalArgumentException("Unexpected query result type: " + requiredType);
        }

        @Override
        public List<Map<String, Object>> queryForList(String sql, Object... args) {
            if (sql.contains("FROM dbo.CptMvtBr")) {
                Map<String, Object> row = new HashMap<>();
                row.put("movementDate", "2026-01-01");
                row.put("codJou", "BQ");
                row.put("codEcr", "E000001");
                row.put("CodeSoc", "ABC");
                row.put("NumCpt", "123");
                row.put("OrdLig", orderLine);
                row.put("libMvt", "Test");
                row.put("refImp", "REF-1");
                row.put("amount", BigDecimal.ONE);
                row.put("matchCode", "");
                return Collections.singletonList(row);
            }
            return Collections.emptyList();
        }

        @Override
        public int update(String sql, Object... args) {
            updates.add(new RecordedUpdate(sql, args));
            return sql.startsWith("UPDATE dbo.Releve_Entete") ? 0 : 1;
        }

        private RecordedUpdate lastUpdate() {
            return updates.get(updates.size() - 1);
        }
    }

    private static class RecordedUpdate {

        private final String sql;
        private final Object[] arguments;

        RecordedUpdate(String sql, Object[] arguments) {
            this.sql = sql;
            this.arguments = arguments;
        }
    }
}
