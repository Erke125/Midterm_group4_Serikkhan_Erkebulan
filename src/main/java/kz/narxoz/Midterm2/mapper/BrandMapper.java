package kz.narxoz.Midterm2.mapper;

import kz.narxoz.Midterm2.dto.BrandDto;
import kz.narxoz.Midterm2.model.BrandEntity;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BrandMapper {

    BrandDto toDto(BrandEntity brandEntity);
    BrandEntity toEntity(BrandDto brandDto);
}
