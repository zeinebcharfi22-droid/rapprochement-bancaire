package com.csys.template.repository;

import com.csys.template.domain.CptMvtBr;
import com.csys.template.domain.CptMvtBrPK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CptMvtBrRepository extends JpaRepository<CptMvtBr, CptMvtBrPK> {
}