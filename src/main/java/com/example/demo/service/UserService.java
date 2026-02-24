package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.entity.UserDTO;
import com.example.demo.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User save(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setActivated(true);
        return userRepository.save(user);
    }

    public boolean existsByLogin(String login){
        return userRepository.existsByLogin(login);
    }

    public List<UserDTO> findAllUsers() {
        return userRepository.findAll().stream().map(user -> {
            UserDTO dto = new UserDTO();
            dto.setId(user.getId());
            dto.setLogin(user.getLogin());
            dto.setFirstName(user.getFirstName());
            dto.setLastName(user.getLastName());
            dto.setActivated(user.getActivated());
            dto.setRoles(
                    user.getRoles().stream()
                            .map(role -> role.getName())
                            .collect(Collectors.toSet())
            );
            return dto;
        }).collect(Collectors.toList());
    }

    public User activateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "User not found with id: " + id
                ));

        user.setActivated(true);
        return userRepository.save(user);
    }
}
