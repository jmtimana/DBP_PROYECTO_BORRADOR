package com.skillmatch.repository;

import com.skillmatch.model.entity.OfertaLaboral;
import com.skillmatch.model.enums.EstadoOferta;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OfertaLaboralRepository extends JpaRepository<OfertaLaboral, Long>, JpaSpecificationExecutor<OfertaLaboral> {
    Page<OfertaLaboral> findByEmpresaUserId(Long empresaUserId, Pageable pageable);
    List<OfertaLaboral> findByEstado(EstadoOferta estado);
    Page<OfertaLaboral> findByEstado(EstadoOferta estado, Pageable pageable);
}