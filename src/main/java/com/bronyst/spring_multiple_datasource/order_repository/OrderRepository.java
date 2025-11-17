package com.bronyst.spring_multiple_datasource.order_repository;

import com.bronyst.spring_multiple_datasource.order_entities.Order;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends CrudRepository<Order, Long> {
}
