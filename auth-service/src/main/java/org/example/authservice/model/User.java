package org.example.authservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter
@Builder
@Table("users")
@NoArgsConstructor
@AllArgsConstructor
public class User {

  @Id
  private Long id;
  private String username;
  private String password;
  private String role;
}
