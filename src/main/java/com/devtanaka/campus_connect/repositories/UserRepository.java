package com.devtanaka.campus_connect.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.devtanaka.campus_connect.model.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{

}
