package com.kd.etl.designer.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SparkJob implements Serializable {
    @Id
    @GeneratedValue
    private Long id;

    private Long etlDesignId;

    private String status;

}
