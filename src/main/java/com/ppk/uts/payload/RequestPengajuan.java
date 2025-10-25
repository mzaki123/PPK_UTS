package com.ppk.uts.payload;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RequestPengajuan {
    private String message;
    private String status;
}
