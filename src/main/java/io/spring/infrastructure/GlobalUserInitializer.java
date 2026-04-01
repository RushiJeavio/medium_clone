package io.spring.infrastructure;

import io.spring.core.user.User;
import io.spring.core.user.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class GlobalUserInitializer implements ApplicationRunner {

  private static final String GLOBAL_EMAIL = "global@medium.com";
  private static final String GLOBAL_USERNAME = "globaluser";
  private static final String GLOBAL_PASSWORD = "global123";

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  @Override
  public void run(ApplicationArguments args) {
    if (userRepository.findByEmail(GLOBAL_EMAIL).isEmpty()) {
      User globalUser = new User(
          GLOBAL_EMAIL,
          GLOBAL_USERNAME,
          passwordEncoder.encode(GLOBAL_PASSWORD),
          "Global system user",
          null);
      userRepository.save(globalUser);
    }
  }
}
