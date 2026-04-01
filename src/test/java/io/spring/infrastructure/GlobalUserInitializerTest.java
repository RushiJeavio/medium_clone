package io.spring.infrastructure;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.spring.core.user.User;
import io.spring.core.user.UserRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
public class GlobalUserInitializerTest {

  @Mock private UserRepository userRepository;
  @Mock private PasswordEncoder passwordEncoder;

  private GlobalUserInitializer initializer;

  @BeforeEach
  void setUp() {
    initializer = new GlobalUserInitializer(userRepository, passwordEncoder);
  }

  @Test
  void should_create_global_user_when_not_exists() throws Exception {
    when(userRepository.findByEmail("global@medium.com")).thenReturn(Optional.empty());
    when(passwordEncoder.encode("global123")).thenReturn("encoded-password");

    initializer.run(null);

    verify(userRepository).save(any(User.class));
  }

  @Test
  void should_skip_creation_when_global_user_already_exists() throws Exception {
    User existingUser = new User("global@medium.com", "globaluser", "encoded", "", null);
    when(userRepository.findByEmail("global@medium.com")).thenReturn(Optional.of(existingUser));

    initializer.run(null);

    verify(userRepository, never()).save(any(User.class));
  }
}
