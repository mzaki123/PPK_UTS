package com.ppk.uts.mapper;

import com.ppk.uts.dto.MahasiswaDto;
import com.ppk.uts.entity.Mahasiswa;

public class MahasiswaMapper {

    public static MahasiswaDto mapToMahasiswaDto(Mahasiswa mahasiswa) {
        return MahasiswaDto.builder()
                .nama(mahasiswa.getNama())
                .kelas(mahasiswa.getKelas())
                .nim(mahasiswa.getNim())
                .build();
    }

    public static Mahasiswa mapToMahasiswa(MahasiswaDto mahasiswaDto) {
        return Mahasiswa.builder()
                .nama(mahasiswaDto.getNama())
                .kelas(mahasiswaDto.getKelas())
                .nim(mahasiswaDto.getNim())
                .build();
    }
}