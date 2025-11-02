package com.ra.service;

import com.ra.model.dto.request.UserLoginDTO;
import com.ra.model.dto.request.UserRegisterDTO;
import com.ra.model.dto.response.DataResponse;
import com.ra.model.dto.response.PaginationResponse;
import com.ra.model.entity.User;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

public interface UserService {
    User findUserByUsername(String username);

    DataResponse<?> login(UserLoginDTO userLoginDTO);

    DataResponse<?> register(UserRegisterDTO userRegisterDTO);

    ResponseEntity<DataResponse<PaginationResponse<User>>> adminFindAllUserAndSearch(Pageable pageable , String searchUsername);

    User findById(Long id);

    ResponseEntity<DataResponse<String>> changeStatus(long id);
}
