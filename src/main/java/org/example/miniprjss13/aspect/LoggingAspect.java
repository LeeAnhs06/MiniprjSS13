package org.example.miniprjss13.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before(
            "execution(* org.example.miniprjss13.service.SupplyService.*(..))"
    )
    public void log(JoinPoint joinPoint) {

        System.out.println(
                "Method: "
                + joinPoint.getSignature().getName()
        );
    }
}