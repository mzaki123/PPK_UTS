package com.ppk.uts.repository;

import com.ppk.uts.entity.Surat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;


public interface SuratRepository extends JpaRepository<Surat, Long> {
}
