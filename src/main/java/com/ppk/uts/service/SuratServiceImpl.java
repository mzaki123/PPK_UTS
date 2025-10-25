package com.ppk.uts.service;

import com.ppk.uts.dto.SuratDto;
import com.ppk.uts.entity.Pengajuan;
import com.ppk.uts.entity.Surat;
import com.ppk.uts.mapper.SuratMapper;
import com.ppk.uts.repository.PengajuanRepository;
import com.ppk.uts.repository.SuratRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class SuratServiceImpl implements SuratService {

    private final SuratRepository suratRepository;
    private final PengajuanRepository pengajuanRepository;

    @Override
    public SuratDto createSurat(SuratDto suratDto) {
        Pengajuan pengajuan = pengajuanRepository.findById(suratDto.getId())
                .orElseThrow(() -> new RuntimeException("Pengajuan not found with id: " + suratDto.getId()));

        Surat surat = SuratMapper.mapToSurat(suratDto);
        surat.setPengajuan(pengajuan);

        Surat savedSurat = suratRepository.save(surat);
        return SuratMapper.mapToSuratDto(savedSurat);
    }

    @Override
    public SuratDto getSuratById(Long id) {
        Surat surat = suratRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Surat not found with id: " + id));
        return SuratMapper.mapToSuratDto(surat);
    }

    @Override
    public List<SuratDto> getAllSurat() {
        return suratRepository.findAll().stream()
                .map(SuratMapper::mapToSuratDto)
                .collect(Collectors.toList());
    }

    @Override
    public SuratDto updateSurat(Long id, SuratDto suratDto) {
        Surat existing = suratRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Surat not found with id: " + id));

        existing.setNomor_surat(suratDto.getNomor_surat());
        existing.setTanggal_terbit(suratDto.getTanggal_terbit());
        existing.setFile(suratDto.getFile());

        if (suratDto.getId() != null) {
            Pengajuan pengajuan = pengajuanRepository.findById(suratDto.getId())
                    .orElseThrow(() -> new RuntimeException("Pengajuan not found with id: " + suratDto.getId()));
            existing.setPengajuan(pengajuan);
        }

        Surat updated = suratRepository.save(existing);
        return SuratMapper.mapToSuratDto(updated);
    }

    @Override
    public void deleteSurat(Long id) {
        if (!suratRepository.existsById(id)) {
            throw new RuntimeException("Surat not found with id: " + id);
        }
        suratRepository.deleteById(id);
    }
}