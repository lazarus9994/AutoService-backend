package bg.autoservice.config;

import bg.autoservice.model.UserAccount;
import bg.autoservice.repository.UserAccountRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
class InitialUserConfig {

    @Bean
    ApplicationRunner createInitialUser(
            UserAccountRepository users,
            PasswordEncoder passwordEncoder,
            @Value("${autoservice.auth.initial-username}") String username,
            @Value("${autoservice.auth.initial-password}") String password,
            @Value("${autoservice.auth.initial-full-name}") String fullName) {

        return args -> {
            if (!password.isBlank() && !users.existsByUsername(username)) {
                users.save(new UserAccount(username, passwordEncoder.encode(password), fullName));
            }
        };
    }
}

