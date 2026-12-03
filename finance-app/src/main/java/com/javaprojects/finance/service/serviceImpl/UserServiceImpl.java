package com.javaprojects.finance.service.serviceImpl;

import com.javaprojects.finance.dto.UserRequestDto;
import com.javaprojects.finance.dto.UserResponseDto;
import com.javaprojects.finance.entity.User;
import com.javaprojects.finance.repository.UserRepository;
import com.javaprojects.finance.service.UserService;
import org.springframework.stereotype.Service;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponseDto createUser(UserRequestDto request) {

        User user = new User();

        // Copy request DTO data into entity
        user.setName(request.getName());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setCity(request.getCity());

        // Save entity into database
        User savedUser = userRepository.save(user);

        // Convert saved entity into response DTO
        UserResponseDto response = new UserResponseDto();

        response.setId(savedUser.getId());
        response.setName(savedUser.getName());
        response.setPhoneNumber(savedUser.getPhoneNumber());
        response.setCity(savedUser.getCity());

        // Return response
        return response;
    }

    @Override
    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "User not found with ID: " + id
                        )
                );

        UserResponseDto response = new UserResponseDto();

        response.setId(user.getId());
        response.setName(user.getName());
        response.setPhoneNumber(user.getPhoneNumber());
        response.setCity(user.getCity());


        return response;
    }
    @Override
    public List<UserResponseDto> getAllUsers(){
        List<User> users = userRepository.findAll();

        return users.stream()
                .map(user -> {
                    UserResponseDto response = new UserResponseDto();
                    response.setId(user.getId());
                    response.setName(user.getName());
                    response.setPhoneNumber(user.getPhoneNumber());
                    response.setCity(user.getCity());

                return response;
                }).toList();
    }

    @Override
    public void deleteUser(Long id) {

        User user = userRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("user not found" + id));

        userRepository.delete(user);

    }

    @Override
    public UserResponseDto updateUser(Long id, UserRequestDto request) {

        User user = userRepository.findById(id).orElseThrow(
                ()-> new EntityNotFoundException("user not found to update" + id));

        user.setName(request.getName());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setCity(request.getCity());

        User updatedUser = userRepository.save(user);

        UserResponseDto response = new UserResponseDto();

        response.setId(updatedUser.getId());
        response.setName(updatedUser.getName());
        response.setPhoneNumber(updatedUser.getPhoneNumber());
        response.setCity(updatedUser.getCity());

        return response;
    }

    @Override
    public UserResponseDto patchUser(Long id, UserRequestDto request) {

        User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User id not fount" + id));

        if(request.getName() != null){
            user.setName(request.getName());
        }
        if(request.getPhoneNumber() != null){
            user.setPhoneNumber(request.getPhoneNumber());
        }
        if(request.getCity() != null){
            user.setCity(request.getCity());
        }
        User updatedUser = userRepository.save(user);

        UserResponseDto response = new UserResponseDto();

        response.setId(updatedUser.getId());
        response.setName(updatedUser.getName());
        response.setPhoneNumber(updatedUser.getPhoneNumber());
        response.setCity(updatedUser.getCity());
        return response;
    }

}

