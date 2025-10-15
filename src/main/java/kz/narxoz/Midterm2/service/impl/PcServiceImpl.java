package kz.narxoz.Midterm2.service.impl;


import kz.narxoz.Midterm2.dto.PcDto;
import kz.narxoz.Midterm2.mapper.PcMapper;
import kz.narxoz.Midterm2.model.PcEntity;
import kz.narxoz.Midterm2.repository.PcRepository;
import kz.narxoz.Midterm2.service.PcService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PcServiceImpl implements PcService {


    private PcRepository pcRepository;
    private PcMapper pcMapper;

    @Override
    public List<PcDto> getAll() {
        return pcMapper.toDtoList(pcRepository.findAll());
    }

    @Override
    public PcDto getById(Long id) {
        PcEntity entity = pcRepository.findById(id).orElseThrow();
        return pcMapper.toDto(entity);
    }

    @Override
    public void addPc(PcDto pcDto) {
        PcEntity entity = pcMapper.toEntity(pcDto);
        pcRepository.save(entity);
    }

    @Override
    public void updatePc(Long id, PcDto pcDto) {
        PcEntity entity = pcRepository.findById(id).orElseThrow();

        entity.setModel(pcDto.getModel());
        entity.setPrice(pcDto.getPrice());

        pcRepository.save(entity);
    }

    @Override
    public boolean deletePc(Long id) {
        if (!pcRepository.existsById(id)) {
            return false;
        }
        pcRepository.deleteById(id);
        return true;
    }
}
