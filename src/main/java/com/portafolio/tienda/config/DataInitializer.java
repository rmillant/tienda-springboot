package com.portafolio.tienda.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.portafolio.tienda.model.*;
import com.portafolio.tienda.repository.ProductRepository;
import com.portafolio.tienda.repository.UserRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(
            ProductRepository productRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            @Value("${app.init.admin.email:admin@demo.cl}") String adminEmail,
            @Value("${app.init.admin.password:Admin1234}") String adminPassword
    ) {
        return args -> {
            // Admin por defecto (para pruebas)
            userRepository.findByEmailIgnoreCase(adminEmail).orElseGet(() -> {
                AppUser admin = new AppUser("Admin", "Demo", adminEmail.toLowerCase(),
                        passwordEncoder.encode(adminPassword), Role.ADMIN);
                return userRepository.save(admin);
            });

            // Productos demo (si está vacío)
            if (productRepository.count() == 0) {
                List<Product> seed = List.of(
                        new Product("Bolso Cuero Café", "Carteras", 49900, "/assets/img/producto1.JPG", true),
                        new Product("Urbana Mujer", "Zapatos", 35900, "/assets/img/producto2.JPG", true),
                        new Product("Bolso Negro Clásico", "Carteras", 45900, "/assets/img/producto3.JPG", true),
                        new Product("Zapato Casual Hombre", "Zapatos", 39900, "/assets/img/producto4.JPG", true),
                        new Product("Bolso Rojo Elegante", "Carteras", 52900, "/assets/img/producto5.JPG", true),
                        new Product("Zapatilla Sport", "Zapatos", 42900, "/assets/img/producto6.JPG", true),
                        new Product("Cartera Beige", "Carteras", 38900, "/assets/img/producto7.JPG", true),
                        new Product("Bota Negra", "Zapatos", 59900, "/assets/img/producto8.JPG", true)
                );
                productRepository.saveAll(seed);
            }
        };
    }
}
