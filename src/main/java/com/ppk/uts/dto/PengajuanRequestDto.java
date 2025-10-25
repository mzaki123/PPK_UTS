package com.ppk.uts.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PengajuanRequestDto {

    @NotBlank(message = "Tujuan surat wajib diisi")
    private String tujuanSurat;

    private String filePendukung;
}
