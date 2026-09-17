package com.ing.sandbox.openrewrite;

import org.openrewrite.ExecutionContext;
import org.openrewrite.NlsRewrite;
import org.openrewrite.Recipe;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.JavaParser;
import org.openrewrite.java.JavaTemplate;
import org.openrewrite.java.MethodMatcher;
import org.openrewrite.java.tree.J;

public class ResponseEntityStatusCodeValueRecipe extends Recipe {
    private static final MethodMatcher GET_STATUS_CODE_VALUE_MATCHER = new MethodMatcher(
            "org.springframework.http.ResponseEntity getStatusCodeValue()"
    );

    @Override
    public @NlsRewrite.DisplayName String getDisplayName() {
        return "Migrate deprecated getStatusCodeValue() to getStatusCode().value()";
    }

    @Override
    public @NlsRewrite.Description String getDescription() {
        return "Since spiring 7 has remove getStatusCodeValue() we need to migrate to getStatusCode().value().";
    }


    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new JavaIsoVisitor<ExecutionContext>() {
            private static final JavaTemplate template = JavaTemplate
                    .builder("#{any(org.springframework.http.ResponseEntity)}.getStatusCode().value()")
                    .javaParser(JavaParser.fromJavaVersion().classpath(JavaParser.runtimeClasspath()))
                    .build();
            @Override
            public J.MethodInvocation visitMethodInvocation(J.MethodInvocation method, ExecutionContext executionContext) {
                J.MethodInvocation methodInvocation = super.visitMethodInvocation(method, executionContext);

                if(!GET_STATUS_CODE_VALUE_MATCHER.matches(methodInvocation) || methodInvocation.getSelect() == null) {
                    return methodInvocation;
                }

                return  template.apply(
                        getCursor(),
                        methodInvocation.getCoordinates().replace(),
                        methodInvocation.getSelect()
                );
            }
        };
    }
}
