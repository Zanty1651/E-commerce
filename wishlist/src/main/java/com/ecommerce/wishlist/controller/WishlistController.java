package com.ecommerce.wishlist.controller;

import com.ecommerce.wishlist.dto.WishlistResponseDTO;
import com.ecommerce.wishlist.service.WishlistService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para gestionar la lista de deseos.
 * Todas estas rutas están protegidas por el JwtInterceptor.
 */
@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {

    @Autowired
    private WishlistService wishlistService;

    /**
     * Obtiene todos los ítems de la lista de deseos del usuario autenticado.
     */
    @GetMapping
    public ResponseEntity<List<WishlistResponseDTO>> getWishlist(HttpServletRequest request) {
        String username = (String) request.getAttribute("username");
        return ResponseEntity.ok(wishlistService.getUserWishlist(username));
    }

    /**
     * Agrega un producto por ID a la lista de deseos.
     */
    @PostMapping("/{productId}")
    public ResponseEntity<String> addProduct(HttpServletRequest request, @PathVariable Long productId) {
        String username = (String) request.getAttribute("username");
        wishlistService.addProductToWishlist(username, productId);
        return ResponseEntity.ok("Producto agregado a la lista de deseos");
    }

    /**
     * Elimina un producto de la lista de deseos.
     */
    @DeleteMapping("/{productId}")
    public ResponseEntity<String> removeProduct(HttpServletRequest request, @PathVariable Long productId) {
        String username = (String) request.getAttribute("username");
        wishlistService.removeProductFromWishlist(username, productId);
        return ResponseEntity.ok("Producto eliminado de la lista de deseos");
    }
}