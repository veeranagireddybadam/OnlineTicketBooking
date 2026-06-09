package ec.edu.aspect;

import ec.edu.annotation.AuditLog;
import ec.edu.model.AuditTrail;
import ec.edu.service.AuditService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.lang.reflect.Method;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import jakarta.servlet.http.HttpServletRequest;

@Aspect
@Component
@RequiredArgsConstructor
@Slf4j
public class AuditAspect {

    private final AuditService auditService;

    @Around("@annotation(auditLog)")
    public Object auditMethod(ProceedingJoinPoint joinPoint, AuditLog auditLog) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object result = null;
        Exception exception = null;
        
        try {
            result = joinPoint.proceed();
            return result;
        } catch (Exception e) {
            exception = e;
            throw e;
        } finally {
            try {
                if (exception == null && !auditLog.logFailureOnly()) {
                    logSuccessfulExecution(joinPoint, auditLog);
                } else if (exception != null) {
                    logFailedExecution(joinPoint, auditLog, exception);
                }
            } catch (Exception e) {
                log.error("Failed to log audit: {}", e.getMessage(), e);
            }
        }
    }

    private void logSuccessfulExecution(ProceedingJoinPoint joinPoint, AuditLog auditLog) {
        try {
            MethodSignature signature = (MethodSignature) joinPoint.getSignature();
            Method method = signature.getMethod();
            
            String action = getAction(auditLog, method);
            String description = auditLog.description().isEmpty() ? 
                "Successfully executed " + method.getName() : auditLog.description();
            
            String userEmail = null;
            
            // For login method, extract email from arguments first (before authentication happens)
            if ("USER_LOGIN".equals(action)) {
                userEmail = extractEmailFromLoginArguments(joinPoint);
                log.debug("Email extracted from login arguments: {}", userEmail);
            }
            
            // If not login or email not found, try authentication context
            if (userEmail == null) {
                userEmail = getCurrentUserEmail();
                log.debug("Email from authentication context: {}", userEmail);
            }
            
            log.debug("Final userEmail for audit: {}", userEmail);
            
            auditService.logUserAction(
                userEmail,
                action,
                description,
                AuditTrail.AuditStatus.SUCCESS
            );
            
        } catch (Exception e) {
            log.error("Failed to log successful execution: {}", e.getMessage(), e);
        }
    }

    private void logFailedExecution(ProceedingJoinPoint joinPoint, AuditLog auditLog, Exception exception) {
        try {
            MethodSignature signature = (MethodSignature) joinPoint.getSignature();
            Method method = signature.getMethod();
            
            String action = getAction(auditLog, method);
            String description = auditLog.description().isEmpty() ? 
                "Failed to execute " + method.getName() + ": " + exception.getMessage() : auditLog.description();
            
            String userEmail = null;
            
            // For login method, extract email from arguments first (before authentication happens)
            if ("USER_LOGIN".equals(action)) {
                userEmail = extractEmailFromLoginArguments(joinPoint);
                log.debug("Email extracted from login arguments: {}", userEmail);
            }
            
            // If not login or email not found, try authentication context
            if (userEmail == null) {
                userEmail = getCurrentUserEmail();
                log.debug("Email from authentication context: {}", userEmail);
            }
            
            log.debug("Final userEmail for audit: {}", userEmail);
            
            auditService.logUserAction(
                userEmail,
                action,
                description,
                AuditTrail.AuditStatus.FAILURE
            );
            
        } catch (Exception e) {
            log.error("Failed to log failed execution: {}", e.getMessage(), e);
        }
    }
    
    private String extractEmailFromLoginArguments(ProceedingJoinPoint joinPoint) {
        try {
            Object[] args = joinPoint.getArgs();
            log.debug("Extracting email from {} arguments", args.length);
            
            for (int i = 0; i < args.length; i++) {
                Object arg = args[i];
                log.debug("Argument {}: {} - {}", i, arg != null ? arg.getClass().getSimpleName() : "null", arg);
                
                // Check if the argument is LoginRequest and extract email
                if (arg != null && "LoginRequest".equals(arg.getClass().getSimpleName())) {
                    try {
                        // Use reflection to get email field from LoginRequest
                        java.lang.reflect.Field emailField = arg.getClass().getDeclaredField("email");
                        emailField.setAccessible(true);
                        String email = (String) emailField.get(arg);
                        log.debug("Extracted email using reflection: {}", email);
                        return email;
                    } catch (NoSuchFieldException | IllegalAccessException e) {
                        log.debug("Could not access email field: {}", e.getMessage());
                        // Try getter method
                        try {
                            java.lang.reflect.Method getEmailMethod = arg.getClass().getMethod("getEmail");
                            String email = (String) getEmailMethod.invoke(arg);
                            log.debug("Extracted email using getter: {}", email);
                            return email;
                        } catch (Exception ex) {
                            log.debug("Could not extract email using getter: {}", ex.getMessage());
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.error("Failed to extract email from login arguments: {}", e.getMessage(), e);
        }
        return null;
    }

    private String getAction(AuditLog auditLog, Method method) {
        if (auditLog.action().isEmpty()) {
            return method.getName().toUpperCase();
        }
        return auditLog.action();
    }

    private String getCurrentUserEmail() {
        try {
            // Get email from authentication context
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            log.debug("Authentication: {}, authenticated: {}", 
                authentication != null ? authentication.getClass().getSimpleName() : "null",
                authentication != null && authentication.isAuthenticated());
            
            if (authentication != null && authentication.isAuthenticated()) {
                Object principal = authentication.getPrincipal();
                log.debug("Principal: {}", principal != null ? principal.getClass().getSimpleName() : "null");
                
                if (principal instanceof ec.edu.service.UserDetailsImpl) {
                    String email = ((ec.edu.service.UserDetailsImpl) principal).getUser().getEmail();
                    log.debug("Email from UserDetailsImpl: {}", email);
                    return email;
                }
                // Fallback to authentication name (which should be email)
                String name = authentication.getName();
                log.debug("Email from authentication name: {}", name);
                return name;
            }
            log.debug("No authentication context available");
            return null;
        } catch (Exception e) {
            log.error("Failed to get current user email: {}", e.getMessage(), e);
            return null;
        }
    }
}
