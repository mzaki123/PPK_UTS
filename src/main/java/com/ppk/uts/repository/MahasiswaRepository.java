package com.ppk.uts.repository;

import com.ppk.uts.entity.Mahasiswa;
import com.ppk.uts.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

public interface MahasiswaRepository extends JpaRepository<Mahasiswa, Long> {
    public Mahasiswa findByUser(User user);
}
