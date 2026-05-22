package com.zensar.dto;


public class StockDto {
	private int id;
	private String name;
	private int price;
	private String market;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getMarket() {
		return market;
	}
	public void setMarket(String market) {
		this.market = market;
	}
	public StockDto(int id, String name, int price, String market) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.market = market;
	}
	public StockDto() {
		super();
	}
	@Override
	public String toString() {
		return "StockDto [id=" + id + ", name=" + name + ", price=" + price + ", market=" + market + "]";
	}
	
	
}
