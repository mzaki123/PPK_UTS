package com.ppk.uts.mapper;

import com.ppk.uts.entity.User;
import com.ppk.uts.dto.UserDto;
import com.ppk.uts.entity.Mahasiswa;
import com.ppk.uts.entity.Kemahasiswaan;
import com.ppk.uts.model.Role;

public class UserMapper{
    public static User mapToUser(UserDto userDto){
        return User.builder()
                .id(userDto.getId())
                .email(userDto.getEmail())
                .password(userDto.getPassword())
                .role(userDto.getRole())
                .build();

    }
    public static UserDto mapToUserDto(User user){
        String namaProfil = null;

        //Ambil nama berdasarkan role
        if (user.getRole() == Role.MAHASISWA) {
            Mahasiswa mhs = user.getMahasiswa();
            if (mhs != null) {
                namaProfil = mhs.getNama();
            }
        } else if (user.getRole() == Role.KEMAHASISWAAN) {
            Kemahasiswaan staf = user.getKemahasiswaan();
            if (staf != null) {
                namaProfil = staf.getNama();
            }
        } else if (user.getRole() == Role.ADMIN) {
            namaProfil = "Administrator";
        }

        return UserDto.builder()
                .id(user.getId())
                .email(user.getEmail())
                .role(user.getRole())
                .nama(namaProfil)
                .password(user.getPassword())
                .build();
    }
}
