package com.ba.repo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.ba.entity.UserDocument;

@Repository
public interface BlackListedTokensRepo extends MongoRepository<UserDocument,Integer>{
	List<UserDocument> findByUsername(String username);
}
