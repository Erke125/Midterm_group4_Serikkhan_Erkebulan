package kz.narxoz.Midterm2.service;

import kz.narxoz.Midterm2.dto.PcDto;

import java.util.List;

public interface PcService {
    List<PcDto> getAll();

    PcDto getById(Long id);

    void addPc(PcDto pcDto);

    void updatePc(Long id, PcDto pcDto);

    boolean deletePc(Long id);
}
