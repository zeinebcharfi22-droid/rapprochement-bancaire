package com.csys.template.domain;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.junit.jupiter.api.Test;

class BankTableMappingTest {

    @Test
    void allBankTablesHaveValidJpaMappings() {
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                .applySetting("hibernate.dialect", "org.hibernate.dialect.SQLServer2012Dialect")
                .applySetting("hibernate.default_schema", "dbo")
                .applySetting("hibernate.hbm2ddl.auto", "none")
                .applySetting("hibernate.temp.use_jdbc_metadata_defaults", "false")
                .build();
        try {
            Metadata metadata = new MetadataSources(registry)
                    .addAnnotatedClass(Societe.class)
                    .addAnnotatedClass(Exercice.class)
                    .addAnnotatedClass(CompteBancaire.class)
                    .addAnnotatedClass(CptMvtBr.class)
                    .addAnnotatedClass(EntEcriture.class)
                    .addAnnotatedClass(ReleveBanque.class)
                    .addAnnotatedClass(ReleveEntete.class)
                    .addAnnotatedClass(Rapprochement.class)
                    .addAnnotatedClass(MotifDiffMntRapproch.class)
                    .addAnnotatedClass(PrmExtrait.class)
                    .buildMetadata();

            assertNotNull(metadata.getEntityBinding(Societe.class.getName()));
            assertNotNull(metadata.getEntityBinding(Exercice.class.getName()));
            assertNotNull(metadata.getEntityBinding(CompteBancaire.class.getName()));
            assertNotNull(metadata.getEntityBinding(CptMvtBr.class.getName()));
            assertNotNull(metadata.getEntityBinding(EntEcriture.class.getName()));
            assertNotNull(metadata.getEntityBinding(ReleveBanque.class.getName()));
            assertNotNull(metadata.getEntityBinding(ReleveEntete.class.getName()));
            assertNotNull(metadata.getEntityBinding(Rapprochement.class.getName()));
            assertNotNull(metadata.getEntityBinding(MotifDiffMntRapproch.class.getName()));
            assertNotNull(metadata.getEntityBinding(PrmExtrait.class.getName()));

            assertNotNull(metadata.getEntityBinding(Exercice.class.getName()).getProperty("societe"));
            assertNotNull(metadata.getEntityBinding(CompteBancaire.class.getName()).getProperty("societe"));
            assertNotNull(metadata.getEntityBinding(CptMvtBr.class.getName()).getProperty("societe"));
            assertNotNull(metadata.getEntityBinding(CptMvtBr.class.getName()).getProperty("compteBancaire"));
            assertNotNull(metadata.getEntityBinding(EntEcriture.class.getName()).getProperty("societe"));
            assertNotNull(metadata.getEntityBinding(ReleveBanque.class.getName()).getProperty("societe"));
            assertNotNull(metadata.getEntityBinding(ReleveBanque.class.getName()).getProperty("compteBancaire"));
            assertNotNull(metadata.getEntityBinding(ReleveBanque.class.getName()).getProperty("releveEntete"));
            assertNotNull(metadata.getEntityBinding(ReleveEntete.class.getName()).getProperty("societe"));
            assertNotNull(metadata.getEntityBinding(ReleveEntete.class.getName()).getProperty("compteBancaire"));
            assertNotNull(metadata.getEntityBinding(MotifDiffMntRapproch.class.getName()).getProperty("societe"));
            assertNotNull(metadata.getEntityBinding(PrmExtrait.class.getName()).getProperty("societe"));
        } finally {
            StandardServiceRegistryBuilder.destroy(registry);
        }
    }
}
