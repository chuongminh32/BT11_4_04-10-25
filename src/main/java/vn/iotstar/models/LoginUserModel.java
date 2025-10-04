package vn.iotstar.models;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor @NoArgsConstructor @Data
public class LoginUserModel {
  @Email @NotBlank
  private String email;
  @NotBlank
  private String password;
}
