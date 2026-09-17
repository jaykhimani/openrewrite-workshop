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
                
                @Service
                public class OrderService {
                    // Order repository deals with order data source
                    private final OrderRepository repository;
                
                    public Boolean orderExists(Long id) {
                        // fetch order by id by invoking repository
                        return repository.orderExists(id);
                    }
                }
                """);

        sources.forEach(cu -> System.out.println(TreeVisitingPrinter.printTree(cu)));
    }
}
