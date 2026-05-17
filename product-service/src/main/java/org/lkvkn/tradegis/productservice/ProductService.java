package org.lkvkn.tradegis.productservice;

import jakarta.persistence.EntityNotFoundException;

import java.util.List;

public interface ProductService {
    List<Product> findAll();
    List<Product> findAll(List<Long> ids);
    List<Product> findPredefined();
    List<Product> findNotPredefined();
    Product findById(Long id) throws EntityNotFoundException;
}
