package com.SSV.SistemaSegurosVehicular.controller;

import com.SSV.SistemaSegurosVehicular.model.Seguro;
import com.SSV.SistemaSegurosVehicular.repository.SeguroRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/seguros")
public class SeguroController {

    private final SeguroRepository repository;

    public SeguroController(SeguroRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Seguro> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Seguro create(@RequestBody Seguro seguro) {
        return repository.save(seguro);
    }

    @GetMapping("/{id}")
    public Optional<Seguro> getById(@PathVariable String id) {
        return repository.findById(id);
    }

    @PutMapping("/{id}")
    public Seguro update(@PathVariable String id, @RequestBody Seguro data) {
        Seguro existente = repository.findById(id).orElse(null);

        if (existente == null) {
            return null;
        }

        existente.setCompania(data.getCompania());
        existente.setNumeroPoliza(data.getNumeroPoliza());
        existente.setFechaInicio(data.getFechaInicio());
        existente.setFechaVencimiento(data.getFechaVencimiento());
        existente.setVehiculo(data.getVehiculo());

        return repository.save(existente);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        repository.deleteById(id);
    }
}
