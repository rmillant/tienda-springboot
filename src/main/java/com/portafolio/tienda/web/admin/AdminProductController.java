package com.portafolio.tienda.web.admin;

import java.util.List;

import com.portafolio.tienda.model.Product;
import com.portafolio.tienda.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/products")
@PreAuthorize("hasRole('ADMIN')")
public class AdminProductController {

    private final ProductService productService;

    public AdminProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public String list(Model model) {
        List<Product> products = productService.listAll();
        model.addAttribute("products", products);
        return "admin/products/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("product", new Product());
        return "admin/products/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("product") Product product,
                         BindingResult br,
                         RedirectAttributes ra) {
        if (br.hasErrors()) {
            return "admin/products/form";
        }
        // defaults para evitar nulls
        if (product.getImagePath() == null || product.getImagePath().isBlank()) {
            product.setImagePath("/assets/img/producto1.JPG");
        }
        productService.save(product);
        ra.addFlashAttribute("msgSuccess", "Producto creado.");
        return "redirect:/admin/products";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.getById(id));
        return "admin/products/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("product") Product product,
                         BindingResult br,
                         RedirectAttributes ra) {
        if (br.hasErrors()) {
            return "admin/products/form";
        }
        Product existing = productService.getById(id);
        existing.setName(product.getName());
        existing.setCategory(product.getCategory());
        existing.setPrice(product.getPrice());
        existing.setActive(product.isActive());
        existing.setImagePath(product.getImagePath() == null || product.getImagePath().isBlank()
                ? existing.getImagePath()
                : product.getImagePath());

        productService.save(existing);
        ra.addFlashAttribute("msgSuccess", "Producto actualizado.");
        return "redirect:/admin/products";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        productService.delete(id);
        ra.addFlashAttribute("msgSuccess", "Producto eliminado.");
        return "redirect:/admin/products";
    }
}
