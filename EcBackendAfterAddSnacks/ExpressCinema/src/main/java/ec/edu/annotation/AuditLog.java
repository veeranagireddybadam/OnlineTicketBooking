package ec.edu.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface AuditLog {
    
    String action() default "";
    
    String module() default "GENERAL";
    
    boolean logRequest() default true;
    
    boolean logResponse() default true;
    
    boolean logParameters() default true;
    
    boolean logExecutionTime() default true;
    
    String[] excludeParams() default {};
    
    boolean logFailureOnly() default false;
    
    String description() default "";
}
