package com.ing.sandbox.openrewrite;

import org.junit.jupiter.api.Test;
import org.openrewrite.java.JavaParser;
import org.openrewrite.java.TreeVisitingPrinter;

public class LstTest {
    @Test
    void printLst() {
        var parser = JavaParser.fromJavaVersion().build();

        var sources = parser.parse("""
                package com.example.service;
                
                import org.springframework.stereotype.Service;
                import org.springframework.beans.factory.annotation.Autowired;
                
                import java.util.List;
                import java.util.Optional;
                
                @Service
                public class OrderService {
                
                    // Order repository deals with order data source
                    private final OrderRepository repository;
                
                    @Autowired
                    public OrderService(OrderRepository repository) {
                        this.repository = repository;
                    }
                
                    public List<Order> findAll() {
                        return repository.findAll();
                    }
                
                    public Optional<Order> findById(Long id) {
                        // fetch order by id by invoking repository
                        return repository.findById(id);
                    }
                
                    public Order save(Order order) {
                        return repository.save(order);
                    }
                }
                """);

        sources.forEach(cu -> System.out.println(TreeVisitingPrinter.printTree(cu)));
    }
}
