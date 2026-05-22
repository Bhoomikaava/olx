package com.ba.service;

import java.util.List;

import com.ba.dto.MasterCategoryDto;
import com.ba.dto.MasterStatusDto;

public interface MasterService {
	public List<MasterCategoryDto> getCategory();
	
	public List<MasterStatusDto> getStatus();

}
