package com.sampleCRUD.crudArtifact;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface PersonRepository extends MongoRepository<Person, String> {
    Person findByNic(String nic);
}


