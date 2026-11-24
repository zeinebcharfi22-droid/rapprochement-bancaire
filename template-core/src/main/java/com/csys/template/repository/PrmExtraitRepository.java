package com.csys.template.repository;

import com.csys.template.domain.PrmExtrait;
import com.csys.template.domain.PrmExtraitPK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrmExtraitRepository extends JpaRepository<PrmExtrait, PrmExtraitPK> {
}