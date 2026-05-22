package com.ba.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ba.dto.MasterCategoryDto;
import com.ba.dto.MasterStatusDto;
import com.ba.service.MasterService;

@RestController
@RequestMapping("/olx/masterdata")
public class MasterController {
	@Autowired
	MasterService masterService;
	
	@GetMapping(value="/advertise/category")
	public ResponseEntity<List<MasterCategoryDto>> getCategory(){
		List<MasterCategoryDto> category=masterService.getCategory();
		return new ResponseEntity<List<MasterCategoryDto>>(category, HttpStatus.OK);
	}
	
	@GetMapping(value="/advertise/status")
	public ResponseEntity<List<MasterStatusDto>> getStatus(){
		List<MasterStatusDto> status=masterService.getStatus();
		return new ResponseEntity<List<MasterStatusDto>>(status, HttpStatus.OK);
		
	}

}
