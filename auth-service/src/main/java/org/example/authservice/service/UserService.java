package org.example.authservice.service;

import lombok.RequiredArgsConstructor;
import org.example.authservice.dto.RegisterRequest;
import org.example.authservice.model.User;
import org.example.authservice.model.exception.ServiceException;
import org.example.authservice.repository.IUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserService {

  private final IUserRepository repository;
  private final PasswordEncoder encoder;

  private static final String USER_ALREADY_EXISTS = "User already exists";

  public Mono<Object> register(RegisterRequest request) {
    return repository.findByUsername(request.username())
            .flatMap(existing ->
                    Mono.error(new ServiceException(USER_ALREADY_EXISTS, 400)))
            .switchIfEmpty(
                    repository.save(
                            new User(null, request.username(), encoder.encode(request.password()), request.role())
                    ));
  }
}
