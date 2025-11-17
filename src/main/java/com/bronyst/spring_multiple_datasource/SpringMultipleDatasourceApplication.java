package com.bronyst.spring_multiple_datasource;

import com.bronyst.spring_multiple_datasource.order_entities.Order;
import com.bronyst.spring_multiple_datasource.order_repository.OrderRepository;
import com.bronyst.spring_multiple_datasource.product_entites.Product;
import com.bronyst.spring_multiple_datasource.product_repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;

@SpringBootApplication
public class SpringMultipleDatasourceApplication implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

	public static void main(String[] args) {
		SpringApplication.run(SpringMultipleDatasourceApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        // save to mysql
         Product product = Product.builder()
                 .name("Iphone 15 Pro")
                 .price(100_000.50)
                 .build();
         productRepository.save(product);

         // save to postgres
        Order order = Order.builder()
                .orderFrom("Nyadero Brian")
                .orderDate(LocalDateTime.now())
                .build();
        orderRepository.save(order);
    }
}
