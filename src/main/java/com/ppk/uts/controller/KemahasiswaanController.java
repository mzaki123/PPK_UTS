package com.ppk.uts.controller;

import com.ppk.uts.dto.KemahasiswaanDto;
import com.ppk.uts.payload.ProfilKemahasiswaan;
import com.ppk.uts.repository.KemahasiswaanRepository;
import com.ppk.uts.repository.UserRepository;
import com.ppk.uts.service.KemahasiswaanService;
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
import org.springframework.security.access.prepost.PreAuthorize; // Asumsi endpoint ini butuh role Kemahasiswaan
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@Tag(name = "3. Kemahasiswaan", description = "API khusus untuk Staf Kemahasiswaan mengelola profilnya")
@RestController
@RequestMapping("/kemahasiswaan")
@SecurityRequirement(name = "bearerAuth")
public class KemahasiswaanController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private KemahasiswaanRepository repository;

    @Autowired
    private KemahasiswaanService kemahasiswaanService;

    @Operation(summary = "Lihat Profil Saya (Kemahasiswaan)", description = "Mengambil detail profil Staf Kemahasiswaan yang sedang login.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Profil ditemukan",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = KemahasiswaanDto.class))),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Token tidak valid", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Bukan role KEMAHASISWAAN", content = @Content),
            @ApiResponse(responseCode = "404", description = "Profil Kemahasiswaan tidak ditemukan untuk user ini", content = @Content)
    })

    @GetMapping
    @PreAuthorize("hasRole('KEMAHASISWAAN')")
    public ResponseEntity<KemahasiswaanDto> getProfilSaya(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        KemahasiswaanDto kemahasiswaanDto = kemahasiswaanService.getKemahasiswaanByEmail(email);
        return ResponseEntity.ok(kemahasiswaanDto);
    }

    @Operation(summary = "Update Profil Saya (Kemahasiswaan)", description = "Memperbarui detail profil Staf Kemahasiswaan yang sedang login.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Profil berhasil diperbarui",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ProfilKemahasiswaan.class))),
            @ApiResponse(responseCode = "400", description = "Data input tidak valid", content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Token tidak valid", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Bukan role KEMAHASISWAAN", content = @Content),
            @ApiResponse(responseCode = "404", description = "Profil Kemahasiswaan tidak ditemukan untuk user ini", content = @Content)
    })

    @PatchMapping
    @PreAuthorize("hasRole('KEMAHASISWAAN')")
    public ResponseEntity<ProfilKemahasiswaan> updateProfilSaya(@RequestBody KemahasiswaanDto updateRequest){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        KemahasiswaanDto updated = kemahasiswaanService.updateKemahasiswaanByEmail(email, updateRequest);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ProfilKemahasiswaan("Profil Kemahasiswaan berhasil di edit", "200"));
    }
}
