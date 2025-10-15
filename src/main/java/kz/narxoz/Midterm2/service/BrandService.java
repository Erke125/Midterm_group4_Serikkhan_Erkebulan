package kz.narxoz.Midterm2.service;

import kz.narxoz.Midterm2.dto.BrandDto;


import java.util.List;

public interface BrandService {
    List<BrandDto> getAll();

    BrandDto getById(Long id);

    void addPc(BrandDto brandDto);

    void updatePc(Long id, BrandDto brandDto);

    boolean deletePc(Long id);

}
