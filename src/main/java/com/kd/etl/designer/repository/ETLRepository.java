package com.kd.etl.designer.repository;

import com.kd.etl.designer.entity.ETL;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ETLRepository extends JpaRepository<ETL, Long> {
}
