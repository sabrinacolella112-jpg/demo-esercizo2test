package com.example.demo_esercizo2test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserEntity save(UserEntity user) {
        return userRepository.save(user);
    }

    public List<UserEntity> findAll() {
        return userRepository.findAll();
    }

    public UserEntity findById(Long id) {
        if (!userRepository.existsById(id)) return null;
        return userRepository.findById(id).get();
    }

    public UserEntity update(Long id, UserEntity updated) {
        if (!userRepository.existsById(id)) return null;
        UserEntity existing = userRepository.findById(id).get();
        existing.setName(updated.getName());
        existing.setSurname(updated.getSurname());
        existing.setEmail(updated.getEmail());
        return userRepository.save(existing);
    }

    public boolean delete(Long id) {
        if (!userRepository.existsById(id)) return false;
        userRepository.deleteById(id);
        return true;
    }
}