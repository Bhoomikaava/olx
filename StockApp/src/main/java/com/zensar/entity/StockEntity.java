package com.zensar.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="STOCKS")
public class StockEntity {  //mapped to the database table
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column
	private int id;
	// to override the name of col in database
	//@Column(name="stockname", nullable=false,length=20)
	@Column
	private String name;
	@Column
	private int price;
	@Column
	private String market;
	
	public StockEntity() {
		super();
	}
	public StockEntity(int id, String name, int price, String market) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.market = market;
	}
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
	@Override
	public String toString() {
		return "StockEntity [id=" + id + ", name=" + name + ", price=" + price + ", market=" + market + "]";
	}
	
}
