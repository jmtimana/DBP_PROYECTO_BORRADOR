package com.skillmatch.repository;

import com.skillmatch.model.entity.OfertaLaboral;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OfertaLaboralRepository extends JpaRepository<OfertaLaboral, Long>, JpaSpecificationExecutor<OfertaLaboral> {

    Page<OfertaLaboral> findAllByActivaTrue(Pageable pageable);

    List<OfertaLaboral> findByEmpresaIdAndActivaTrue(Long empresaId);

    @Query("SELECT o FROM OfertaLaboral o WHERE o.activa = true AND o.scoreMinimoRequerido <= :score")
    List<OfertaLaboral> findActivasByScoreMinimoLessThanEqual(@Param("score") Double score);

    int countByEmpresaIdAndActivaTrue(Long empresaId);
}
