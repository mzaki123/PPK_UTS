package com.ppk.uts.service;

import com.ppk.uts.dto.ChangePasswordRequest;
import com.ppk.uts.dto.UserDto;
import com.ppk.uts.entity.Kemahasiswaan;
import com.ppk.uts.entity.Mahasiswa;
import com.ppk.uts.entity.User;
import com.ppk.uts.mapper.UserMapper;
import com.ppk.uts.model.Role;
import com.ppk.uts.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDto createUser(UserDto userDto) {
        // Encode password dulu
        userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));

        if (userDto.getRole() == null) {
            userDto.setRole(Role.MAHASISWA);
        }

        // Mapping DTO ke entity User
        User user = UserMapper.mapToUser(userDto);

        // cek apakah email sudah digunakan
        if (userRepository.findByEmail(userDto.getEmail()) != null) {
            throw new RuntimeException("Email sudah digunakan, silakan pakai email lain!");
        }


        // Jika role = MAHASISWA dan belum punya objek mahasiswa, buat otomatis
        if (user.getRole() == Role.MAHASISWA && user.getMahasiswa() == null) {
            Mahasiswa mhs = new Mahasiswa();
            mhs.setNama(userDto.getNama());
            mhs.setUser(user);
            user.setMahasiswa(mhs);
        }

        // Jika kemahasiswaan, cek apakah objeknya ada
        if (user.getRole() == Role.KEMAHASISWAAN) {
            if (user.getKemahasiswaan() == null) {
                Kemahasiswaan kemahasiswaan = new Kemahasiswaan();
                kemahasiswaan.setNama(userDto.getNama());
                kemahasiswaan.setUser(user);
                user.setKemahasiswaan(kemahasiswaan);
            } else {
                user.getKemahasiswaan().setUser(user);
            }
        }

        User savedUser = userRepository.save(user);
        return UserMapper.mapToUserDto(savedUser);
    }


    @Override
    public UserDto getUserByEmail(String email){
        User user=userRepository.findByEmail(email);
        return UserMapper.mapToUserDto(user);
    }

    @Override
    public void changePassword(String email, ChangePasswordRequest request) {

        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new RuntimeException("User tidak ditemukan. Tidak bisa ganti password.");
        }

        // Cek apakah password lama yang dimasukkan sudah benar
        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            throw new RuntimeException("Password lama Anda salah!");
        }

        // (Opsional) Cek apakah password baru sama dengan password lama
        if (passwordEncoder.matches(request.getNewPassword(), user.getPassword())) {
            throw new RuntimeException("Password baru tidak boleh sama dengan password lama!");
        }

        // Enkripsi dan simpan password baru
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<User> users = userRepository.findAll();

        return users.stream()
                .map(UserMapper::mapToUserDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteUser(Long id) {
        // Cari user
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User dengan ID " + id + " tidak ditemukan!"));

        // Akun admin tidak bisa dihapus
        if (user.getRole() == Role.ADMIN) {
            throw new RuntimeException("Tidak diizinkan menghapus akun ADMIN!");
        }

        userRepository.delete(user);
    }

}
