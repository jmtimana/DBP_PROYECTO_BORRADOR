package com.skillmatch.model.entity;

import com.skillmatch.model.enums.EstadoPostulacion;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "postulaciones",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "oferta_laboral_id"}),
        indexes = {
                @Index(name = "idx_postulaciones_user_oferta", columnList = "user_id,oferta_laboral_id")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Postulacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "oferta_laboral_id", nullable = false)
    private OfertaLaboral ofertaLaboral;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private EstadoPostulacion estado = EstadoPostulacion.PENDIENTE;

    @Column(name = "carta_presentacion", columnDefinition = "TEXT")
    private String cartaPresentacion;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}