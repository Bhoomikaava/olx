package com.ba.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ba.entity.LoginEntity;

@Repository
public interface LoginRepo extends JpaRepository<LoginEntity,Integer>{
	List<LoginEntity> findByUsername(String username);
}
