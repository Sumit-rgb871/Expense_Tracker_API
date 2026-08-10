package com.sumit.expensetracker.service;

import com.sumit.expensetracker.dto.UserRequestDTO;
import com.sumit.expensetracker.dto.UserResponseDTO;
import com.sumit.expensetracker.entity.User;
import com.sumit.expensetracker.exception.EmailAlreadyExistsException;
import com.sumit.expensetracker.exception.ResourceNotFoundException;
import com.sumit.expensetracker.reposiratory.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    // Constructor Injection
    public UserService(UserRepository userRepository,
                       BCryptPasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Save User
    public UserResponseDTO saveUser(UserRequestDTO userRequestDTO) {

        if (userRepository.existsByEmail(userRequestDTO.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        // DTO -> Entity Mapping
        User user = new User();
        user.setName(userRequestDTO.getName());
        user.setEmail(userRequestDTO.getEmail());
        user.setPassword(passwordEncoder.encode(userRequestDTO.getPassword()));

        // Save into Database
        User savedUser = userRepository.save(user);

        // Entity -> Response DTO Mapping
        UserResponseDTO responseDTO = new UserResponseDTO();
        responseDTO.setId(savedUser.getId());
        responseDTO.setName(savedUser.getName());
        responseDTO.setEmail(savedUser.getEmail());

        return responseDTO;
    }

    // Get All Users (We'll convert this to DTOs in the next step)
    public List<UserResponseDTO> getAllUsers() {

        List<User> users = userRepository.findAll();

        List<UserResponseDTO> responseList = new ArrayList<>();

        for (User user : users) {

            UserResponseDTO responseDTO = new UserResponseDTO();

            responseDTO.setId(user.getId());
            responseDTO.setName(user.getName());
            responseDTO.setEmail(user.getEmail());

            responseList.add(responseDTO);
        }

        return responseList;
    }
    public UserResponseDTO getUserById(Long id) {

        Optional<User> optionalUser = userRepository.findById(id);

        if (optionalUser.isPresent()) {

            User user = optionalUser.get();

            UserResponseDTO responseDTO = new UserResponseDTO();

            responseDTO.setId(user.getId());
            responseDTO.setName(user.getName());
            responseDTO.setEmail(user.getEmail());

            return responseDTO;
        }

        throw new ResourceNotFoundException("User not found with ID: " + id);
    }
    public UserResponseDTO updateUser(Long id, UserRequestDTO userRequestDTO) {

        Optional<User> optionalUser = userRepository.findById(id);

        if(optionalUser.isPresent()){

            User user = optionalUser.get();

            user.setName(userRequestDTO.getName());
            user.setEmail(userRequestDTO.getEmail());
            user.setPassword(userRequestDTO.getPassword());

            User updatedUser = userRepository.save(user);

            UserResponseDTO responseDTO = new UserResponseDTO();

            responseDTO.setId(updatedUser.getId());
            responseDTO.setName(updatedUser.getName());
            responseDTO.setEmail(updatedUser.getEmail());

            return responseDTO;
        }

        return null;
    }
    public String deleteUser(Long id){

        if(userRepository.existsById(id)){
            userRepository.deleteById(id);
            return "User deleted successfully";
        }

        return "User not found";
    }
}