package com.portafolio.tienda.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.portafolio.tienda.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByActiveTrueOrderByNameAsc();

    @Query("""
        select p from Product p
        where p.active = true
          and (:q is null or lower(p.name) like lower(concat('%', :q, '%')))
          and (:cat is null or lower(p.category) = lower(:cat))
        order by p.name asc
    """)
    List<Product> searchActive(@Param("q") String q, @Param("cat") String category);
}
