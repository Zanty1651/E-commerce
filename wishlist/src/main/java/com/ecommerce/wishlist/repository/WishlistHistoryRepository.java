package com.ecommerce.wishlist.repository;

import com.ecommerce.wishlist.entity.WishlistHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WishlistHistoryRepository extends JpaRepository<WishlistHistory, Long> {
}
