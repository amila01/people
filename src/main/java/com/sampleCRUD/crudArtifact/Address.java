package com.sampleCRUD.crudArtifact;

public class Address {

	private String number;
	private String street;
	private String city;
	private String district;
	private String province;

	public Address() {}

	public Address(String number, String street, String city, String district, String province) {
		this.number = number;
		this.street = street;
		this.city = city;
		this.district = district;
		this.province = province;
	}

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


