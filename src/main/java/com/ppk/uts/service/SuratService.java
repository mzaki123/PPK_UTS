package com.ppk.uts.service;

import com.ppk.uts.dto.SuratDto;
import java.util.List;

public interface SuratService {
    SuratDto createSurat(SuratDto suratDto);
    SuratDto getSuratById(Long id);
    List<SuratDto> getAllSurat();
    SuratDto updateSurat(Long id, SuratDto suratDto);
    void deleteSurat(Long id);
}