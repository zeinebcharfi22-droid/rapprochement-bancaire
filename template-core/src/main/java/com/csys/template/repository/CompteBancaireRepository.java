package com.csys.template.repository;

import com.csys.template.domain.CompteBancaire;
import com.csys.template.domain.CompteBancairePK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompteBancaireRepository extends JpaRepository<CompteBancaire, CompteBancairePK> {
}