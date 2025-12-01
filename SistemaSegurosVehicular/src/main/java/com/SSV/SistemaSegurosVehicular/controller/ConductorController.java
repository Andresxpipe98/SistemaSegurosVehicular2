package com.SSV.SistemaSegurosVehicular.controller;

import com.SSV.SistemaSegurosVehicular.model.Conductor;
import com.SSV.SistemaSegurosVehicular.repository.ConductorRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/conductores")
public class ConductorController {

    private final ConductorRepository repository;

    public ConductorController(ConductorRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Conductor> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Conductor create(@RequestBody Conductor conductor) {
        return repository.save(conductor);
    }

    @GetMapping("/{id}")
    public Optional<Conductor> getById(@PathVariable Long id) {
        return repository.findById(id);
    }

    @PutMapping("/{id}")
    public Conductor update(@PathVariable Long id, @RequestBody Conductor data) {
        Conductor existente = repository.findById(id).orElse(null);

        if (existente == null) {
            return null;
        }

        existente.setNombre(data.getNombre());
        existente.setLicencia(data.getLicencia());
        existente.setTelefono(data.getTelefono());
        existente.setDireccion(data.getDireccion());
        existente.setActivo(data.isActivo());

        return repository.save(existente);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
