package com.eshop.backend.catalog;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {

        private final ProductRepository productRepository;
        private final CategoryRepository categoryRepository;

        public ProductController(ProductRepository productRepository,
                                 CategoryRepository categoryRepository){
            this.productRepository = productRepository;
            this.categoryRepository = categoryRepository;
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

        @PostMapping
        public ResponseEntity<ProductResponse> create(
                @Valid @RequestBody CreateProductRequest request)
        {
            Optional<Category> category = categoryRepository.findById(request.categoryId());

                    if(category.isEmpty()){
                        return ResponseEntity.badRequest().build();
                    }
                    Product product = new Product(
                            request.name(),
                            request.description(),
                            request.price(),
                            request.stock(),
                            category.get()
                    );
                    Product saved = productRepository.save(product);

                    return ResponseEntity.status(HttpStatus.CREATED)
                            .body(ProductResponse.from(saved));

        }

    }



