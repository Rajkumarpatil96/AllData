package com.nexwave.track.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.nexwave.track.entity.Users;

public interface UserRepo  extends MongoRepository<Users, Integer>{

}
