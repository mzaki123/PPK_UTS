package com.ppk.uts.dto;

import com.ppk.uts.entity.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // kumpulan dari panggilan lombok ( setter , getter )
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class MahasiswaDto {

    @NotEmpty(message = "Nama Wajib Diisi")
    private String nama;

    @NotEmpty(message = "Kelas Wajib Diisi")
    private String kelas;

    @NotEmpty(message = "nim Wajib Diisi")
    private String nim;

    private String email;



}
