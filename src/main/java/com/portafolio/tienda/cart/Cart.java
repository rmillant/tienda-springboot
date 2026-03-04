package com.portafolio.tienda.cart;

import java.util.*;

public class Cart {

    private final Map<Long, CartItem> items = new LinkedHashMap<>();

    public Collection<CartItem> getItems() {
        return items.values();
    }

    public int getTotal() {
        return items.values().stream().mapToInt(CartItem::getSubtotal).sum();
    }

    public int getCount() {
        return items.values().stream().mapToInt(CartItem::getQuantity).sum();
    }

    public void add(Long productId, String name, int price, String imagePath) {
        CartItem existing = items.get(productId);
        if (existing == null) {
            items.put(productId, new CartItem(productId, name, price, 1, imagePath));
        } else {
            existing.setQuantity(existing.getQuantity() + 1);
        }
    }

    public void updateQuantity(Long productId, int qty) {
        if (qty <= 0) {
            items.remove(productId);
            return;
        }
        CartItem existing = items.get(productId);
        if (existing != null) existing.setQuantity(qty);
    }

    public void remove(Long productId) {
        items.remove(productId);
    }

    public void clear() {
        items.clear();
    }
}
