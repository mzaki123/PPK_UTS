package com.ppk.uts.service;

import com.ppk.uts.dto.PengajuanRequestDto;
import com.ppk.uts.dto.PengajuanResponseDto;
import com.ppk.uts.dto.PengajuanUpdateStatusDto;

import java.util.List;

public interface PengajuanService {

    PengajuanResponseDto createPengajuan(String emailMahasiswa, PengajuanRequestDto requestDto);

    List<PengajuanResponseDto> getMyPengajuan(String emailMahasiswa);

    List<PengajuanResponseDto> getAllPengajuan();

    PengajuanResponseDto updateStatusPengajuan(Long pengajuanId, String emailKemahasiswaan, PengajuanUpdateStatusDto updateDto);
}
