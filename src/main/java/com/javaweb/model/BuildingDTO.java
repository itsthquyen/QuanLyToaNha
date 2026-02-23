package com.javaweb.model;


public class BuildingDTO {
	private String HoTen;
	private long MaToaNha;
	private Long SDT;
	private String TenToaNha;
	private String TenPho;
	private String Email;
	
	public long getMaToaNha() {
		return MaToaNha;
	}
	public void setMaToaNha(long l) {
		MaToaNha = l;
	}
	private String Quan;
	private String email;
	public String getHoTen() {
		return HoTen;
	}
	public void setHoTen(String hoTen) {
		HoTen = hoTen;
	}
	public Long getSDT() {
		return SDT;
	}
	public void setSDT(Long sDT) {
		SDT = sDT;
	}
	public String getTenToaNha() {
		return TenToaNha;
	}
	public void setTenToaNha(String tenToaNha) {
		TenToaNha = tenToaNha;
	}
	public String getTenPho() {
		return TenPho;
	}
	public void setTenPho(String tenPho) {
		TenPho = tenPho;
	}
	public String getQuan() {
		return Quan;
	}
	public void setQuan(String quan) {
		Quan = quan;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}


}
