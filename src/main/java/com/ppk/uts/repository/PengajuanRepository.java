package com.ppk.uts.repository;

import com.ppk.uts.entity.Mahasiswa;
import com.ppk.uts.entity.Pengajuan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PengajuanRepository extends JpaRepository<Pengajuan, Long> {
    List<Pengajuan> findByMahasiswa(Mahasiswa mahasiswa);
}
