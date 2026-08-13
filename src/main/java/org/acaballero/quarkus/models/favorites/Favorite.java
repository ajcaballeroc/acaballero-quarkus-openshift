package org.acaballero.quarkus.models.favorites;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data
@Table(name = "favorito", uniqueConstraints = @UniqueConstraint(columnNames = { "tipo", "referencia_id" }))
public class Favorite {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "tipo")
    private String type;

    @Column(name = "referencia_id")
    private String referenceId;

    @NotBlank
    @Column(name = "descripcion")
    private String description;

    @Column(name = "fecha_registro")
    private LocalDateTime registrationDate;
}
