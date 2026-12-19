package com.kd.etl.designer.mapper;

import com.kd.etl.designer.dto.ETLRequest;
import com.kd.etl.designer.entity.ETL;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ETLRequestMapper {

    ETLRequestMapper INSTANCE = Mappers.getMapper(ETLRequestMapper.class);

    ETL etlRequestToEtl(ETLRequest etlRequest);
}
