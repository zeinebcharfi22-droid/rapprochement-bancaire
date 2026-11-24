package com.csys.template.repository;

import com.csys.template.domain.Rapprochement;
import com.csys.template.domain.RapprochementPK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RapprochementRepository extends JpaRepository<Rapprochement, RapprochementPK> {
}