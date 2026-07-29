package org.example.queraapplicationclone.services;


import org.example.queraapplicationclone.dtos.UserDTO;
import org.example.queraapplicationclone.models.User;
import org.example.queraapplicationclone.repositories.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }
    ResponseEntity<Optional<User>> getUserById(long id) {
        return ResponseEntity.status(HttpStatus.OK).body(userRepository.findById(id));
    }

    ResponseEntity<Optional<User>> createUser(UserDTO user) {
        User newUser =User
                .builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .build();
        userRepository.save(newUser);
        return ResponseEntity.status(HttpStatus.CREATED).body(Optional.of(newUser));
    }
    public ResponseEntity<String> deleteUserById(Long id) {

        if (!userRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User not found");
        }

        userRepository.deleteById(id);

        return ResponseEntity.ok("User deleted successfully");
    }


}
