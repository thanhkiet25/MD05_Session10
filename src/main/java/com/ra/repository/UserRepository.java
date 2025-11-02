package com.ra.repository;

import com.ra.model.dto.response.UserLoginResponse;
import com.ra.model.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends  JpaRepository<User, Integer> {
    User findByUsername(String username);
    @Query("select u from User u where (:search is null or u.username like concat('%',:search,'%') )")
    Page<User> findByUsernameContaining(@Param("search") String search, Pageable pageable);

}
