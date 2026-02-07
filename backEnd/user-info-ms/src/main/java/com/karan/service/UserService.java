package com.karan.service;

import java.util.List;
import com.karan.model.dto.UserDTO;

public interface UserService {

    UserDTO addUser(UserDTO userDTO);

    UserDTO fetchUserDetailsById(Long id);

    List<UserDTO> fetchAllUsers();

    UserDTO updateUser(Long id, UserDTO userDTO);

    void deleteUser(Long id);
}
