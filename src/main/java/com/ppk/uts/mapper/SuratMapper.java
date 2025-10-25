package com.ppk.uts.mapper;

import com.ppk.uts.dto.SuratDto;
import com.ppk.uts.entity.Surat;

public class SuratMapper {

    public static SuratDto mapToSuratDto(Surat surat) {
        return SuratDto.builder()
                .id(surat.getId())
                .nomor_surat(surat.getNomor_surat())
                .tanggal_terbit(surat.getTanggal_terbit())
                .file(surat.getFile())
                .build();
    }

    public static Surat mapToSurat(SuratDto suratDto) {
        return Surat.builder()
                .id(suratDto.getId())
                .nomor_surat(suratDto.getNomor_surat())
                .tanggal_terbit(suratDto.getTanggal_terbit())
                .file(suratDto.getFile())
                .build();
    }
}