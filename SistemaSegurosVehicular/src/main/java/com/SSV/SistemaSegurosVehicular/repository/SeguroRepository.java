package com.SSV.SistemaSegurosVehicular.repository;

import com.SSV.SistemaSegurosVehicular.model.Seguro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeguroRepository extends JpaRepository<Seguro, String> {}
