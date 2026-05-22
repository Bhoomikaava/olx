package com.ba.dto;

public class MasterStatusDto {
	private Integer id;
	private String status;
	public MasterStatusDto() {
		super();
	}
	public MasterStatusDto(Integer id, String status) {
		super();
		this.id = id;
		this.status = status;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "MasterStatusDto [id=" + id + ", status=" + status + "]";
	}

}
