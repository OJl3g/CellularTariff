package org.example.cellulartariff;

import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/tariffs")
public class CellularTariffController {
    private CellularTariffService cellularTariffService;

    public CellularTariffController(CellularTariffService cellularTariffService) {
        this.cellularTariffService = cellularTariffService;
    }

    @PostMapping()
    public CellularTariff createTariff(@RequestBody CellularTariff tariff) {
        tariff.setDate(LocalDate.now());
        return cellularTariffService.create(tariff);
    }

    @GetMapping
    public List<CellularTariff> getAll() {
        return cellularTariffService.getAllCellularTariff();
    }

    @GetMapping
    public CellularTariff getById(@PathVariable Long id) {
        return cellularTariffService.findById(id).orElse(null);
    }

    @GetMapping
    public void delete(@PathVariable Long id) {
        cellularTariffService.deleteById(id);
    }


}
