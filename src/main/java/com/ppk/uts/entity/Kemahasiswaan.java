package com.ppk.uts.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.Set;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "kemahasiswaan")
@Entity
public class Kemahasiswaan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nama;
    private String nip;

    @OneToOne
    @JoinColumn(name = "user_id")  // FK ke tabel user
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    @OneToMany(mappedBy = "kemahasiswaan")
    private Set<Pengajuan> pengajuan;
}
