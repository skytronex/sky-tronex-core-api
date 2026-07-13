package com.bocascacao.repository;

import com.bocascacao.model.HarvestBatch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HarvestBatchRepository extends JpaRepository<HarvestBatch, Long> {
}
