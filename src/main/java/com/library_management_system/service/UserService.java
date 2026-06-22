package com.library_management_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.library_management_system.entity.User;
import com.library_management_system.exception.UserNotFoundException;
import com.library_management_system.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User addUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
    	return userRepository.findById(id)
    	        .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }

    public User updateUser(Long id, User updatedUser) {

        User existingUser = userRepository.findById(id).orElse(null);

        if (existingUser == null) {
            return null;
        }

        existingUser.setName(updatedUser.getName());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setPhoneno(updatedUser.getPhoneno());
        existingUser.setActive(updatedUser.isActive());

        return userRepository.save(existingUser);
    }

    public UserRepository getUserRepository() {
		return userRepository;
	}

	public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}