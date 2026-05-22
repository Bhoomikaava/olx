package com.ba.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ba.entity.MasterCategoryEntity;

public interface MasterCategoryRepo extends JpaRepository<MasterCategoryEntity,Integer>{

}
