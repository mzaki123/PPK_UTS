package com.ppk.uts.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SuratDto {
    private Long id;

    private String nomor_surat;

    @NotEmpty(message = "Tanggal Wajib Diisi")
    private Date tanggal_terbit;

    @NotEmpty(message = "File Wajib Diisi")
    private String file;


}
