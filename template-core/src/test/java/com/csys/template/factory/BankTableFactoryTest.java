package com.csys.template.factory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.csys.template.domain.CompteBancaire;
import com.csys.template.domain.CompteBancairePK;
import com.csys.template.domain.ReleveBanque;
import com.csys.template.dto.CompteBancaireDTO;
import com.csys.template.dto.ReleveBanqueDTO;
import org.junit.jupiter.api.Test;

class BankTableFactoryTest {

    @Test
    void compteBancaireFactoryMapsCompositeKeyAndFieldsBothWays() {
        CompteBancaire entity = new CompteBancaire();
        entity.setId(new CompteBancairePK("BANK-1", "ABC"));
        entity.setDesCompteB("Compte principal");
        entity.setFraisTVAGrouper(true);

        CompteBancaireDTO dto = CompteBancaireFactory.compteBancaireToCompteBancaireDTO(entity);
        assertEquals("BANK-1", dto.getNumCompteB());
        assertEquals("ABC", dto.getCodeSoc());
        assertEquals("Compte principal", dto.getDesCompteB());
        assertTrue(dto.isFraisTVAGrouper());

        CompteBancaire copy = CompteBancaireFactory.compteBancaireDTOToCompteBancaire(dto);
        assertEquals(entity.getId(), copy.getId());
        assertEquals(entity.getDesCompteB(), copy.getDesCompteB());
        assertEquals(entity.isFraisTVAGrouper(), copy.isFraisTVAGrouper());
    }

    @Test
    void releveBanqueFactoryMapsCompositeIdentityAndComputedColumn() {
        ReleveBanque entity = new ReleveBanque();
        entity.setCode(42L);
        entity.setCodeSoc("ABC");
        entity.setIsfraisBanc(true);
        entity.setSens("E");

        ReleveBanqueDTO dto = ReleveBanqueFactory.releveBanqueToReleveBanqueDTO(entity);
        assertEquals(42L, dto.getCode());
        assertEquals("ABC", dto.getCodeSoc());
        assertTrue(dto.isIsfraisBanc());
        assertEquals("E", dto.getSens());

        ReleveBanque copy = ReleveBanqueFactory.releveBanqueDTOToReleveBanque(dto);
        assertEquals(entity.getCode(), copy.getCode());
        assertEquals(entity.getCodeSoc(), copy.getCodeSoc());
        assertTrue(copy.isIsfraisBanc());
    }
}
