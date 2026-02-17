package edu.bbte.idde.bdim2323.spring.mapper;

import edu.bbte.idde.bdim2323.spring.dto.UsedCarRequestDto;
import edu.bbte.idde.bdim2323.spring.dto.UsedCarResponseDto;
import edu.bbte.idde.bdim2323.spring.model.UsedCar;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDate;

@Mapper(componentModel = "spring", imports = LocalDate.class)
public interface UsedCarMapper {

    UsedCarResponseDto toResponseDto(UsedCar car);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "uploadDate",
            expression = "java(dto.getUploadDate() != null ? dto.getUploadDate() : LocalDate.now())")
    UsedCar toModel(UsedCarRequestDto dto);

    @Mapping(target = "uploadDate",
            expression = "java(dto.getUploadDate() != null ? dto.getUploadDate() : LocalDate.now())")
    UsedCar toModel(UsedCarRequestDto dto, Long id);
}
