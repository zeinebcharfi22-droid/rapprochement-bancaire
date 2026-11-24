package com.csys.template.repository;

import com.csys.template.domain.EntEcriture;
import com.csys.template.domain.EntEcriturePK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntEcritureRepository extends JpaRepository<EntEcriture, EntEcriturePK> {
}