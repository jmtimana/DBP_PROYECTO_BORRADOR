package com.skillmatch.repository;

import com.skillmatch.model.entity.User;
import com.skillmatch.model.enums.TipoUsuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    Page<User> findByTipo(TipoUsuario tipo, Pageable pageable);

    List<User> findBySkillMatchScoreGreaterThanEqual(Double minScore);

    @Query("SELECT u FROM User u WHERE u.githubToken IS NOT NULL AND u.tipo = 'ESTUDIANTE'")
    List<User> findUsersWithGithubToken();

    @Query("SELECT u FROM User u WHERE u.skillMatchScore >= :minScore AND u.tipo = 'ESTUDIANTE'")
    Page<User> findEstudiantesByMinScore(Double minScore, Pageable pageable);
}