package edu.bbte.idde.springboot.service;

import edu.bbte.idde.springboot.dto.CommentDTO;
import edu.bbte.idde.springboot.dto.CreateUserRequestDTO;
import edu.bbte.idde.springboot.dto.UserResponseDTO;
import edu.bbte.idde.springboot.exception.UserNotFoundException;
import edu.bbte.idde.springboot.mapper.UserMapper;
import edu.bbte.idde.springboot.model.User;
import edu.bbte.idde.springboot.repository.CommentRepository;
import edu.bbte.idde.springboot.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger LOG = LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserRepository userRepository;
    private final CommentRepository commentRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, CommentRepository commentRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.commentRepository = commentRepository;
        this.userMapper = userMapper;
    }

    @Override
    public List<UserResponseDTO> findAll() {
        LOG.info("Finding all users");
        return userRepository.findAll().stream()
                .map(userMapper::toDto)
                .toList();
    }

    @Override
    public UserResponseDTO findById(Long id) {
        LOG.info("Finding user by ID: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        return userMapper.toDto(user);
    }

    @Override
    public UserResponseDTO create(CreateUserRequestDTO dto) {
        LOG.info("Creating user: {}", dto.getName());
        User user = userMapper.toEntity(dto);
        User saved = userRepository.save(user);
        return userMapper.toDto(saved);
    }

    @Override
    public List<CommentDTO> findCommentsByUserId(Long userId) {
        LOG.info("Finding comments for user ID: {}", userId);
        userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        return commentRepository.findByUserId(userId).stream()
                .map(c -> new CommentDTO(c.getId(), c.getText(), c.getCreatedAt()))
                .toList();
    }

    @Override
    public void activate(Long id) {
        LOG.info("Activating user ID: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        user.setActive(true);
        userRepository.save(user);
    }

    @Override
    public void deactivate(Long id) {
        LOG.info("Deactivating user ID: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        user.setActive(false);
        userRepository.save(user);
    }

    @Override
    public Page<UserResponseDTO> findAllPaged(Pageable pageable) {
        LOG.info("Finding all users paged");
        return userRepository.findAll(pageable)
                .map(userMapper::toDto);
    }
}
