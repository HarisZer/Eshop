package com.eshop.backend.catalog;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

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


    }



