package com.ppk.uts.mapper;

import com.ppk.uts.dto.KemahasiswaanDto;
import com.ppk.uts.entity.Kemahasiswaan;
import lombok.Builder;

public class KemahasiswaanMapper {

    public static Kemahasiswaan mapToKemahasiswaan(KemahasiswaanDto kemahasiswaanDto) {
        return Kemahasiswaan.builder()
                .nama(kemahasiswaanDto.getNama())
                .nip(kemahasiswaanDto.getNip())
                .build();
    }

    public static KemahasiswaanDto mapToKemahasiswaanDto(Kemahasiswaan kemahasiswaan) {
        return KemahasiswaanDto.builder()
                .nama(kemahasiswaan.getNama())
                .nip(kemahasiswaan.getNip())
                .build();
    }
}