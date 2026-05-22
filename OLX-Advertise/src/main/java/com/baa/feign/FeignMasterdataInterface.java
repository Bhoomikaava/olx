package com.baa.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import com.ba.dto.MasterStatusDto;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@FeignClient("OLX-Masterdata")
public interface FeignMasterdataInterface {
	@CircuitBreaker(name = "OLX_MASTER", fallbackMethod = "fallbackMasterService")
    @GetMapping(value = "/olx/masterdata/advertise/status", produces = { MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE })
    public ResponseEntity<List<MasterStatusDto>> getStatus();
	
    default public ResponseEntity<Boolean> fallbackLoginService(String authToken, Exception e) {
        System.out.println("fallbackMasterService() called");
        return new ResponseEntity<Boolean>(false, HttpStatus.BAD_REQUEST);
    }
}
