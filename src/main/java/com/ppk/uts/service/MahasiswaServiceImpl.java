package com.ppk.uts.service;

import com.ppk.uts.dto.MahasiswaDto;
import com.ppk.uts.entity.Mahasiswa;
import com.ppk.uts.entity.User;
import com.ppk.uts.repository.MahasiswaRepository;
import com.ppk.uts.repository.UserRepository;
import com.ppk.uts.service.MahasiswaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MahasiswaServiceImpl implements MahasiswaService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MahasiswaRepository mahasiswaRepository;

    @Override
    public MahasiswaDto getMahasiswaByEmail(String email) {
        User user = userRepository.findByEmail(email);
        Mahasiswa mahasiswa = mahasiswaRepository.findByUser(user);

        return MahasiswaDto.builder()
                .email(user.getEmail())
                .nama(mahasiswa.getNama())
                .nim(mahasiswa.getNim())
                .kelas(mahasiswa.getKelas())
                .build();
    }

    @Override
    public MahasiswaDto updateMahasiswaByEmail(String email, MahasiswaDto dto) {
        User user = userRepository.findByEmail(email);
        Mahasiswa mahasiswa = mahasiswaRepository.findByUser(user);

        if (dto.getNama() != null) {
            if (dto.getNama().isBlank()) {
                throw new IllegalArgumentException("Nama tidak boleh hanya berisi spasi");
            }
            mahasiswa.setNama(dto.getNama());
        }

        if (dto.getNim() != null) mahasiswa.setNim(dto.getNim());
        if (dto.getKelas() != null) mahasiswa.setKelas(dto.getKelas());

        mahasiswaRepository.save(mahasiswa);

        return MahasiswaDto.builder()
                .nama(mahasiswa.getNama())
                .nim(mahasiswa.getNim())
                .kelas(mahasiswa.getKelas())
                .email(user.getEmail())
                .build();
    }
}
