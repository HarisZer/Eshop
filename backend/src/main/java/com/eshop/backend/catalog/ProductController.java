package com.eshop.backend.catalog;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {

        private final ProductRepository productRepository;

        public ProductController(ProductRepository productRepository){
            this.productRepository = productRepository;
        }

        @GetMapping
        public List<ProductResponse> getAll(){
            return productRepository.findAll().stream()
                    .map(ProductResponse::from)
                    .toList();
        }

        @GetMapping("/{id}")
        public ResponseEntity<ProductResponse> getById(@PathVariable Long id) {
            Optional<Product> product = productRepository.findById(id);

            if (product.isPresent()) {
                return ResponseEntity.ok(ProductResponse.from(product.get()));
            }
            return ResponseEntity.notFound().build();
        }

    }



