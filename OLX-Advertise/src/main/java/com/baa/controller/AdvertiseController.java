package com.baa.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.baa.dto.AdvertiseDto;
import com.baa.service.AdvertiseService;

@RestController
@RequestMapping("/olx/advertise")
public class AdvertiseController {
	
	@Autowired
	AdvertiseService advertiseService;
	
	@PostMapping(value="/advertise")
	public ResponseEntity<AdvertiseDto> createAdvertise(@RequestHeader("Authorization") String auth, @RequestBody AdvertiseDto advertisedto){
		AdvertiseDto advertiseDto= advertiseService.postAdvertisement(advertisedto, auth);
		return new ResponseEntity<AdvertiseDto>(advertiseDto, HttpStatus.OK);
	}
	
	@PutMapping(value="/advertise/{id}")
	public ResponseEntity<AdvertiseDto> updateAdvertise(@RequestHeader("Authorization") String auth,  @RequestBody AdvertiseDto advertisedto, @PathVariable("id") Integer id){
		AdvertiseDto updateAdv= advertiseService.updateAdvertise(id, auth, advertisedto);
		return new ResponseEntity<AdvertiseDto>(updateAdv, HttpStatus.CREATED);
	}
	
	@GetMapping(value="/user/advertise")
	public ResponseEntity<List<AdvertiseDto>> readAllAdvertise(@RequestHeader("Authorization") String auth){
		String jwtToken=auth.substring(7);
		List<AdvertiseDto> listOfAdv = advertiseService.readAllAdvertise(auth);
		return new ResponseEntity<List<AdvertiseDto>>(listOfAdv, HttpStatus.OK);
	}
	
	@GetMapping(value="/user/advertise/{advertiseId}")
	public ResponseEntity<AdvertiseDto> readAdvertiseById(@RequestHeader("Authorization") String auth, @PathVariable("id") Integer id){
		String jwtToken=auth.substring(7);
		AdvertiseDto resAdv=advertiseService.readAdvertiseById(id, auth);
		return new ResponseEntity<AdvertiseDto>(resAdv, HttpStatus.OK);
	}

	@DeleteMapping(value="/user/advertise/{advertiseId}")
	public ResponseEntity<Boolean> deleteAdvertiseById(@RequestHeader("Authorization") String auth, @PathVariable("id") Integer id){
		String jwtToken=auth.substring(7);
		Boolean deleteAdv = advertiseService.deleteAdvertise(id, auth);
		if (deleteAdv)
			return new ResponseEntity<Boolean>(true, HttpStatus.OK);
		else
			return new ResponseEntity<Boolean>(false, HttpStatus.BAD_REQUEST);

	}
	
	@GetMapping(value="/advertise/search/filtercriteria")
	public ResponseEntity<List<AdvertiseDto>> searchAdvByFilter(
			@RequestParam(value = "searchText", required=false) String searchText,
			@RequestParam(value = "category", required=false) Integer category,
			@RequestParam(value = "postedBy", required=false) String postedBy,
			@RequestParam(value = "dateCondition", required=false) String dateCondition,
			@RequestParam(value = "onDate", required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate onDate,
			@RequestParam(value = "fromDate", required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate fromDate,
			@RequestParam(value = "toDate", required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate toDate,
			@RequestParam(value = "sortBy", required=false) String sortBy,
			@RequestParam(value = "startIndex", required=false, defaultValue="0") Integer startIndex,
			@RequestParam(value = "records", required=false, defaultValue="0") Integer records){
		List<AdvertiseDto> advDto= advertiseService.searchAdvertise(searchText, category, postedBy, dateCondition, onDate, fromDate, toDate, postedBy, startIndex, records);
		return new ResponseEntity<List<AdvertiseDto>>(advDto, HttpStatus.OK);	
	}

	@GetMapping(value="/advertise/search")
	public ResponseEntity<List<AdvertiseDto>> searchAdvByAllField(@RequestParam(value="searchText", required=false) String searchText){
		List<AdvertiseDto> advDto= advertiseService.searchAdvertiseByField(searchText);
		return new ResponseEntity<List<AdvertiseDto>>(advDto, HttpStatus.OK);
	}
	
	@GetMapping(value="/advertise/{advertiseId}")
	public ResponseEntity<AdvertiseDto> getAdvertiseById(@RequestHeader("Authorization") String auth, @PathVariable("id") Integer id){
		String jwtToken=auth.substring(7);
		AdvertiseDto advDet = advertiseService.advertiseDetail(id, auth);
		return new ResponseEntity<AdvertiseDto>(advDet, HttpStatus.OK);
	}
}
