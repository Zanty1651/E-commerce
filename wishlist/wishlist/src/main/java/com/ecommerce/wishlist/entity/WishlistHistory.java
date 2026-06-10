package com.ecommerce.wishlist.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entidad JPA que almacena el historial de auditoría de las listas de deseos.
 */
@Entity
@Table(name = "wishlist_history")
@Data
@NoArgsConstructor
public class WishlistHistory {

    /**
     * Identificador único del registro de historial.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Identificador del usuario que realizó la acción.
     */
    @Column(nullable = false)
    private Long userId;

    /**
     * Identificador del producto sobre el cual recae la acción.
     */
    @Column(nullable = false)
    private Long productId;

    /**
     * Tipo de acción realizada ('AGREGADO' o 'ELIMINADO').
     */
    @Column(nullable = false)
    private String action;

    /**
     * Fecha y hora en la que ocurrió la acción.
     */
    @Column(nullable = false)
    private LocalDateTime actionDate = LocalDateTime.now();
}