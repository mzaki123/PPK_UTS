package com.ppk.uts.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "surat")
@Entity
public class Surat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomor_surat;

    private Date tanggal_terbit;

    private String file;


    @OneToOne
    @JoinColumn(name = "pengajuan_id")
    private Pengajuan pengajuan;
}
