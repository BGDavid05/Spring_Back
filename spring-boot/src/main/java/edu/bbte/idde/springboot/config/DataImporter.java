package edu.bbte.idde.springboot.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.bbte.idde.springboot.model.Comment;
import edu.bbte.idde.springboot.model.User;
import edu.bbte.idde.springboot.repository.CommentRepository;
import edu.bbte.idde.springboot.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "server.import-test-data", havingValue = "true")
public class DataImporter {

    private static final Logger LOG = LoggerFactory.getLogger(DataImporter.class);

    private final ObjectMapper objectMapper;
    private final UserRepository userRepository;
    private final CommentRepository commentRepository;

    public DataImporter(ObjectMapper objectMapper, UserRepository userRepository, CommentRepository commentRepository) {
        this.objectMapper = objectMapper;
        this.userRepository = userRepository;
        this.commentRepository = commentRepository;
    }

    @PostConstruct
    public void importData() {
        User alice = userRepository.save(new User("Alice", "alice@example.com", 25));
        User bob = userRepository.save(new User("Bob", "bob@example.com", 30));
        User carol = userRepository.save(new User("Carol", "carol@example.com", 22));
        User dave = userRepository.save(new User("Dave", "dave@example.com", 35));

        commentRepository.save(new Comment("Great post!", alice));
        commentRepository.save(new Comment("Thanks for sharing", alice));
        commentRepository.save(new Comment("Interesting read", bob));
        commentRepository.save(new Comment("Well written", bob));
        commentRepository.save(new Comment("Love this!", carol));
        commentRepository.save(new Comment("Very helpful", carol));
        commentRepository.save(new Comment("Nice article", dave));
        commentRepository.save(new Comment("Keep it up", dave));

        LOG.info("Imported 4 users and 8 comments");
    }
}
