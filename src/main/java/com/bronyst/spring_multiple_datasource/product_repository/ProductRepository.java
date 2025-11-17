package com.bronyst.spring_multiple_datasource.product_repository;

import com.bronyst.spring_multiple_datasource.product_entites.Product;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends CrudRepository<Product, Long> {
}
