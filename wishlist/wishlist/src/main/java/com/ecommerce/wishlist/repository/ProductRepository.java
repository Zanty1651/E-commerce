package com.ecommerce.wishlist.repository;

import com.ecommerce.wishlist.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio para gestionar las operaciones de base de datos de la entidad Product.
 */
public interface ProductRepository extends JpaRepository<Product, Long> {
}
