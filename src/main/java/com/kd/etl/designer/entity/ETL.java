package com.kd.etl.designer.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.io.Serializable;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ETL implements Serializable {

    @Id
    @GeneratedValue
    private Long id;

    private String scriptName;
    @JdbcTypeCode(SqlTypes.JSON)
    private List<Edge> edges;
    @JdbcTypeCode(SqlTypes.JSON)
    private List<Node> nodes;
    @JdbcTypeCode(SqlTypes.JSON)
    private List<Configuration> configuration;

}
