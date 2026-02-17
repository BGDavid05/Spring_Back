package edu.bbte.idde.springboot.controller;

import edu.bbte.idde.springboot.dto.CommentDTO;
import edu.bbte.idde.springboot.dto.CreateUserRequestDTO;
import edu.bbte.idde.springboot.dto.UserResponseDTO;
import edu.bbte.idde.springboot.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    private static final Logger LOG = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @GetMapping("/users")
    public List<UserResponseDTO> getAll() {
        LOG.info("GET /api/users");
        return userService.findAll();
    }

    @GetMapping("/users/{id}")
    public UserResponseDTO getById(@PathVariable Long id) {
        LOG.info("GET /api/users/{}", id);
        return userService.findById(id);
    }

    @GetMapping("/users/{userId}/comments")
    public List<CommentDTO> getCommentsByUserId(@PathVariable Long userId) {
        LOG.info("GET /api/users/{}/comments", userId);
        return userService.findCommentsByUserId(userId);
    }

    @PostMapping("/users")
    public ResponseEntity<UserResponseDTO> create(@Valid @RequestBody CreateUserRequestDTO dto) {
        LOG.info("POST /api/users");
        UserResponseDTO created = userService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/users/{id}/activate")
    public ResponseEntity<Void> activate(@PathVariable Long id) {
        LOG.info("PUT /api/users/{}/activate", id);
        userService.activate(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/users/{id}/deactivate")
    public ResponseEntity<Void> deactivate(@PathVariable Long id) {
        LOG.info("PUT /api/users/{}/deactivate", id);
        userService.deactivate(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/users/paged")
    public Page<UserResponseDTO> getPaged(Pageable pageable) {
        LOG.info("GET /api/users/paged");
        return userService.findAllPaged(pageable);
    }
}
