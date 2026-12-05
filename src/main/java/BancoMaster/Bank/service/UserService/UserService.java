package BancoMaster.Bank.service.UserService;
import BancoMaster.Bank.domain.repository.UserRepository;
import BancoMaster.Bank.dto.UserDto.UserResponse;
import org.springframework.stereotype.Service;
import java.time.temporal.ChronoUnit;
import java.util.List;


@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponse> listAll() {
        return userRepository.findAll().stream()
                .map(user -> new UserResponse(user.getFullName(), user.getUserStatus(), user.getCreatedAt().truncatedTo(ChronoUnit.SECONDS)))
                .toList();

    }
}
