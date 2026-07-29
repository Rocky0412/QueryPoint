package org.example.queraapplicationclone.controllers;

import org.example.queraapplicationclone.dtos.UserDTO;
import org.example.queraapplicationclone.models.Question;
import org.example.queraapplicationclone.models.User;
import org.example.queraapplicationclone.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/user")
public class UserController {

    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<User>> getUser() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<User>> getUser(@PathVariable long id) {
        return userService.getUserById(id);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable long id) {
        userService.deleteUserById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/create")
    public ResponseEntity<Optional<User>> createUser(@RequestBody UserDTO user) {
        return userService.createUser(user);
    }
    @PostMapping("/{userId}/followed/{tagId}")
    public ResponseEntity<String> followUser(@PathVariable long userId, @PathVariable long tagId) {

        return userService.followTag(userId, tagId);
    }

    @GetMapping("/{userId}/feed")
    public ResponseEntity<List<Question>> getQuestions(@PathVariable Long userId,
                                                       @RequestParam(defaultValue = "0") int page,
                                                       @RequestParam(defaultValue = "10") int size
                                                       ){

        return userService.getUserFeed(userId, page, size);
    }

}
