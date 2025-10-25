package com.ppk.uts.repository;

import com.ppk.uts.entity.Kemahasiswaan;
import com.ppk.uts.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KemahasiswaanRepository extends JpaRepository<Kemahasiswaan, Long> {

    Kemahasiswaan findByUser(User user);
}
