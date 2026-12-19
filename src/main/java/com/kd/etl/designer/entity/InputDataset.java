package com.kd.etl.designer.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InputDataset {

    private String dataset;

    private boolean isRefData;
}
