package com.sampleCRUD.crudArtifact.dto;

import jakarta.validation.constraints.NotBlank;

public class AddressDto {

	@NotBlank
	private String number;
	@NotBlank
	private String street;
	@NotBlank
	private String city;
	@NotBlank
	private String district;
	@NotBlank
	private String province;

	public AddressDto() {}

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getProvince() {
		return province;
	}

	public void setProvince(String province) {
		this.province = province;
	}
}


