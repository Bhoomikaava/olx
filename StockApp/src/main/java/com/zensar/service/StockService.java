package com.zensar.service;

import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.zensar.dto.StockDto;

public interface StockService {
	public StockDto createNewStock(@RequestBody StockDto stockDto);
	public StockDto updateStock(@RequestBody StockDto stockDto,@PathVariable("id")int stockId);
	public Boolean deleteStockById(@PathVariable("id")int stockId);
	public List<StockDto> getAllStocks();
	public StockDto getStockById(@PathVariable("id")int stockId);
}
