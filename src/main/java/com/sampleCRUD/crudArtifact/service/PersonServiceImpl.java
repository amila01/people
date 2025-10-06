package com.sampleCRUD.crudArtifact.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.sampleCRUD.crudArtifact.Person;
import com.sampleCRUD.crudArtifact.PersonRepository;
import com.sampleCRUD.crudArtifact.dto.PersonDto;
import com.sampleCRUD.crudArtifact.mapper.PersonMapper;

@Service
public class PersonServiceImpl implements PersonService {

	private final PersonRepository personRepository;

	public PersonServiceImpl(PersonRepository personRepository) {
		this.personRepository = personRepository;
	}

	@Override
	public List<Person> findAll() {
		return personRepository.findAll();
	}

	@Override
	public long countAll() {
		return personRepository.count();
	}

	@Override
	public Optional<Person> findById(String id) {
		return personRepository.findById(id);
	}

	@Override
	public Person create(PersonDto dto) {
		if (personRepository.findByNic(dto.getNic()) != null) {
			throw new IllegalArgumentException("user already exist");
		}
		Person p = PersonMapper.toEntity(dto);
		return personRepository.save(p);
	}

	@Override
	public Optional<Person> update(String id, PersonDto dto) {
		return personRepository.findById(id).map(existing -> {
			if (dto.getNic() != null && !dto.getNic().equals(existing.getNic())) {
				if (personRepository.findByNic(dto.getNic()) != null) {
					throw new IllegalArgumentException("user already exist");
				}
			}
			PersonMapper.updateEntity(existing, dto);
			return personRepository.save(existing);
		});
	}

	@Override
	public boolean delete(String id) {
		if (!personRepository.existsById(id)) {
			return false;
		}
		personRepository.deleteById(id);
		return true;
	}
}


