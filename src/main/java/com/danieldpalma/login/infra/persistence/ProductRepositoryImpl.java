package com.danieldpalma.login.infra.persistence;

import com.danieldpalma.login.domain.Product;
import com.danieldpalma.login.domain.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ProductRepositoryImpl implements ProductRepository {
    private final SpringDataProductRepository springDataProductRepository;

    @Override
    public Product save(Product product) {
        return springDataProductRepository.save(product);
    }

    @Override
    public Optional<Product> findById(UUID id) {
        return springDataProductRepository.findById(id);
    }

    @Override
    public List<Product> findAll() {
        return springDataProductRepository.findAll();
    }

    @Override
    public void deleteById(UUID id) {
        springDataProductRepository.deleteById(id);
    }
}
