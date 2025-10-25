package com.ppk.uts.service;

import com.ppk.uts.dto.KemahasiswaanDto;
import com.ppk.uts.entity.Kemahasiswaan;
import com.ppk.uts.entity.User;
import com.ppk.uts.repository.KemahasiswaanRepository;
import com.ppk.uts.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
@AllArgsConstructor
public class KemahasiswaanServiceImpl implements KemahasiswaanService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private final KemahasiswaanRepository kemahasiswaanRepository;

    @Override
    public KemahasiswaanDto getKemahasiswaanByEmail(String email) {
        User user = userRepository.findByEmail(email);
        Kemahasiswaan kemahasiswaan = kemahasiswaanRepository.findByUser(user);

        return KemahasiswaanDto.builder()
                .email(user.getEmail())
                .nama(kemahasiswaan.getNama())
                .nip(kemahasiswaan.getNip())
                .build();
    }

    @Override
    public KemahasiswaanDto updateKemahasiswaanByEmail(String email, KemahasiswaanDto dto) {
        User user = userRepository.findByEmail(email);
        Kemahasiswaan kemahasiswaan = kemahasiswaanRepository.findByUser(user);

        if (dto.getNama() != null) {
            if (dto.getNama().isBlank()) {
                throw new IllegalArgumentException("Nama tidak boleh hanya berisi spasi");
            }
            kemahasiswaan.setNama(dto.getNama());
        }

        if (dto.getNip() != null) kemahasiswaan.setNip(dto.getNip());

        kemahasiswaanRepository.save(kemahasiswaan);

        return KemahasiswaanDto.builder()
                .nama(kemahasiswaan.getNama())
                .nip(kemahasiswaan.getNip())
                .email(user.getEmail())
                .build();
    }
    
}