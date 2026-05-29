package com.appfinder.loggin.repositories;

import com.appfinder.loggin.models.UserModels;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUserRepository extends JpaRepository<UserModels, Long> {

}
