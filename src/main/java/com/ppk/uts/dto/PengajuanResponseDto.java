package com.ppk.uts.dto;

import com.ppk.uts.model.Status;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PengajuanResponseDto {

    private Long id;
    private String tujuanSurat;
    private String tanggalPengajuan;
    private String filePendukung;
    private Status status;

    // Info Mahasiswa yang mengajukan
    private String mahasiswaNama;
    private String mahasiswaNim;

    // Info Staf yang memproses (jika ada)
    private String kemahasiswaanNama;
    private String kemahasiswaanNip;

    // Info Surat (jika sudah jadi)
    private String nomorSurat;
    private String file;
}
