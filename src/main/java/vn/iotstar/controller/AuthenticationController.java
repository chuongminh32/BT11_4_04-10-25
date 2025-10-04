package vn.iotstar.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import vn.iotstar.entity.User;
import vn.iotstar.models.LoginResponse;
import vn.iotstar.models.LoginUserModel;
import vn.iotstar.models.RegisterUserModel;
import vn.iotstar.service.AuthenticationService;
import vn.iotstar.service.JwtService;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

  private final JwtService jwtService;
  private final AuthenticationService authenticationService;
  @Value("${jwt.expiration}")
  private long jwtExpiration; // 3600000 ms = 1h

  public AuthenticationController(JwtService jwtService, AuthenticationService authenticationService) {
    this.jwtService = jwtService;
    this.authenticationService = authenticationService;
  }

  @PostMapping("/signup")
  @Transactional
  public ResponseEntity<User> register(@Valid @RequestBody RegisterUserModel registerUser) {
    return ResponseEntity.ok(authenticationService.signup(registerUser));
  }

  @PostMapping("/login")
  @Transactional
  public ResponseEntity<LoginResponse> authenticate(@Valid @RequestBody LoginUserModel loginUser) {
      User authenticatedUser = authenticationService.authenticate(loginUser);

      // chỉ cần username
      String jwtToken = jwtService.generateToken(authenticatedUser.getUsername());

      return ResponseEntity.ok(new LoginResponse(jwtToken, jwtService.getExpirationTime()));
  }

}
