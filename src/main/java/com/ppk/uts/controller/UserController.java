package com.ppk.uts.controller;

import com.ppk.uts.dto.ChangePasswordRequest;
import com.ppk.uts.dto.UserDto;
import com.ppk.uts.payload.RequestAcountDelete;
import com.ppk.uts.payload.RequestChangePassword;
import com.ppk.uts.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "5. User Management", description = "API untuk pengelolaan pengguna (ganti password, lihat semua, hapus)")
@RestController
@SecurityRequirement(name = "bearerAuth")
public class UserController {

    @Autowired
    private UserService userService;

    @Operation(summary = "Ganti Password Saya", description = "Pengguna yang sedang login mengganti passwordnya sendiri.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Password berhasil diubah",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = RequestChangePassword.class))), // Sesuai return Anda
            @ApiResponse(responseCode = "400", description = "Data input tidak valid (misal: password baru < 6) atau Password lama salah", content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Token tidak valid", content = @Content),
            @ApiResponse(responseCode = "404", description = "User tidak ditemukan", content = @Content), // Jika service throw exception
            @ApiResponse(responseCode = "500", description = "Password baru sama dengan password lama", content = @Content) // Jika service throw exception
    })

    @PostMapping("/changepassword")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<RequestChangePassword> changePassword(
            @Valid @RequestBody ChangePasswordRequest request) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        userService.changePassword(email, request);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new RequestChangePassword("Password anda berhasil dirubah", "200"));
    }

    @Operation(summary = "Lihat Semua User (Admin)", description = "Admin melihat daftar semua pengguna yang terdaftar.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Daftar pengguna ditemukan",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            array = @ArraySchema(schema = @Schema(implementation = UserDto.class)))),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Token tidak valid", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Bukan role ADMIN", content = @Content)
    })


    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<UserDto> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @Operation(summary = "Hapus User (Admin)", description = "Admin menghapus akun pengguna (selain akun ADMIN lain).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User berhasil dihapus",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = RequestAcountDelete.class))), // Sesuai return Anda
            @ApiResponse(responseCode = "401", description = "Unauthorized - Token tidak valid", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Bukan role ADMIN", content = @Content),
            @ApiResponse(responseCode = "404", description = "User dengan ID tersebut tidak ditemukan", content = @Content),
            @ApiResponse(responseCode = "500", description = "Tidak diizinkan menghapus akun ADMIN", content = @Content) // Jika service throw exception
    })

    @DeleteMapping("/users/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<RequestAcountDelete> deleteUser(
            @Parameter(description = "ID dari user yang akan dihapus", required = true)
            @PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new RequestAcountDelete("User : "+id+" berhasil dihapus", "200"));
    }
}
