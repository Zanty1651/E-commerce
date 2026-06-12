package com.ecommerce.wishlist.repository;

import com.ecommerce.wishlist.entity.WishlistHistory;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio para gestionar las operaciones de base de datos de la entidad WishlistHistory.
 */
public interface WishlistHistoryRepository extends JpaRepository<WishlistHistory, Long> {


}
