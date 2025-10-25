package com.ppk.uts.config;

import com.ppk.uts.entity.User;
import com.ppk.uts.model.Role;
import com.ppk.uts.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

//Berfungsi untuk membuat akun admin
@Component
public class AcountAdminInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        // Menentukan data admin
        String adminEmail = "admin@stis.ac.id";
        String adminPassword = "admin123";

        // Cek user dengan email ini sudah ada / belum
        if (userRepository.findByEmail(adminEmail) == null) {

            // jika belum ada
            User adminUser = User.builder()
                    .email(adminEmail)
                    .password(passwordEncoder.encode(adminPassword))
                    .role(Role.ADMIN)
                    .build();

            // Simpan admin baru ke database
            userRepository.save(adminUser);
        }
    }
}
