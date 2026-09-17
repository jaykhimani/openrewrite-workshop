package com.ing.sandbox.openrewrite;

import org.junit.jupiter.api.Test;
import org.openrewrite.InMemoryExecutionContext;
import org.openrewrite.java.JavaParser;
import org.openrewrite.java.MethodMatcher;
import org.openrewrite.test.RecipeSpec;
import org.openrewrite.test.RewriteTest;

import static org.openrewrite.java.Assertions.java;

public class ResponseEntityStatusCodeValueRecipeTest implements RewriteTest {

    @Override
    public void defaults(RecipeSpec spec) {
        spec.recipe(new ResponseEntityStatusCodeValueRecipe()
        ).parser(JavaParser.fromJavaVersion()
                .classpath("spring-web-6.2.15"))
        ;
    }

    @Test
    void migrate() {
        rewriteRun(
                java(
                        """
                                import org.springframework.http.ResponseEntity;
                                
                                public class MyClass {
                                    public ResponseEntity<String> hello() {
                                        ResponseEntity<String> responseEntity = ResponseEntity.ok("hello");
                                        int code = responseEntity.getStatusCodeValue();
                                        return responseEntity;
                                    }
                                }
                                """,
                        """
                                import org.springframework.http.ResponseEntity;
                                
                                public class MyClass {
                                    public ResponseEntity<String> hello() {
                                        ResponseEntity<String> responseEntity = ResponseEntity.ok("hello");
                                        int code = responseEntity.getStatusCode().value();
                                        return responseEntity;
                                    }
                                }
                                """

                )
        );
    }
}
