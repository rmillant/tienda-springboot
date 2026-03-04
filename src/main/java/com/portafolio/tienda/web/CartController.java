package com.portafolio.tienda.web;

import com.portafolio.tienda.cart.Cart;
import com.portafolio.tienda.model.Product;
import com.portafolio.tienda.service.ProductService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.constraints.Min;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final ProductService productService;

    public CartController(ProductService productService) {
        this.productService = productService;
    }

    private Cart getOrCreate(HttpSession session) {
        Cart cart = (Cart) session.getAttribute("CART");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("CART", cart);
        }
        return cart;
    }

    @GetMapping
    public String view(Model model, HttpSession session) {
        Cart cart = getOrCreate(session);
        model.addAttribute("items", cart.getItems());
        model.addAttribute("total", cart.getTotal());
        model.addAttribute("cartCount", cart.getCount());
        return "cart";
    }

    @PostMapping("/add/{productId}")
    public String add(@PathVariable Long productId, HttpSession session, RedirectAttributes ra) {
        Product p = productService.getById(productId);
        Cart cart = getOrCreate(session);
        cart.add(p.getId(), p.getName(), p.getPrice(), p.getImagePath());
        ra.addFlashAttribute("msgSuccess", "Producto agregado al carrito.");
        return "redirect:/catalog";
    }

    @PostMapping("/update")
    public String update(@RequestParam Long productId,
                         @RequestParam @Min(0) Integer qty,
                         HttpSession session) {
        Cart cart = getOrCreate(session);
        cart.updateQuantity(productId, qty);
        return "redirect:/cart";
    }

    @PostMapping("/remove/{productId}")
    public String remove(@PathVariable Long productId, HttpSession session) {
        Cart cart = getOrCreate(session);
        cart.remove(productId);
        return "redirect:/cart";
    }

    @PostMapping("/clear")
    public String clear(HttpSession session) {
        Cart cart = getOrCreate(session);
        cart.clear();
        return "redirect:/cart";
    }
}
