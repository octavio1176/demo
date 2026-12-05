package BancoMaster.Bank.controller;
import BancoMaster.Bank.dto.ForgotPassword.ForgotPasswordRequest;
import BancoMaster.Bank.dto.ForgotPassword.ResetPasswordRequest;
import BancoMaster.Bank.dto.UserDto.UserResponse;
import BancoMaster.Bank.dto.signIn.LoginRequest;
import BancoMaster.Bank.dto.signIn.LoginResponse;
import BancoMaster.Bank.dto.signup.ConfirmationRequest;
import BancoMaster.Bank.dto.signup.UserRequest;
import BancoMaster.Bank.dto.signup.signupResponse;
import BancoMaster.Bank.service.UserService.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("api")
@RestController
public class UserController {

    private final AuthService authService;
    private final PasswordResetService passwordResetService;
    private final UserRegistrationService userRegistrationService;
    private final LogoutService logoutService;
    private final UserService userService;

    public UserController(AuthService authService, PasswordResetService passwordResetService, UserRegistrationService userRegistrationService, LogoutService logoutService,  UserService userService) {
        this.authService = authService;
        this.passwordResetService = passwordResetService;
        this.userRegistrationService = userRegistrationService;
        this.logoutService = logoutService;
        this.userService = userService;

    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody @Valid UserRequest userRequest)  {
        userRegistrationService.register(userRequest);
        return ResponseEntity.ok("Confirmation Code has been sent");
    }

    @PostMapping("/confirmation")
    public ResponseEntity<signupResponse> confirmCode(
            @RequestBody ConfirmationRequest request) {

        signupResponse response =
                userRegistrationService.signUp(request.email(), request.code());

        return ResponseEntity.ok(response);
    }
    @GetMapping("findUsers")
    public List<UserResponse> listAll(){
        return userService.listAll();
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest loginRequestDTO) {
       LoginResponse response = authService.login(loginRequestDTO);
      return ResponseEntity.ok(response);
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestBody @Valid ForgotPasswordRequest request) {
        passwordResetService.forgotPassword(request);
        return ResponseEntity.ok("Recovery code has been sent ");
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestBody @Valid ResetPasswordRequest request) {
        passwordResetService.resetPassword(request);
        return ResponseEntity.ok("password updated");
    }

    @DeleteMapping("/logout")
    public ResponseEntity<Void> logout(Authentication authentication) {
        String email = authentication.getName();
        logoutService.logout(email);
        return ResponseEntity.ok().build();
    }


}
