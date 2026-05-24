package app.product.ex04.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


@Aspect
@Component
public class ExceptionLoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(ExceptionLoggingAspect.class);

    @AfterThrowing(pointcut = "execution(* app.product.ex04.service.*.*(..))", throwing = "exception")
    public void logServiceException(JoinPoint joinPoint, Throwable exception) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        String exceptionType = exception.getClass().getSimpleName();
        String exceptionMessage = exception.getMessage();

        // Log detailed error information for operations team
        logger.error(
            "═══════════════════════════════════════════════════════════\n" +
            "EXCEPTION CAUGHT IN SERVICE LAYER\n" +
            "───────────────────────────────────────────────────────────\n" +
            "Class: {}\n" +
            "Method: {}\n" +
            "Exception Type: {}\n" +
            "Exception Message: {}\n" +
            "═══════════════════════════════════════════════════════════",
            className, methodName, exceptionType, exceptionMessage
        );
    }
}

