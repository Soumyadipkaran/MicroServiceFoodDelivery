package com.karan.service;

import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.karan.mapper.UserMapper;
import com.karan.model.dto.UserDTO;
import com.karan.model.entity.User;
import com.karan.repository.UserRepository;

@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserDTO addUser(UserDTO userDTO) {
        User user = userRepository.save(userMapper.mapUserDTOToUser(userDTO));
        return userMapper.mapUserToUserDTO(user);
    }

    @Override
    public UserDTO fetchUserDetailsById(Long id) {
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent()) {
            return userMapper.mapUserToUserDTO(user.get());
        }
        return null;
    }

    @Override
    public List<UserDTO> fetchAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUserToUserDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO updateUser(Long id, UserDTO userDTO) {
        Optional<User> existing = userRepository.findById(id);
        if (existing.isPresent()) {
            User user = userMapper.mapUserDTOToUser(userDTO);
            user.setUserId(id);
            User saved = userRepository.save(user);
            return userMapper.mapUserToUserDTO(saved);
        }
        return null;
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
