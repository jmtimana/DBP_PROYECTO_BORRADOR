package com.skillmatch.model.entity;

import com.skillmatch.model.enums.EstadoOferta;
import com.skillmatch.model.enums.Modalidad;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "ofertas_laborales", indexes = {
        @Index(name = "idx_ofertas_estado", columnList = "estado")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OfertaLaboral {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empresa_user_id", nullable = false)
    private User empresaUser;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    @Column(length = 200)
    private String ubicacion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private Modalidad modalidad = Modalidad.REMOTO;

    @Column(name = "salario_min", precision = 10, scale = 2)
    private BigDecimal salarioMin;

    @Column(name = "salario_max", precision = 10, scale = 2)
    private BigDecimal salarioMax;

    @Column(name = "score_minimo_requerido")
    @Builder.Default
    private Double scoreMinimo = 0.0;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private EstadoOferta estado = EstadoOferta.ACTIVA;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "ofertaLaboral", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private Set<Postulacion> postulaciones = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "oferta_habilidades",
            joinColumns = @JoinColumn(name = "oferta_laboral_id"),
            inverseJoinColumns = @JoinColumn(name = "habilidad_id")
    )
    @Builder.Default
    private Set<Habilidad> habilidades = new HashSet<>();
}