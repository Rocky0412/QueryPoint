package org.example.queraapplicationclone.services;


import org.example.queraapplicationclone.dtos.UserDTO;
import org.example.queraapplicationclone.models.Tag;
import org.example.queraapplicationclone.models.User;
import org.example.queraapplicationclone.repositories.TagRepository;
import org.example.queraapplicationclone.repositories.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final TagRepository tagRepository;

    public UserService(UserRepository userRepository, TagRepository tagRepository) {
        this.userRepository = userRepository;
        this.tagRepository = tagRepository;
    }

    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }
    public ResponseEntity<Optional<User>> getUserById(long id) {
        return ResponseEntity.status(HttpStatus.OK).body(userRepository.findById(id));
    }


    public ResponseEntity<Optional<User>> createUser(UserDTO user) {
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

    public ResponseEntity<String> followTag(Long userId, Long tagId) {
        User followedUser = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Tag tag = tagRepository.findById(tagId).orElseThrow(() -> new RuntimeException("Tag not found"));

        followedUser.getFollowedTags().add(tag);
        userRepository.save(followedUser);
        return ResponseEntity.status(HttpStatus.CREATED).body("User followed successfully");
    }


}
