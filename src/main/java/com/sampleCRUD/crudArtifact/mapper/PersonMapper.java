package com.sampleCRUD.crudArtifact.mapper;

import java.util.List;
import java.util.stream.Collectors;

import com.sampleCRUD.crudArtifact.Address;
import com.sampleCRUD.crudArtifact.Person;
import com.sampleCRUD.crudArtifact.dto.AddressDto;
import com.sampleCRUD.crudArtifact.dto.PersonDto;

public class PersonMapper {

	public static PersonDto toDto(Person person) {
		if (person == null) return null;
		PersonDto dto = new PersonDto();
		dto.setId(person.getId());
		dto.setFirstName(person.getFirstName());
		dto.setLastName(person.getLastName());
		dto.setCallingName(person.getCallingName());
		dto.setDateOfBirth(person.getDateOfBirth());
		dto.setNic(person.getNic());
		dto.setAddresses(toAddressDtoList(person.getAddresses()));
		return dto;
	}

	public static Person toEntity(PersonDto dto) {
		if (dto == null) return null;
		Person p = new Person();
		p.setFirstName(dto.getFirstName());
		p.setLastName(dto.getLastName());
		p.setCallingName(dto.getCallingName());
		p.setDateOfBirth(dto.getDateOfBirth());
		p.setNic(dto.getNic());
		p.setAddresses(toAddressEntityList(dto.getAddresses()));
		return p;
	}

	public static void updateEntity(Person p, PersonDto dto) {
		p.setFirstName(dto.getFirstName());
		p.setLastName(dto.getLastName());
		p.setCallingName(dto.getCallingName());
		p.setDateOfBirth(dto.getDateOfBirth());
		p.setNic(dto.getNic());
		p.setAddresses(toAddressEntityList(dto.getAddresses()));
	}

	private static List<AddressDto> toAddressDtoList(List<Address> list) {
		if (list == null) return null;
		return list.stream().map(a -> {
			AddressDto d = new AddressDto();
			d.setNumber(a.getNumber());
			d.setStreet(a.getStreet());
			d.setCity(a.getCity());
			d.setDistrict(a.getDistrict());
			d.setProvince(a.getProvince());
			return d;
		}).collect(Collectors.toList());
	}

	private static List<Address> toAddressEntityList(List<AddressDto> list) {
		if (list == null) return null;
		return list.stream().map(d -> {
			Address a = new Address();
			a.setNumber(d.getNumber());
			a.setStreet(d.getStreet());
			a.setCity(d.getCity());
			a.setDistrict(d.getDistrict());
			a.setProvince(d.getProvince());
			return a;
		}).collect(Collectors.toList());
	}
}


