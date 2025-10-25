package com.ppk.uts.dto;

import com.ppk.uts.entity.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class KemahasiswaanDto {

    @NotEmpty(message = "Nama Wajib Diisi")
    private String nama;

    @NotEmpty(message = "NIP Wajib Diisi")
    private String nip;

    private String email;

}
