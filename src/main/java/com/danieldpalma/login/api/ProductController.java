package com.danieldpalma.login.api;

import com.danieldpalma.login.api.dto.CreateProductRequest;
import com.danieldpalma.login.api.dto.ProductResponse;
import com.danieldpalma.login.application.ProductService;
import com.danieldpalma.login.domain.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponse> create(@RequestBody CreateProductRequest request) {

        Product product = new Product(request.name(), request.price(), request.stock());

        Product createProduct = productService.createProduct(product);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ProductResponse.fromDomain(createProduct));
    }

}
