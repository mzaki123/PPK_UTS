package com.ppk.uts.entity;

import com.ppk.uts.model.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Table(name = "pengajuan")
@Entity
public class Pengajuan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tujuan_surat;
    private String tanggal_pengajuan;
    private String file_pendukung;

    @Enumerated(EnumType.STRING)
    private Status status;

    @OneToOne(mappedBy = "pengajuan")
    private Surat surat;

    @ManyToOne
    @JoinColumn(name = "mahasiswa_id")
    private Mahasiswa mahasiswa;

    @ManyToOne
    @JoinColumn(name = "kemahasiswaan_id")
    private Kemahasiswaan kemahasiswaan;

}
