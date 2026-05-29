package org.example.cellulartariff;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CellularTariffService {
    private CellularTariffRepository cellularTariffRepository;

    public CellularTariffService(CellularTariffRepository cellularTariffRepository) {
        this.cellularTariffRepository = cellularTariffRepository;
    }

    public CellularTariff create(CellularTariff cellularTariff) {
        return cellularTariffRepository.save(cellularTariff);
    }

    public void deleteById(Long id) {
        cellularTariffRepository.deleteById(id);
    }

    public List<CellularTariff> getAllCellularTariff() {
        return cellularTariffRepository.findAll();
    }

    public Optional<CellularTariff> findById(Long id) {
        return cellularTariffRepository.findById(id);
    }
}
