package com.csys.template.repository;

import com.csys.template.domain.MotifDiffMntRapproch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MotifDiffMntRapprochRepository extends JpaRepository<MotifDiffMntRapproch, Long> {
}