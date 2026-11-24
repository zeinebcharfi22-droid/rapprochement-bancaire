package com.csys.template.repository;

import com.csys.template.domain.ReleveEntete;
import com.csys.template.domain.ReleveEntetePK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReleveEnteteRepository extends JpaRepository<ReleveEntete, ReleveEntetePK> {
}