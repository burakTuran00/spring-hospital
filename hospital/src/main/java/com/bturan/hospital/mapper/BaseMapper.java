package com.bturan.hospital.mapper;

import java.util.List;

public interface BaseMapper<E, Res> {
    Res toResponse(E entity);
    default List<Res> toResponseList(List<E> entities) {
        return entities.stream().map(this::toResponse).toList();
    }
}
