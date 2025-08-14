package com.example.activity_service.repository;

import com.example.activity_service.model.Activity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityRepository extends MongoRepository<Activity, Object> {
    List<Activity> findAllByUserId(String userId);
}
