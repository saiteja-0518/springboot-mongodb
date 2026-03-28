package com.example.demo;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface CseRepo extends MongoRepository<CseEntity,Integer> {

}
