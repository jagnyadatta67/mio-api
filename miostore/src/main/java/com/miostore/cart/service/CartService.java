package com.miostore.cart.service;

import com.miostore.address.OrderAddressMapper;
import com.miostore.address.entity.Address;
import com.miostore.address.repository.AddressRepository;
import com.miostore.auth.SessionService;
import com.miostore.calculation.service.DefaultPriceCalculationService;
import com.miostore.cart.repository.CartItemRepository;
import com.miostore.cart.repository.CartRepository;
import com.miostore.order.entity.Cart;
import com.miostore.order.entity.CartItem;
import com.miostore.product.entity.ProductVariant;
import com.miostore.product.repository.ProductVariantRepository;
import com.miostore.user.entity.User;
import com.miostore.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductVariantRepository productVariantRepository;
    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    private final SessionService sessionService;
    private final DefaultPriceCalculationService priceCalculationService;

    /**
     * ✅ Add or update product in cart, recalculate totals once.
     */
    @Transactional
    public Cart addToCart(String variantProductId, Integer quantity) {
        User user = sessionService.getCurrentUser();

        // 🛒 Get or create cart
        Cart cart = cartRepository.findByUser(user)
                .orElseGet(() -> createNewCart(user));

        // 🧩 Get product
        ProductVariant product = productVariantRepository.findBySku(variantProductId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // 🔄 Check existing item
        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getSku().equals(variantProductId))
                .findFirst();

        if (existingItem.isPresent()) {
            existingItem.get().setQuantity(existingItem.get().getQuantity() + quantity);
        } else {
            CartItem item = CartItem.builder()
                    .cart(cart)
                    .product(product)
                    .quantity(quantity)
                    .price(product.getSalePrice())
                    .basePrice(product.getPrice())
                    .build();
            cart.getItems().add(item);
        }

        // 🧮 Single recalc + save
        return priceCalculationService.calculatePrices(cart);
    }

    /**
     * ✅ Update item quantity and recalc once.
     */
    @Transactional
    public Cart updateQuantity(String variantId, int quantity) {
        Cart cart = getCart();

        ProductVariant variant = productVariantRepository.findBySku(variantId)
                .orElseThrow(() -> new RuntimeException("Variant not found"));

        CartItem item = cartItemRepository.findByProductAndCartId(variant, cart.getId())
                .orElseThrow(() -> new RuntimeException("Item not found in cart"));

        item.setQuantity(quantity);

        // 🧮 Recalculate everything once
        return priceCalculationService.calculatePrices(cart);
    }

    /**
     * ✅ Remove item and recalc.
     */
    @Transactional
    public Cart removeFromCart(String variantId) {
        Cart cart = getCart();

        ProductVariant variant = productVariantRepository.findBySku(variantId)
                .orElseThrow(() -> new RuntimeException("Variant not found"));

        CartItem item = cartItemRepository.findByProductAndCartId(variant, cart.getId())
                .orElseThrow(() -> new RuntimeException("Item not found"));

        cart.getItems().remove(item); // cascade handles delete
        // 🧮 Recalculate totals once after removal
        return priceCalculationService.calculatePrices(cart);
    }

    @Transactional
    public Cart getCart() {
        User user = sessionService.getCurrentUser();
        return cartRepository.findByUser(user)
                .orElseGet(() -> createNewCart(user));
    }

    private Cart createNewCart(User user) {
        Cart newCart = new Cart();
        newCart.setUser(user);
        return cartRepository.save(newCart);
    }

    /**
     * ✅ Attach address and recalc delivery fee if applicable.
     */
    @Transactional
    public Cart attachAddressToCart(Long id) {
        Cart cart = getCart();
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found"));

        cart.setShippingAddress(OrderAddressMapper.fromCustomerAddress(address));

        // Recalculate delivery fee based on address
       // return priceCalculationService.calculatePrices(cart);

        return cartRepository.save(cart);
    }
}
