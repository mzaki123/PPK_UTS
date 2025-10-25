package com.ppk.uts.controller;

import com.ppk.uts.dto.MahasiswaDto;
import com.ppk.uts.payload.ProfilMahasiswa;
import com.ppk.uts.repository.MahasiswaRepository;
import com.ppk.uts.repository.UserRepository;
import com.ppk.uts.service.MahasiswaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@Tag(name = "2. Mahasiswa", description = "API khusus untuk Mahasiswa mengelola profilnya")
@RestController
@RequestMapping("/mahasiswa")
@SecurityRequirement(name = "bearerAuth")
public class MahasiswaController {

    @Autowired
    public MahasiswaService mahasiswaService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MahasiswaRepository mahasiswaRepository;

    @Operation(summary = "Lihat Profil Saya (Mahasiswa)", description = "Mengambil detail profil Mahasiswa yang sedang login.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Profil ditemukan",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = MahasiswaDto.class))),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Token tidak valid", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Bukan role MAHASISWA", content = @Content),
            @ApiResponse(responseCode = "404", description = "Profil Mahasiswa tidak ditemukan untuk user ini", content = @Content)
    })

    @GetMapping
    @PreAuthorize("hasRole('MAHASISWA')")
    public ResponseEntity<MahasiswaDto> getProfilSaya(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        MahasiswaDto mahasiswa = mahasiswaService.getMahasiswaByEmail(email);
        return ResponseEntity.ok(mahasiswa);
    }

    @Operation(summary = "Update Profil Saya (Mahasiswa)", description = "Memperbarui detail profil Mahasiswa yang sedang login.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Profil berhasil diperbarui",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ProfilMahasiswa.class))), // Sesuai return type Anda
            @ApiResponse(responseCode = "400", description = "Data input tidak valid", content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Token tidak valid", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Bukan role MAHASISWA", content = @Content),
            @ApiResponse(responseCode = "404", description = "Profil Mahasiswa tidak ditemukan untuk user ini", content = @Content)
    })

    @PatchMapping
    @PreAuthorize("hasRole('MAHASISWA')")
    public ResponseEntity<ProfilMahasiswa> updateProfilSaya(@RequestBody MahasiswaDto updateRequest) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        mahasiswaService.updateMahasiswaByEmail(email, updateRequest);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ProfilMahasiswa("Profil Mahasiswa berhasil di edit", "200")); // Sesuai return Anda
    }
}

