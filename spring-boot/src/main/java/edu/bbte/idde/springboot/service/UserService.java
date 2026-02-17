package edu.bbte.idde.springboot.service;

import edu.bbte.idde.springboot.dto.CommentDTO;
import edu.bbte.idde.springboot.dto.CreateUserRequestDTO;
import edu.bbte.idde.springboot.dto.UserResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserService {

    List<UserResponseDTO> findAll();

    UserResponseDTO findById(Long id);

    UserResponseDTO create(CreateUserRequestDTO dto);

    List<CommentDTO> findCommentsByUserId(Long userId);

    void activate(Long id);

    void deactivate(Long id);

    Page<UserResponseDTO> findAllPaged(Pageable pageable);
}
