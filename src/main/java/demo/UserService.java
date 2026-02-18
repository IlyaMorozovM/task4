package demo;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User save(User user) { return repo.save(user); }
    public Optional<User> findById(Long id) { return repo.findById(id); }
    public void delete(Long id) { repo.deleteById(id); }
    public List<User> findAll(Pageable pageable) { return repo.findAll(pageable).getContent(); }
}
