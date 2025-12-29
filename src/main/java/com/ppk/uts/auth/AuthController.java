package com.ppk.uts.auth;

import com.ppk.uts.dto.UserDto;
import com.ppk.uts.payload.RegisterResponse;
import com.ppk.uts.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Tag(name = "1. Authentication", description = "API untuk Registrasi dan Login Pengguna")
@RestController
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final UserService userService;

    @Autowired
    public AuthController(AuthenticationManager authManager, JwtUtil jwtUtil, UserService userService) {
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
        this.userService = userService;
    }

    @Operation(summary = "Login Pengguna", description = "Autentikasi pengguna dengan email dan password, mengembalikan JWT jika berhasil.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Login Berhasil",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = AuthResponse.class))),
            @ApiResponse(responseCode = "400", description = "Email atau Password Salah",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            examples = @ExampleObject(value = "{\"status\": 400, \"message\": \"Email atau password salah!\"}")))
    })
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid AuthRequest request) {
        try {
            Authentication authentication = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );

            String accessToken = jwtUtil.generateAccessToken(authentication);

            AuthResponse response = new AuthResponse(request.getEmail(), accessToken);

            return ResponseEntity.ok().body(response);

        } catch (BadCredentialsException ex) {
            Map<String, Object> response = new HashMap<>();
            response.put("status", 400);
            response.put("message", "Email atau password salah!");
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(response);
        }
    }

    @Operation(summary = "Registrasi Pengguna Baru", description = "Mendaftarkan pengguna baru (Mahasiswa/Kemahasiswaan/Admin).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Registrasi Berhasil",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = RegisterResponse.class))),
            @ApiResponse(responseCode = "400", description = "Data Tidak Valid (misal: email kosong, password < 6)",
                    content = @Content),
            @ApiResponse(responseCode = "500", description = "Email Sudah Digunakan",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            examples = @ExampleObject(value = "{\"message\": \"Email sudah digunakan, silakan pakai email lain!\"}")))
    })
    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> registerUser(@Valid @RequestBody UserDto userDto){
        userService.createUser(userDto);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new RegisterResponse("Berhasil Mendaftar, SIlakan Login", "200"));
    }
}
