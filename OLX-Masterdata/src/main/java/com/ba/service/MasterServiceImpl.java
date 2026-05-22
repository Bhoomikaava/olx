package com.ba.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ba.dto.MasterCategoryDto;
import com.ba.dto.MasterStatusDto;
import com.ba.entity.MasterCategoryEntity;
import com.ba.entity.MasterStatusEntity;
import com.ba.repo.MasterCategoryRepo;
import com.ba.repo.MasterStatusRepo;


@Service
public class MasterServiceImpl implements MasterService{
	
	@Autowired
	MasterCategoryRepo masterCategoryRepo;
	
	@Autowired
	MasterStatusRepo masterStatusRepo;
	
	@Autowired
	ModelMapper modelMapper;
	
	
	@Override
	public List<MasterCategoryDto> getCategory() {
		// TODO Auto-generated method stub
		List<MasterCategoryEntity> categoryEntities = masterCategoryRepo.findAll();
        List<MasterCategoryDto> categoryDtos = new ArrayList<>();

        for (MasterCategoryEntity categoryEntity : categoryEntities) {
        	MasterCategoryDto categoryDto = modelMapper.map(categoryEntity, MasterCategoryDto.class);
            categoryDtos.add(categoryDto);
        }
        return categoryDtos;
	}

	@Override
	public List<MasterStatusDto> getStatus() {
		// TODO Auto-generated method stub
		List<MasterStatusEntity> statusEntities = masterStatusRepo.findAll();
        List<MasterStatusDto> statusDtos = new ArrayList<>();

        for (MasterStatusEntity statusEntity : statusEntities) {
        	MasterStatusDto statusDto = modelMapper.map(statusEntity, MasterStatusDto.class);
            statusDtos.add(statusDto);
        }
        return statusDtos;
	}

}
