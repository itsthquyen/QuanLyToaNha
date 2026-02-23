package com.javaweb.model;

import javax.persistence.Column;

public class BuildingRequestDTO {
private long makh;
	

	private String hoten;
	

	private long matoanha;
	
	private String email;
	
	

	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public long getMakh() {
		return makh;
	}


	public void setMakh(long makh) {
		this.makh = makh;
	}


	public String getHoten() {
		return hoten;
	}


	public void setHoten(String hoten) {
		this.hoten = hoten;
	}


	public long getMatoanha() {
		return matoanha;
	}


	public void setMatoanha(long matoanha) {
		this.matoanha = matoanha;
	}


	public Long getSdt() {
		return sdt;
	}


	public void setSdt(Long sdt) {
		this.sdt = sdt;
	}


	private Long sdt;

}
