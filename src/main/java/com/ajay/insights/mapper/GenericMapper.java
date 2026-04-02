package com.ajay.insights.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public class GenericMapper {
    private final ModelMapper mapper;

    public GenericMapper(ModelMapper mapper) {
        this.mapper = mapper;
    }

    public <D,T> D convertToDto(T entity, Class<D> dto){
        return this.mapper.map(entity,dto);
}

    public <T,D> T convertToEntity(D dto, Class<T> entity){
        return this.mapper.map(dto,entity);
    }

    public <D, T> Page<D> convertPageToDto(Page<T> entityPage, Class<D> dtoClass) {
        return entityPage.map(entity -> this.convertToDto(entity, dtoClass));
    }
}
