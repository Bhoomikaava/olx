
package com.zensar.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zensar.dto.StockDto;
import com.zensar.entity.StockEntity;
import com.zensar.exception.InvalidStockIdException;
import com.zensar.repo.StockRepo;

@Service
public class StockServiceImpl implements StockService {
	
	@Autowired
	StockRepo stockRepo;

	//it converts entity to dto and viceversa
	@Autowired
	ModelMapper modelMapper;
	
//	static List<StockDto> stocks=new ArrayList<>();
//	static {
//		stocks.add(new StockDto(1,"TCS",2500,"BSE"));
//		stocks.add(new StockDto(2,"Infosys",2300,"BSE"));
//		stocks.add(new StockDto(3,"Wipro",2000,"BSE"));
//	}
	
	//dto into entity
	private StockEntity getStockEntity(StockDto stockdto) {
		StockEntity stockEntity=modelMapper.map(stockdto, StockEntity.class);
		return stockEntity;
		//without modelMapper
		//return new StockEntity(stockdto.getId(),stockdto.getName(),stockdto.getPrice(),stockdto.getMarket());
	}
	
//	private StockEntity getStockEntity(StockDto stockdto) {
//		//if my properties of dto and entity are not matching ie in dto Marketname, in entity name this is a mismatch at that time we do this
//		TypeMap<StockDto,StockEntity> typeMap=modelMapper.typeMap(StockDto.class, StockEntity.class);
//		typeMap.addMapping(StockDto::getMarketname, StockEntity::setMarket);
//		StockEntity stockEntity=modelMapper.map(stockdto, StockEntity.class);
//		return stockEntity;
//	}
	
	//entity into dto
	private StockDto getStockDto(StockEntity stockentity) {
		StockDto stockDto=modelMapper.map(stockentity, StockDto.class);
		return stockDto;
		//return new StockDto(stockentity.getId(),stockentity.getName(),stockentity.getPrice(),stockentity.getMarket());
	}
	
	@Override
	public StockDto createNewStock(StockDto stockDto) {
		StockEntity stockentity=stockRepo.save(getStockEntity(stockDto));
		return getStockDto(stockentity);
	}
	
	@Override
	public StockDto updateStock(StockDto stockDto, int stockId) {
		Optional<StockEntity> opstock=stockRepo.findById(stockId);
		if(opstock.isPresent()) {
			StockEntity stockentity=opstock.get();
			stockentity.setMarket(stockDto.getMarket());
			stockentity.setName(stockDto.getName());
			stockentity.setPrice(stockDto.getPrice());
			stockentity=stockRepo.save(stockentity);
			return getStockDto(stockentity);
		}
		throw new InvalidStockIdException(""+stockId);
	}
	
	@Override
	public Boolean deleteStockById(int stockId) {
		stockRepo.deleteById(stockId);
		return true;
	}
	@Override
	public List<StockDto> getAllStocks() {
		List<StockEntity> stockEntityList= stockRepo.findAll();
		List<StockDto> stockDtoList=new ArrayList<>();
		for(StockEntity stockEntity: stockEntityList) {
			stockDtoList.add(getStockDto(stockEntity));
		}
		return stockDtoList;
	}
	@Override
	public StockDto getStockById(int stockId) {
		Optional<StockEntity> stockEntity= stockRepo.findById(stockId);
		if(stockEntity.isPresent()) {
			return getStockDto(stockEntity.get());
		}
		else {
			throw new InvalidStockIdException(""+stockId);
		}
		
	}
	
}
