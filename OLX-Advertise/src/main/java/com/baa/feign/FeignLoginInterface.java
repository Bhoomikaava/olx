package com.baa.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@FeignClient("OLX-Login")
public interface FeignLoginInterface {
	@CircuitBreaker(name="AUTH_TOKEN_VALIDATION",fallbackMethod="fallbackLogicService")
    //feign client code
    @GetMapping(value="/olx/login/user/token/validate")
    public ResponseEntity<Boolean> validatesToken(@RequestHeader("Authorization")String auth);
    
    default public ResponseEntity<Boolean> fallbackLogicService(String auth,Exception e){
        System.out.println("fallbackLogicService() called");
        return new ResponseEntity<Boolean>(false,HttpStatus.BAD_REQUEST);
    }

}
