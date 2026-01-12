package com.example.travelbooking.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import org.springframework.stereotype.Component;

@Aspect
@Component
public class BookingAspect {

	
	@Around("execution(* com.example.travelbooking.controller.*.*(..))")
	public Object log(ProceedingJoinPoint joinPoint) throws Throwable {
	System.out.println("Request: " + joinPoint.getSignature());
	Object result = joinPoint.proceed();
	System.out.println("Response: " + result);
	return result;
	}

}
