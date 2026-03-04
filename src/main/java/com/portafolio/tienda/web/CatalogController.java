package com.portafolio.tienda.web;

import java.util.List;

import com.portafolio.tienda.cart.Cart;
import com.portafolio.tienda.model.Product;
import com.portafolio.tienda.service.ProductService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class CatalogController {

    private final ProductService productService;

    public CatalogController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/")
    public String root() {
        return "redirect:/catalog";
    }

    @GetMapping("/catalog")
    public String catalog(@RequestParam(required = false) String q,
                          @RequestParam(required = false) String category,
                          Model model,
                          HttpSession session) {

        List<Product> products = productService.listActive(q, category);
        model.addAttribute("products", products);
        model.addAttribute("q", q == null ? "" : q);
        model.addAttribute("category", category == null ? "" : category);

        Cart cart = (Cart) session.getAttribute("CART");
        model.addAttribute("cartCount", cart == null ? 0 : cart.getCount());
        return "catalog";
    }
}
