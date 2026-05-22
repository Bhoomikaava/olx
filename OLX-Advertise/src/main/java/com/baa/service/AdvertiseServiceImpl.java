package com.baa.service;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.baa.dto.AdvertiseDto;
import com.baa.entity.AdvertiseEntity;
import com.baa.exception.InvalidAdvertiseIdException;
import com.baa.exception.InvalidTokenException;
import com.baa.feign.FeignLoginInterface;
import com.baa.repo.AdvertiseRepo;
import com.baa.security.JwtUtils;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.Metamodel;

@Service
public class AdvertiseServiceImpl implements AdvertiseService{
	
	@Autowired
	AdvertiseRepo advertiseRepo;
	@Autowired
	ModelMapper modelMapper;
	@Autowired
	EntityManager entityManager;
	JwtUtils jwtUtils=new JwtUtils();
	@Autowired
	FeignLoginInterface olxLoginInterface;
	
	@Override
	public AdvertiseDto postAdvertisement(AdvertiseDto advertiseDto, String auth) {
		// TODO Auto-generated method stub
		boolean result=olxLoginInterface.validatesToken(auth).getBody();
		if(result) {
		AdvertiseEntity advertiseEntity = modelMapper.map(advertiseDto, AdvertiseEntity.class);
	    advertiseEntity = advertiseRepo.save(advertiseEntity);
	    advertiseDto = modelMapper.map(advertiseEntity, AdvertiseDto.class);
	    return advertiseDto;
		}
		else {
			throw new InvalidTokenException();
		}
	}

	@Override
	public AdvertiseDto updateAdvertise(Integer Id, String auth, AdvertiseDto advertiseDto) {
		// TODO Auto-generated method stub
		modelMapper.getConfiguration().setSkipNullEnabled(true);
	    // String jwtToken = authToken.substring(7);
	    System.out.println("hi");
	    advertiseDto.setUsername(jwtUtils.extractUsername(auth));
	    Optional<AdvertiseEntity> AdvertiseById = advertiseRepo.findById(Id);
	    if (AdvertiseById.isPresent()) {
	        AdvertiseEntity advertiseEntity = AdvertiseById.get();
	        advertiseDto.setModifiedDate(LocalDate.now());
	        modelMapper.map(advertiseDto, advertiseEntity);

	        advertiseEntity = advertiseRepo.save(advertiseEntity);
	        return modelMapper.map(advertiseEntity, AdvertiseDto.class);
	    }
	    throw new InvalidAdvertiseIdException("" + Id);
	}

	@Override
	public List<AdvertiseDto> readAllAdvertise(String auth) {
		// TODO Auto-generated method stub
		Pageable page = (Pageable) PageRequest.of(1, 10);
	    String jwtToken = auth.substring(7);
	    List<AdvertiseEntity> listAdvertiseEntity = advertiseRepo.findByUsername(jwtUtils.extractUsername(auth));
	    return modelMapper.map(listAdvertiseEntity, new TypeToken<List<AdvertiseDto>>() {
	    }.getType());
	}

	@Override
	public AdvertiseDto readAdvertiseById(Integer Id, String auth) {
		// TODO Auto-generated method stub
		boolean result=olxLoginInterface.validatesToken(auth).getBody();
		if(result) {
		List<AdvertiseEntity> listAdvertiseEntity = advertiseRepo
	            .findByUsernameAndId(jwtUtils.extractUsername(auth), Id);
	    if (listAdvertiseEntity.size() == 0) {
	        throw new InvalidAdvertiseIdException("" + Id);
	    }
	    return modelMapper.map(listAdvertiseEntity.get(0), AdvertiseDto.class);
		}
		else {
			throw new InvalidTokenException();
		}
	}

	@Override
	public Boolean deleteAdvertise(Integer Id, String auth) {
		// TODO Auto-generated method stub
		String extractUsername = jwtUtils.extractUsername(auth);

	    List<AdvertiseEntity> deleteByUserNameAndId = advertiseRepo.findByUsernameAndId(extractUsername, Id);
	    if (deleteByUserNameAndId!=null && !deleteByUserNameAndId.isEmpty()) {
	    	AdvertiseEntity advertiseEntity=deleteByUserNameAndId.get(0);
	    	advertiseRepo.delete(advertiseEntity);
	        return true;
	    } 
	        return false;

	}

	@Override
	public List<AdvertiseDto> searchAdvertise(String searchText, Integer categoryId, String postedBy,
			String dateCondition, LocalDate onDate, LocalDate fromDate, LocalDate toDate, String sortedBy,
			int startIndex, int record) {
		// TODO Auto-generated method stub
		CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
	    CriteriaQuery<AdvertiseEntity> criteriaQuery = criteriaBuilder.createQuery(AdvertiseEntity.class);
	    Root<AdvertiseEntity> rootEntity = criteriaQuery.from(AdvertiseEntity.class);

	    Predicate predicateTitle = criteriaBuilder.and();
	    Predicate predicateDescription = criteriaBuilder.and();
	    Predicate predicateSearchText = criteriaBuilder.and();
	    Predicate predicateCategory = criteriaBuilder.and();
	    Predicate predicateDateCondition = criteriaBuilder.and();
	    Predicate predicatePostedBy = criteriaBuilder.and();
	    Predicate predicateFinal = criteriaBuilder.and();

	    if (searchText != null && !"".equalsIgnoreCase(searchText)) {
	        predicateTitle = criteriaBuilder.like(rootEntity.get("title"), "%" + searchText + "%");
	        predicateDescription = criteriaBuilder.like(rootEntity.get("description"), "%" + searchText + "%");
	        predicateSearchText = criteriaBuilder.or(predicateTitle, predicateDescription);
	    }

	    if (categoryId != 0) {
	        predicateCategory = criteriaBuilder.equal(rootEntity.get("categoryId"), categoryId);
	    }

	    // Write a code to create predicates for dateConditions, categoryId, posted_by etc.
	    if (postedBy != null && !"".equalsIgnoreCase(postedBy)) {
	        predicatePostedBy = criteriaBuilder.equal(rootEntity.get("userName"), postedBy);
	    }

	    if (dateCondition != null && !"".equalsIgnoreCase(dateCondition)) {
	        if (dateCondition.equalsIgnoreCase("equals")) {
	            predicateDateCondition = criteriaBuilder.equal(rootEntity.get("createdDate"), onDate);
	        }
	        if (dateCondition.equalsIgnoreCase("greaterthan")) {
	            predicateDateCondition = criteriaBuilder.greaterThan(rootEntity.get("createdDate"), fromDate);
	        }
	        if (dateCondition.equalsIgnoreCase("lessthan")) {
	            predicateDateCondition = criteriaBuilder.lessThan(rootEntity.get("createdDate"), fromDate);
	        }
	        if (dateCondition.equalsIgnoreCase("between")) {
	            predicateDateCondition = criteriaBuilder.between(rootEntity.get("createdDate"), fromDate, toDate);
	        }
	    }

	    predicateFinal = criteriaBuilder.and(predicateSearchText, predicateCategory, predicateDateCondition,
	            predicatePostedBy);

	    criteriaQuery.where(predicateFinal);
	    Metamodel metamodel = entityManager.getMetamodel();
	    EntityType<AdvertiseEntity> advertiseEntity_ = metamodel.entity(AdvertiseEntity.class);
	    if (advertiseEntity_.getDeclaredSingularAttributes().stream()
	            .anyMatch(n -> n.getName().equalsIgnoreCase(sortedBy))) {
	        criteriaQuery.orderBy(criteriaBuilder.desc(rootEntity.get(sortedBy.toString())));
	    }

	    TypedQuery<AdvertiseEntity> typedQuery = entityManager.createQuery(criteriaQuery);
	    typedQuery.setFirstResult(startIndex);
	    typedQuery.setMaxResults(record);
	    List<AdvertiseEntity> advertiseEntityList = typedQuery.getResultList();
	    System.out.println(advertiseEntityList.toString());
	    return modelMapper.map(advertiseEntityList, new TypeToken<List<AdvertiseDto>>() {
	    }.getType());
	}

	@Override
	public List<AdvertiseDto> searchAdvertiseByField(String searchText) {
		// TODO Auto-generated method stub
		 List<AdvertiseEntity> advertiseEntityList = advertiseRepo
		            .findByTitleContainingOrDescriptionContaining(searchText, searchText);
		    return modelMapper.map(advertiseEntityList, new TypeToken<List<AdvertiseDto>>() {
		    }.getType());
	}

	@Override
	public AdvertiseDto advertiseDetail(Integer Id, String auth) {
		// TODO Auto-generated method stub
	    AdvertiseEntity advertiseEntity = advertiseRepo.findById(Id)
	    		.orElseThrow(()->new InvalidAdvertiseIdException(String.valueOf(Id)));
	    return modelMapper.map(advertiseEntity, AdvertiseDto.class);
	}

}
