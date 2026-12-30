package com.showsphere.backend.service;

import com.showsphere.backend.dto.UserRequestDTO;
import com.showsphere.backend.dto.UserResponseDTO;
import com.showsphere.backend.entity.User;
import com.showsphere.backend.exception.DuplicateResourceException;
import com.showsphere.backend.exception.ResourceNotFoundException;
import com.showsphere.backend.mapper.UserMapper;
import com.showsphere.backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    };
    //1.Resister User
   public UserResponseDTO  registerUser(UserRequestDTO dto){
       if (userRepository.existsByEmail(dto.getEmail())) {
           throw new DuplicateResourceException(
                   "Email already registered: " + dto.getEmail()
           );
       }

       User user= UserMapper.toEntity(dto);
       user.setPassword(passwordEncoder.encode(dto.getPassword()));
        User savedUser=userRepository.save(user);
        return UserMapper.toResponseDTO(savedUser);
   }

    // find user by id
    public Optional<User> getUserById(Long id){
        return userRepository.findById(id);
    }

    // find all user
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    // find user by email
    public Optional<User> findByEmail(String email){
        return userRepository.findByEmail(email);
    }

    //update user
    public User updateUser(Long id,User updateUser){
        User existingUser = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + id));

        if (!existingUser.getEmail().equals(updateUser.getEmail())
                && userRepository.existsByEmail(updateUser.getEmail())) {

            throw new DuplicateResourceException(
                    "Email already registered: " + updateUser.getEmail()
            );
        }
        existingUser.setPhone(updateUser.getPhone());
        existingUser.setEmail(updateUser.getEmail());
        existingUser.setName(updateUser.getName());
        if (updateUser.getPassword() != null && !updateUser.getPassword().isBlank()) {
            existingUser.setPassword(passwordEncoder.encode(updateUser.getPassword()));
        }
        return userRepository.save(existingUser);
    }

    // delete user
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + id));

        userRepository.delete(user);
    }

    //check email exist
    public boolean isEmailExisted(String email){
        return userRepository.existsByEmail(email);
    }


}
