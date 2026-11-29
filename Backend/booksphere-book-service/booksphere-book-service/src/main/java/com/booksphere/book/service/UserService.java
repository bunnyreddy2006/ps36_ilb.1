package com.booksphere.book.service;

import com.booksphere.book.entity.User;
import com.booksphere.book.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Read all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Read user by ID
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    // Read user by username
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    // Create a new user
    public User createUser(User user) {
        user.setId(null);
        if (user.getMembershipDate() == null || user.getMembershipDate().isBlank()) {
            user.setMembershipDate(LocalDate.now().toString());
        }
        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("USER");
        }
        if (user.getStatus() == null || user.getStatus().isBlank()) {
            user.setStatus("ACTIVE");
        }
        if (user.getUsername() == null || user.getUsername().isBlank()) {
            user.setUsername(user.getEmail() != null ? user.getEmail().split("@")[0] : "user_" + System.currentTimeMillis());
        }
        return userRepository.save(user);
    }

    // Update existing user
    public User updateUser(Long id, User userDetails) {
        User existingUser = userRepository.findById(id).orElse(null);
        if (existingUser == null) {
            userDetails.setId(id);
            return userRepository.save(userDetails);
        }

        if (userDetails.getName() != null && !userDetails.getName().isBlank()) {
            existingUser.setName(userDetails.getName());
        }
        if (userDetails.getEmail() != null && !userDetails.getEmail().isBlank()) {
            existingUser.setEmail(userDetails.getEmail());
        }
        if (userDetails.getUsername() != null && !userDetails.getUsername().isBlank()) {
            existingUser.setUsername(userDetails.getUsername());
        }
        if (userDetails.getRole() != null && !userDetails.getRole().isBlank()) {
            existingUser.setRole(userDetails.getRole());
        }
        if (userDetails.getStatus() != null && !userDetails.getStatus().isBlank()) {
            existingUser.setStatus(userDetails.getStatus());
        }
        existingUser.setActiveBorrows(userDetails.getActiveBorrows());
        existingUser.setTotalFines(userDetails.getTotalFines());

        return userRepository.save(existingUser);
    }

    // Delete user by ID
    public void deleteUser(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
        }
    }
}

