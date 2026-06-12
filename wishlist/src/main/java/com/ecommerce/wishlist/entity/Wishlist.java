package com.ecommerce.wishlist.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entidad JPA que representa un ítem dentro de la lista de deseos de un usuario.
 */
@Entity
@Table(name = "wishlists")
@Data
@NoArgsConstructor
public class Wishlist {

    /**
     * Identificador único del registro en la lista de deseos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Relación con el usuario dueño de la lista de deseos.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    /**
     * Relación con el producto agregado a la lista.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    /**
     * Fecha y hora exacta en la que se agregó el producto a la lista.
     */
    @Column(nullable = false)
    private LocalDateTime addedDate = LocalDateTime.now();
}