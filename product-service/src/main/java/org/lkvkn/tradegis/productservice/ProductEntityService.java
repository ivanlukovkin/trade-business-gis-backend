package org.lkvkn.tradegis.productservice;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductEntityService implements ProductService {

    private final ProductRepository repository;

    @Override
    public List<Product> findAll() {
        return repository.findAll();
    }

    @Override
    public List<Product> findAll(List<Long> ids) {
        return repository.findAllById(ids);
    }

    @Override
    public List<Product> findPredefined() {
        return repository.findAllByIsPredefinedTrue();
    }

    @Override
    public List<Product> findNotPredefined() {
        return repository.findAllByIsPredefinedFalse();
    }

    @Override
    public Product findById(Long id) throws EntityNotFoundException {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Product with id=%d not found.".formatted(id)));
    }
}
