package com.sampleCRUD.crudArtifact.service;

import java.util.List;
import java.util.Optional;

import com.sampleCRUD.crudArtifact.Person;
import com.sampleCRUD.crudArtifact.dto.PersonDto;

public interface PersonService {

	List<Person> findAll();
	long countAll();
	Optional<Person> findById(String id);
	Person create(PersonDto dto);
	Optional<Person> update(String id, PersonDto dto);
	boolean delete(String id);
}


