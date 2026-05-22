package com.baa.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.baa.entity.AdvertiseEntity;

public interface AdvertiseRepo extends JpaRepository<AdvertiseEntity,Integer>{
	
	public List<AdvertiseEntity> findByUsername(String username);
	public List<AdvertiseEntity> findByUsernameAndId(String username,Integer Id);
	public List<AdvertiseEntity> findByTitleContainingOrDescriptionContaining(String title, String description);

}
