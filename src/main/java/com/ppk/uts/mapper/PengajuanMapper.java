package com.ppk.uts.mapper;

import com.ppk.uts.dto.PengajuanResponseDto;
import com.ppk.uts.entity.Pengajuan;

public class PengajuanMapper {

    public static PengajuanResponseDto mapToPengajuanResponseDto(Pengajuan pengajuan) {
        return PengajuanResponseDto.builder()
                .id(pengajuan.getId())
                .tujuanSurat(pengajuan.getTujuan_surat())
                .tanggalPengajuan(pengajuan.getTanggal_pengajuan())
                .filePendukung(pengajuan.getFile_pendukung())
                .status(pengajuan.getStatus())

                // Cek data mahasiswa (pemilik)
                .mahasiswaNama(pengajuan.getMahasiswa() != null ? pengajuan.getMahasiswa().getNama() : null)
                .mahasiswaNim(pengajuan.getMahasiswa() != null ? pengajuan.getMahasiswa().getNim() : null)

                // Cek data staf kemahasiswaan (pemroses)
                .kemahasiswaanNama(pengajuan.getKemahasiswaan() != null ? pengajuan.getKemahasiswaan().getNama() : null)
                .kemahasiswaanNip(pengajuan.getKemahasiswaan() != null ? pengajuan.getKemahasiswaan().getNip() : null)

                // Cek data surat (hasil)
                .nomorSurat(pengajuan.getSurat() != null ? pengajuan.getSurat().getNomor_surat() : null)
                .file(pengajuan.getSurat() != null ? pengajuan.getSurat().getFile() : null)

                .build();
    }
}
