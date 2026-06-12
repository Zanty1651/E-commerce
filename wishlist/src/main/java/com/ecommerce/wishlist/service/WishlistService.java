package com.ecommerce.wishlist.service;

import com.ecommerce.wishlist.dto.WishlistResponseDTO;
import com.ecommerce.wishlist.entity.Product;
import com.ecommerce.wishlist.entity.User;
import com.ecommerce.wishlist.entity.Wishlist;
import com.ecommerce.wishlist.entity.WishlistHistory;
import com.ecommerce.wishlist.repository.ProductRepository;
import com.ecommerce.wishlist.repository.UserRepository;
import com.ecommerce.wishlist.repository.WishlistHistoryRepository;
import com.ecommerce.wishlist.repository.WishlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio central para la lógica de negocio de la Lista de Deseos.
 */
@Service
public class WishlistService {

    @Autowired
    private WishlistRepository wishlistRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WishlistHistoryRepository historyRepository;

    /**
     * Agrega un producto a la lista de deseos del usuario.
     */
    public void addProductToWishlist(String username, Long productId) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if (wishlistRepository.findByUserIdAndProductId(user.getId(), productId).isPresent()) {
            throw new RuntimeException("El producto ya está en la lista de deseos");
        }

        Wishlist wishlist = new Wishlist();
        wishlist.setUser(user);
        wishlist.setProduct(product);
        wishlistRepository.save(wishlist);

        saveHistory(user.getId(), product.getId(), "AGREGADO");
    }

    /**
     * Elimina un producto de la lista de deseos del usuario.
     */
    public void removeProductFromWishlist(String username, Long productId) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Wishlist wishlist = wishlistRepository.findByUserIdAndProductId(user.getId(), productId)
                .orElseThrow(() -> new RuntimeException("El producto no está en la lista de deseos"));

        wishlistRepository.delete(wishlist);

        saveHistory(user.getId(), productId, "ELIMINADO");
    }

    /**
     * Obtiene la lista de deseos del usuario.
     * Mapea la entidad al DTO y aplica la regla de negocio para advertir sobre falta de stock.
     */
    public List<WishlistResponseDTO> getUserWishlist(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return wishlistRepository.findByUserId(user.getId()).stream().map(wishlist -> {
            WishlistResponseDTO dto = new WishlistResponseDTO();
            dto.setProductId(wishlist.getProduct().getId());
            dto.setProductName(wishlist.getProduct().getName());
            dto.setPrice(wishlist.getProduct().getPrice());
            // Regla de Stock solicitada:
            dto.setOutOfStockWarning(wishlist.getProduct().getStock() == 0);
            return dto;
        }).collect(Collectors.toList());
    }

    /**
     * Método auxiliar para registrar la auditoría de acciones.
     */
    private void saveHistory(Long userId, Long productId, String action) {
        WishlistHistory history = new WishlistHistory();
        history.setUserId(userId);
        history.setProductId(productId);
        history.setAction(action);
        history.setActionDate(LocalDateTime.now());
        historyRepository.save(history);
    }
}
