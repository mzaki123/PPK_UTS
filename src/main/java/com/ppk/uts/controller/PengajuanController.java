package com.ppk.uts.controller;

import com.ppk.uts.dto.PengajuanRequestDto;
import com.ppk.uts.dto.PengajuanResponseDto;
import com.ppk.uts.dto.PengajuanUpdateStatusDto;
import com.ppk.uts.payload.RequestPengajuan;
import com.ppk.uts.service.PengajuanService;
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
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "4. Pengajuan Surat", description = "API untuk mengelola alur pengajuan surat keterangan mahasiswa aktif")
@RestController
@AllArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class PengajuanController {

    private final PengajuanService pengajuanService;

    @Operation(summary = "Buat Pengajuan Baru (Mahasiswa)", description = "Mahasiswa membuat pengajuan surat keterangan aktif baru.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pengajuan berhasil dibuat", // Sesuai return Anda
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = RequestPengajuan.class))),
            @ApiResponse(responseCode = "400", description = "Data input tidak valid", content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Token tidak valid", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Bukan role MAHASISWA", content = @Content),
            @ApiResponse(responseCode = "404", description = "Profil Mahasiswa tidak ditemukan", content = @Content)
    })
    @PostMapping("/pengajuan")
    @PreAuthorize("hasRole('MAHASISWA')")
    public ResponseEntity<RequestPengajuan> createPengajuan(
            @Valid @RequestBody PengajuanRequestDto requestDto) {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        pengajuanService.createPengajuan(email, requestDto); // Memanggil service

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new RequestPengajuan("Surat Keterangan Mahasiswa Aktif Berhasil Di ajukan", "200")); // Sesuai return Anda
    }

    @Operation(summary = "Lihat Riwayat Pengajuan Saya (Mahasiswa)", description = "Mahasiswa melihat daftar semua pengajuan yang pernah dibuat.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Riwayat pengajuan ditemukan",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,

                            array = @ArraySchema(schema = @Schema(implementation = PengajuanResponseDto.class)))),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Token tidak valid", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Bukan role MAHASISWA", content = @Content),
            @ApiResponse(responseCode = "404", description = "User atau Profil Mahasiswa tidak ditemukan", content = @Content)
    })
    @GetMapping("/pengajuan")
    @PreAuthorize("hasRole('MAHASISWA')")
    public ResponseEntity<List<PengajuanResponseDto>> getMyPengajuan() {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        List<PengajuanResponseDto> myPengajuan = pengajuanService.getMyPengajuan(email);
        return ResponseEntity.ok(myPengajuan);
    }

    @Operation(summary = "Lihat Semua Pengajuan (Kemahasiswaan/Admin)", description = "Kemahasiswaan atau Admin melihat daftar semua pengajuan dari semua mahasiswa.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Daftar semua pengajuan ditemukan",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            array = @ArraySchema(schema = @Schema(implementation = PengajuanResponseDto.class)))),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Token tidak valid", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Bukan role KEMAHASISWAAN atau ADMIN", content = @Content)
    })
    @GetMapping("/pengajuan/all")
    @PreAuthorize("hasRole('KEMAHASISWAAN') or hasRole('ADMIN')")
    public ResponseEntity<List<PengajuanResponseDto>> getAllPengajuan() {

        List<PengajuanResponseDto> allPengajuan = pengajuanService.getAllPengajuan();
        return ResponseEntity.ok(allPengajuan);
    }

    @Operation(summary = "Update Status Pengajuan (Kemahasiswaan/Admin)", description = "Kemahasiswaan atau Admin mengubah status pengajuan (misal: DIAJUKAN -> SELESAI atau DITOLAK).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Status pengajuan berhasil diperbarui",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = PengajuanResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Data input tidak valid (misal: status tidak sesuai enum)", content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Token tidak valid", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Bukan role KEMAHASISWAAN atau ADMIN", content = @Content),
            @ApiResponse(responseCode = "404", description = "Pengajuan atau Profil Kemahasiswaan tidak ditemukan", content = @Content),
            @ApiResponse(responseCode = "500", description = "Gagal memperbarui (misal: pengajuan sudah final)", content = @Content) // Jika pakai RuntimeException
    })
    @PatchMapping("/pengajuan/{id}")
    @PreAuthorize("hasRole('KEMAHASISWAAN') or hasRole('ADMIN')")
    public ResponseEntity<PengajuanResponseDto> updateStatusPengajuan(
            @Parameter(description = "ID dari pengajuan yang akan diupdate statusnya", required = true) // Deskripsi path variable
            @PathVariable("id") Long pengajuanId,
            @Valid @RequestBody PengajuanUpdateStatusDto updateDto) {

        String emailStaf = SecurityContextHolder.getContext().getAuthentication().getName();

        PengajuanResponseDto updatedPengajuan = pengajuanService.updateStatusPengajuan(pengajuanId, emailStaf, updateDto);
        return ResponseEntity.ok(updatedPengajuan); // Sesuai return Anda
    }
}

