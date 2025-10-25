package com.ppk.uts.service;

import com.ppk.uts.dto.KemahasiswaanDto;
import com.ppk.uts.dto.MahasiswaDto;

import java.util.List;

public interface KemahasiswaanService {
    KemahasiswaanDto getKemahasiswaanByEmail(String email);
    KemahasiswaanDto updateKemahasiswaanByEmail(String email, KemahasiswaanDto kemahasiswaanDto);

}