# Interface rapprochement bancaire

L'interface web se trouve dans `src/main/resources/static` et est servie par Spring Boot.
En profil `dev`, lancer `.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=dev` puis ouvrir
`http://localhost:9011/template-core/`. La documentation REST reste disponible sous
`/template-core/swagger-ui/index.html`.

La connexion utilise `/login`; les sociétés, les exercices et le contexte actif sont chargés
depuis les API du core. Les écrans bancaires intégrés lisent et enregistrent les opérations au
moyen des API JDBC du core, dans les tables COMPTATIZ existantes. Aucune table ni colonne n'est
créée ou modifiée par ce module.

Les imports, opérations bancaires, soldes de départ, lettrages, frais et rapprochements utilisent
les tables existantes `Releve_Entete`, `Releve_Banque`, `CptMvtBr`, `Ent_Ecriture`,
`Rapprochement`, `MotifDiffMntRapproch` et `prmExtrait`. Le schéma actuel ne stocke ni le
séparateur CSV, ni le motif associé à un écart : ces deux paramètres ne sont pas conservés.
La version source de `template-web` n'est pas modifiée ; seule sa copie intégrée est raccordée
au core.
