package org.example.repository;

import org.example.pojo.dto.UserDto;
import org.springframework.data.repository.CrudRepository;
import org.example.pojo.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<User, Integer> {

}
