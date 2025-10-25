package com.ppk.uts.service;

import com.ppk.uts.dto.PengajuanRequestDto;
import com.ppk.uts.dto.PengajuanResponseDto;
import com.ppk.uts.dto.PengajuanUpdateStatusDto;
import com.ppk.uts.entity.*;
import com.ppk.uts.mapper.PengajuanMapper;
import com.ppk.uts.model.Status;
import com.ppk.uts.repository.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class PengajuanServiceImpl implements PengajuanService {

    private final PengajuanRepository pengajuanRepository;
    private final UserRepository userRepository;
    private final MahasiswaRepository mahasiswaRepository;
    private final KemahasiswaanRepository kemahasiswaanRepository;
    private final SuratRepository suratRepository;

    @Override
    public PengajuanResponseDto createPengajuan(String emailMahasiswa, PengajuanRequestDto requestDto) {

        User user = userRepository.findByEmail(emailMahasiswa);
        if (user == null) {
            throw new RuntimeException("User tidak ditemukan");
        }

        // profil Mahasiswa yang terkait dengan User tsb
        Mahasiswa mahasiswa = mahasiswaRepository.findByUser(user);
        if (mahasiswa == null) {
            throw new RuntimeException("Profil Mahasiswa tidak ditemukan untuk user ini.");
        }

        // Buat entity Pengajuan baru
        Pengajuan pengajuan = Pengajuan.builder()
                .tujuan_surat(requestDto.getTujuanSurat())
                .file_pendukung(requestDto.getFilePendukung())
                .tanggal_pengajuan(LocalDate.now().toString()) // <-- Set tanggal otomatis
                .status(Status.DIAJUKAN) // Set status otomatis
                .mahasiswa(mahasiswa) // Tautkan ke Mahasiswa
                .kemahasiswaan(null) //Staf belum proses, jadi null
                .surat(null) //Surat belum dibuat, jadi null
                .build();

        // Simpan ke database
        Pengajuan savedPengajuan = pengajuanRepository.save(pengajuan);

        // Kembalikan dalam bentuk DTO
        return PengajuanMapper.mapToPengajuanResponseDto(savedPengajuan);
    }

    @Override
    public List<PengajuanResponseDto> getMyPengajuan(String emailMahasiswa) {

        User user = userRepository.findByEmail(emailMahasiswa);
        if (user == null) {
            throw new RuntimeException("User tidak ditemukan");
        }

        Mahasiswa mahasiswa = mahasiswaRepository.findByUser(user);
        if (mahasiswa == null) {
            throw new RuntimeException("Profil Mahasiswa tidak ditemukan.");
        }

        List<Pengajuan> daftarPengajuan = pengajuanRepository.findByMahasiswa(mahasiswa);

        return daftarPengajuan.stream()
                .map(PengajuanMapper::mapToPengajuanResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<PengajuanResponseDto> getAllPengajuan() {
        List<Pengajuan> semuaPengajuan = pengajuanRepository.findAll();

        return semuaPengajuan.stream()
                .map(PengajuanMapper::mapToPengajuanResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public PengajuanResponseDto updateStatusPengajuan(Long pengajuanId, String emailKemahasiswaan, PengajuanUpdateStatusDto updateDto) {

        // Cari Staf (Kemahasiswaan) yang sedang login
        User userStaf = userRepository.findByEmail(emailKemahasiswaan);
        if (userStaf == null) {
            throw new RuntimeException("User Kemahasiswaan tidak ditemukan");
        }

        // Cari profil Kemahasiswaan
        Kemahasiswaan staf = kemahasiswaanRepository.findByUser(userStaf); // (Asumsi method ini ada)
        if (staf == null) {
            throw new RuntimeException("Profil Kemahasiswaan tidak ditemukan.");
        }

        Pengajuan pengajuan = pengajuanRepository.findById(pengajuanId)
                .orElseThrow(() -> new RuntimeException("Pengajuan dengan ID " + pengajuanId + " tidak ditemukan"));

        if (pengajuan.getStatus() == Status.DITERIMA || pengajuan.getStatus() == Status.DITOLAK) {
            throw new RuntimeException("Pengajuan ini sudah final (Selesai/Ditolak) dan tidak bisa diubah lagi.");
        }

        //Update status dan tautkan staf yang memproses
        Status newStatus = updateDto.getStatus();
        pengajuan.setStatus(updateDto.getStatus());
        pengajuan.setKemahasiswaan(staf); //Mencatat siapa yg proses

        if (newStatus == Status.DITERIMA) {
                String generatedFileName = generateNamaFileSurat(pengajuan);

                Surat surat = Surat.builder()
                        .nomor_surat(generateNomorSurat(pengajuan))
                        .tanggal_terbit(new Date())
                        .file(generatedFileName) //
                        .pengajuan(pengajuan)
                        .build();
                Surat savedSurat = suratRepository.save(surat);
                pengajuan.setSurat(savedSurat);
        }

        Pengajuan updatedPengajuan = pengajuanRepository.save(pengajuan);

        return PengajuanMapper.mapToPengajuanResponseDto(updatedPengajuan);
    }

    // membuat nomor surat
    private String generateNomorSurat(Pengajuan pengajuan) {
        // Format: [ID Pengajuan]/SKMA/[Bulan Romawi]/[Tahun]
        LocalDate today = LocalDate.now();
        String monthRoman = getRomanMonth(today.getMonthValue());
        String year = String.valueOf(today.getYear());

        // (ID Pengajuan = 1, Bulan = 10, Tahun = 2025)
        return String.format("%03d/SKMA/%s/%s", pengajuan.getId(), monthRoman, year);
    }

    private String getRomanMonth(int month) {
        // Konversi bulan angka ke Romawi (sederhana)
        String[] romanMonths = {"I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X", "XI", "XII"};
        if (month >= 1 && month <= 12) {
            return romanMonths[month - 1];
        }
        return "??"; // Jika bulan tidak valid
    }

    // untuk membuat nama file otomatis
    private String generateNamaFileSurat(Pengajuan pengajuan) {
        String namaMahasiswa = pengajuan.getMahasiswa().getNama();

        // Ganti spasi jadi underscore, ubah ke uppercase
        String namaClean = namaMahasiswa.toUpperCase().replaceAll("\\s+", "_");

        // Tambahkan ID pengajuan biar unik jika ada nama sama
        return String.format("SKM_%s_%d.pdf", namaClean, pengajuan.getId());
    }
}
