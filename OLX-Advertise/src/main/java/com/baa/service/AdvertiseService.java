package com.baa.service;

import java.time.LocalDate;
import java.util.List;

import com.baa.dto.AdvertiseDto;

public interface AdvertiseService {
	
	public AdvertiseDto postAdvertisement(AdvertiseDto advertiseDto, String auth);
	public AdvertiseDto updateAdvertise(Integer Id,String auth, AdvertiseDto advertiseDto);
	public List<AdvertiseDto>readAllAdvertise(String auth);
	public AdvertiseDto readAdvertiseById(Integer Id, String auth);
	public Boolean deleteAdvertise(Integer Id, String auth);
	public List<AdvertiseDto> searchAdvertise(String searchText, Integer categoryId, String postedBy, String dateCondition,
			LocalDate onDate,LocalDate fromDate, LocalDate toDate,String sortedBy,int startIndex, int record);
	public List<AdvertiseDto> searchAdvertiseByField(String searchText);
	public AdvertiseDto advertiseDetail(Integer Id, String authToken);
}
