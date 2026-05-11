package com.neftverification_service.repository;

import com.neftverification_service.entity.Ifsc_Master;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface IfscVerficationRepository  extends MongoRepository<Ifsc_Master,String> {

   // Optional<Ifsc_Master> findByIfscCode(String ifscCode);
}

