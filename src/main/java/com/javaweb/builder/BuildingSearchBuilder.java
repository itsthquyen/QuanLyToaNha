package com.javaweb.builder;

public class BuildingSearchBuilder {
	private String hoten;
	private long matoanha;
	private Long sdt;
	private String tentoanha;
	private String tenpho;
	private String email;
	private String quan;
	
	private BuildingSearchBuilder(Builder builder) {
		this.hoten = builder.hoten;
		this.matoanha = builder.matoanha;
		this.sdt = builder.sdt;
		this.tentoanha = builder.tentoanha;
		this.tenpho = builder.tenpho;
		this.email = builder.email;
		this.quan = builder.quan;
	}
	 
	public String getHoTen() {
		return hoten;
	}
	public long getMaToaNha() {
		return matoanha;
	}
	public Long getSDT() {
		return sdt;
	}
	public String getTenToaNha() {
		return tentoanha;
	}
	public String getTenPho() {
		return tenpho;
	}
	public String getEmail() {
		return email;
	}
	public String getQuan() {
		return quan;
	}

	public static class Builder {
		private String hoten;
		private long matoanha;
		private Long sdt;
		private String tentoanha;
		private String tenpho;
		private String email;
		private String quan;
		
		public Builder setHoTen(String hoTen) {
			this.hoten = hoTen;
			return this;
		}
		public Builder setMaToaNha(long maToaNha) {
			this.matoanha = maToaNha;
			return this;
		}
		public Builder setSDT(Long sDT) {
			this.sdt = sDT;
			return this;
		}
		public Builder setTenToaNha(String tenToaNha) {
			this.tentoanha = tenToaNha;
			return this;
		}
		public Builder setTenPho(String tenPho) {
			this.tenpho = tenPho;
			return this;
		}
		public Builder setEmail(String email) {
			this.email = email;
			return this;
		}
		public Builder setQuan(String quan) {
			this.quan = quan;
			return this;
		}
		
		public BuildingSearchBuilder buil() {
			return new BuildingSearchBuilder(this);
		}
		
	}

}
