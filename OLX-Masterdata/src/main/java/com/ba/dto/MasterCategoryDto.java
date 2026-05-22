package com.ba.dto;

public class MasterCategoryDto {
	private Integer id;
	private String category;
	public MasterCategoryDto() {
		super();
	}
	public MasterCategoryDto(Integer id, String category) {
		super();
		this.id = id;
		this.category = category;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	@Override
	public String toString() {
		return "MasterCategoryDto [id=" + id + ", category=" + category + "]";
	}
	

}
