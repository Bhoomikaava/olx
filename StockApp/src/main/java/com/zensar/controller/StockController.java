package com.zensar.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zensar.dto.StockDto;
import com.zensar.service.StockService;

@RestController
@RequestMapping("/zenstockapp")
public class StockController {
	
	@Autowired
	StockService stockService;
	
	@PostMapping(value="/stock")
	public ResponseEntity<StockDto> createNewStock(@RequestBody StockDto stockDto){
//		stockDto.setId(stocks.size()+1);
//		stocks.add(stockDto);
//		return new ResponseEntity<StockDto>(stockDto, HttpStatus.CREATED);
		return new ResponseEntity<StockDto>(stockService.createNewStock(stockDto),HttpStatus.CREATED);
	}
	
	@PutMapping(value="/stock/{id}")
	public ResponseEntity<StockDto> updateStock(@RequestBody StockDto stockDto,@PathVariable("id")int stockId){
//		StockDto originalStockDto= stocks.stream().filter((StockDto stock)->stock.getId()==stockId).findFirst().get();
//		originalStockDto.setMarket(stockDto.getMarket());
//		originalStockDto.setName(stockDto.getName());
//		originalStockDto.setPrice(stockDto.getPrice());
//		return new ResponseEntity<StockDto>(originalStockDto, HttpStatus.OK);
		return new ResponseEntity<StockDto>(stockService.updateStock(stockDto, stockId),HttpStatus.OK);
	}
	
	@DeleteMapping(value="/stock/{id}")
	public ResponseEntity<Boolean> deleteStockById(@PathVariable("id")int stockId){
//		StockDto originalStockDto= stocks.stream().filter((StockDto stock)->stock.getId()==stockId).findFirst().get();
//		boolean isRemoved= stocks.remove(originalStockDto);
//		return new ResponseEntity<Boolean>(isRemoved,HttpStatus.OK) ;
		return new ResponseEntity<Boolean>(stockService.deleteStockById(stockId),HttpStatus.OK);
	}

	
	@GetMapping(value="/stocks")
	public ResponseEntity<List<StockDto>> getAllStocks(){
//		return new ResponseEntity<List<StockDto>>(stocks, HttpStatus.OK);	
		return new ResponseEntity<List<StockDto>>(stockService.getAllStocks(),HttpStatus.OK);
	}
	
	@GetMapping(value="/stock/{id}")
	public ResponseEntity<StockDto> getStockById(@PathVariable("id")int stockId){
//		StockDto stockDto= stocks.stream().filter((StockDto stock)->stock.getId()==stockId).findFirst().get();
//		return new ResponseEntity<StockDto>(stockDto, HttpStatus.OK);
		return new ResponseEntity<StockDto>(stockService.getStockById(stockId),HttpStatus.OK);
	}
	
//	static List<StockDto> stocks=new ArrayList<>();
//	static {
//		stocks.add(new StockDto(1,"TCS",2500,"BSE"));
//		stocks.add(new StockDto(2,"Infosys",2300,"BSE"));
//		stocks.add(new StockDto(3,"Wipro",2000,"BSE"));
//	}
}
