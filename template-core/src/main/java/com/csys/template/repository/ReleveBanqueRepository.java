package com.csys.template.repository;

import com.csys.template.domain.ReleveBanque;
import com.csys.template.domain.ReleveBanquePK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReleveBanqueRepository extends JpaRepository<ReleveBanque, ReleveBanquePK> {
}