package kz.narxoz.Midterm2.mapper;

import kz.narxoz.Midterm2.dto.PcDto;
import kz.narxoz.Midterm2.model.PcEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PcMapper {
    PcDto toDto(PcEntity pcEntity);
    PcEntity toEntity(PcDto pcDto);

    List<PcDto> toDtoList(List<PcDto> entities);
}
