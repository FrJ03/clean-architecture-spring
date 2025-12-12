package com.curso.spring.crud.infrastructure.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.curso.spring.crud.application.CreateProductUseCase;
import com.curso.spring.crud.application.DeleteProductUseCase;
import com.curso.spring.crud.application.GetAllProductsUseCase;
import com.curso.spring.crud.application.GetProductUseCase;
import com.curso.spring.crud.domain.dto.requests.CreateProductRequest;
import com.curso.spring.crud.domain.dto.requests.DeleteProductRequest;
import com.curso.spring.crud.domain.dto.requests.GetProductRequest;
import com.curso.spring.crud.domain.dto.responses.CreateProductResponse;
import com.curso.spring.crud.domain.dto.responses.GetAllProductsResponse;
import com.curso.spring.crud.domain.dto.responses.GetProductResponse;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private GetAllProductsUseCase getAllProducts;

    @Autowired
    private GetProductUseCase getProduct;

    @Autowired
    private CreateProductUseCase createProduct;

    @Autowired
    private DeleteProductUseCase deleteProduct;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<GetAllProductsResponse> getProducts() {
        return ResponseEntity
            .status(HttpStatus.OK)
            .body(getAllProducts.with());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> getProduct(@PathVariable Long id) {
        GetProductResponse body = getProduct.with(new GetProductRequest(id));

        return body.getProduct() == null
            ? ResponseEntity.notFound().build()
            : ResponseEntity
                .status(HttpStatus.OK)
                .body(body);
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody CreateProductRequest request, BindingResult result) {

        if(result.hasFieldErrors()) {
            return validationErrorResponse(result);
        }

        CreateProductResponse body = createProduct.with(request);

        return body.getId() == null
            ? ResponseEntity.badRequest().build()
            : ResponseEntity
                .status(HttpStatus.CREATED)
                .body(body);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return deleteProduct
            .with(new DeleteProductRequest(id))
            .getDeleted()
                ? ResponseEntity.ok().build()
                : ResponseEntity.notFound().build();
    }

    private ResponseEntity<?> validationErrorResponse(BindingResult result) {
        StringBuilder errors = new StringBuilder();
        result.getFieldErrors().forEach(error -> {
            errors.append(error.getField())
                  .append(": ")
                  .append(error.getDefaultMessage())
                  .append("; ");
        });
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errors.toString());
    }
}
