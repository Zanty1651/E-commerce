package com.ecommerce.wishlist.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad JPA que representa un producto del E-commerce.
 */
@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
public class Product {

    /**
     * Identificador único autoincremental del producto.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre descriptivo del producto.
     */
    @Column(nullable = false)
    private String name;

    /**
     * Precio actual del producto.
     */
    @Column(nullable = false)
    private Double price;

    /**
     * Cantidad de unidades disponibles en el inventario.
     */
    @Column(nullable = false)
    private Integer stock;
}