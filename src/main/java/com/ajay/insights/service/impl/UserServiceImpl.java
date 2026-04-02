package com.ajay.insights.service.impl;

import com.ajay.insights.dto.UserDto;
import com.ajay.insights.entity.User;
import com.ajay.insights.exception.ResourceNotFoundException;
import com.ajay.insights.exception.UserAlreadyExistsException;
import com.ajay.insights.mapper.GenericMapper;
import com.ajay.insights.repo.UserRepo;
import com.ajay.insights.request.UserRegistrationRequest;
import com.ajay.insights.request.UserUpdateRequest;
import com.ajay.insights.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepo userRepo;
    private final GenericMapper mapper;

    public UserServiceImpl(UserRepo userRepo, GenericMapper mapper) {
        this.userRepo = userRepo;
        this.mapper = mapper;
    }

    @Override
    public UserDto registerUser(UserRegistrationRequest userDto) {

        String normalizedEmail=userDto.getEmail().trim().toLowerCase();
        if(this.userRepo.existsByEmail(normalizedEmail)){
            throw new UserAlreadyExistsException("User with email '" + normalizedEmail + "' already exists!");
        }
        User user=this.mapper.convertToEntity(userDto,User.class);
        user.setEmail(normalizedEmail);
        user.setPassword(userDto.getPassword());
        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        user.setAbout(userDto.getAbout());
        User userSave=this.userRepo.save(user);
        return this.mapper.convertToDto(userSave,UserDto.class);
    }

    @Override
    public UserDto getUserById(Long id) {
        return this.userRepo.findById(id)
                .map(user->this.mapper.convertToDto(user,UserDto.class))
                .orElseThrow(()-> new ResourceNotFoundException("User", "USER_ID",id));
    }

    @Override
    public UserDto getUserByEmail(String email) {
        User userFromDB=this.userRepo
                .findByEmail(email)
                .orElseThrow(()-> new UserAlreadyExistsException("User is already present with  EMAIL_ID :"+email));
        return this.mapper.convertToDto(userFromDB,UserDto.class);
    }

    @Override
    public UserDto updateUser(Long id, UserUpdateRequest request) {
        User userFromDB=this.userRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("User", "USER_ID",id));
        if (request.getFirstName() != null) userFromDB.setFirstName(request.getFirstName());
        if (request.getLastName() != null)  userFromDB.setLastName(request.getLastName());
        if (request.getAbout() != null)     userFromDB.setAbout(request.getAbout());

        User updated=this.userRepo.save(userFromDB);
        return this.mapper.convertToDto(updated,UserDto.class);
    }

    @Override
    public void deleteUser(Long id) {
        if(!userRepo.existsById(id)){
            throw new ResourceNotFoundException("User","USER_ID",id);
        }
        this.userRepo.deleteById(id);
    }

    @Override
    public Page<UserDto> getAllUsers(Pageable pageable) {
        return this.userRepo.findAll(pageable)
                .map(user-> this.mapper.convertToDto(user,UserDto.class));
    }
}
