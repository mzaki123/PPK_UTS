package com.ppk.uts.dto;

import com.ppk.uts.model.Status; // Pastikan import enum Status benar
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PengajuanUpdateStatusDto {

    @NotNull(message = "Status baru wajib diisi")
    private Status status;
}
