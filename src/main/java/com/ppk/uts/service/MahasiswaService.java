package com.ppk.uts.service;

import com.ppk.uts.dto.MahasiswaDto;

public interface MahasiswaService {
    MahasiswaDto getMahasiswaByEmail(String email);
    MahasiswaDto updateMahasiswaByEmail(String email, MahasiswaDto mahasiswaDto);
}
