package com.example.modal.repository;

import com.example.modal.models.usermodel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface geminirepository extends MongoRepository<usermodel, String> {

}
