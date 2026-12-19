package com.kd.etl.designer.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Edge {

    private String source;

    private String target;

    private String label;

    private boolean isRefData;
}
