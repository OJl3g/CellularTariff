package org.example.cellulartariff;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CellularTariffRepository extends JpaRepository<CellularTariff, Long> {
    List<CellularTariff> Id(Long id);
}
