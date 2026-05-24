package com.skillmatch.repository;

import com.skillmatch.model.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    Page<User> findAllByActivoTrue(Pageable pageable);

    @Query("SELECT u FROM User u WHERE u.skillMatchScore >= :minScore AND u.activo = true")
    List<User> findBySkillMatchScoreGreaterThanEqual(@Param("minScore") Double minScore);

    @Query("SELECT u FROM User u WHERE u.githubToken IS NOT NULL AND u.activo = true")
    List<User> findUsersWithGithubToken();

    @Query("SELECT u FROM User u JOIN u.habilidades h WHERE h.id IN :habilidadIds AND u.activo = true")
    List<User> findByHabilidadIds(@Param("habilidadIds") List<Long> habilidadIds);
}
