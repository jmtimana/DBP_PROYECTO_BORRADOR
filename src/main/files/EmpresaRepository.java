package com.skillmatch.repository;

import com.skillmatch.model.entity.Empresa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Long> {

    Optional<Empresa> findByEmail(String email);

    Optional<Empresa> findByRuc(String ruc);

    boolean existsByEmail(String email);

    boolean existsByRuc(String ruc);

    Page<Empresa> findAllByActivaTrue(Pageable pageable);
}
