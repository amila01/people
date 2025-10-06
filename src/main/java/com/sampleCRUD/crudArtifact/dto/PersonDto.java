package com.sampleCRUD.crudArtifact.dto;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PersonDto {

	private String id;
	@NotBlank
	private String firstName;
	@NotBlank
	private String lastName;
	private String callingName;
	@NotNull
	private LocalDate dateOfBirth;
	@NotBlank
	private String nic;
	@NotNull
	private List<@NotNull AddressDto> addresses;

	public PersonDto() {}

	public String getId() { return id; }
	public void setId(String id) { this.id = id; }

	public String getFirstName() { return firstName; }
	public void setFirstName(String firstName) { this.firstName = firstName; }

	public String getLastName() { return lastName; }
	public void setLastName(String lastName) { this.lastName = lastName; }

	public String getCallingName() { return callingName; }
	public void setCallingName(String callingName) { this.callingName = callingName; }

	public LocalDate getDateOfBirth() { return dateOfBirth; }
	public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

	public String getNic() { return nic; }
	public void setNic(String nic) { this.nic = nic; }

	public List<AddressDto> getAddresses() { return addresses; }
	public void setAddresses(List<AddressDto> addresses) { this.addresses = addresses; }
}


