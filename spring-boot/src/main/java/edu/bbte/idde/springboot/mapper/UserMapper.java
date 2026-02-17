package edu.bbte.idde.springboot.mapper;

import edu.bbte.idde.springboot.dto.CreateUserRequestDTO;
import edu.bbte.idde.springboot.dto.UserResponseDTO;
import edu.bbte.idde.springboot.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponseDTO toDto(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getAge(),
                user.getCreatedAt()
        );
    }

    public User toEntity(CreateUserRequestDTO dto) {
        User user = new User(dto.getName(), dto.getEmail(), dto.getAge());
        user.setActive(true);
        return user;
    }
}
