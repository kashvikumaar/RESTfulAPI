package com.example.first.service.impl;

import com.example.first.dto.UserDTO;
import com.example.first.entity.UserEntity;
import com.example.first.repository.UserRepository;
import com.example.first.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository repo;

    public UserServiceImpl(UserRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDTO createUser(UserDTO dto) {
        String name = safeTrim(dto.getUserName());
        String mobile = safeTrim(dto.getUserMobileNumber());

        if (repo.existsByUserMobileNumber(mobile)) {
            throw new IllegalArgumentException("Mobile number already exists: " + mobile);
        }

        UserEntity entity = new UserEntity();
        entity.setUserName(name);
        entity.setUserMobileNumber(mobile);

        UserEntity saved = repo.save(entity);
        return toDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDTO getUserById(Long id) {
        UserEntity entity = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
        return toDTO(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> getAllUsers() {
        return repo.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    public UserDTO updateUser(Long id, UserDTO dto) {
        UserEntity existing = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + id));

        if (dto.getUserName() != null && !dto.getUserName().trim().isEmpty()) {
            existing.setUserName(dto.getUserName().trim());
        }

        if (dto.getUserMobileNumber() != null && !dto.getUserMobileNumber().trim().isEmpty()) {
            String newMobile = dto.getUserMobileNumber().trim();

            if (!newMobile.equals(existing.getUserMobileNumber()) && repo.existsByUserMobileNumber(newMobile)) {
                throw new IllegalArgumentException("Mobile number already exists: " + newMobile);
            }
            existing.setUserMobileNumber(newMobile);
        }

        UserEntity saved = repo.save(existing);
        return toDTO(saved);
    }

    @Override
    public void deleteUser(Long id) {
        if (!repo.existsById(id)) {
            throw new IllegalArgumentException("User not found: " + id);
        }
        repo.deleteById(id);
    }

    private UserDTO toDTO(UserEntity e) {
        return new UserDTO(e.getUserId(), e.getUserName(), e.getUserMobileNumber());
    }

    private String safeTrim(String s) {
        return (s == null) ? null : s.trim();
    }
}
