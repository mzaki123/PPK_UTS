package com.ppk.uts.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ppk.uts.model.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

@Data
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class UserDto implements UserDetails {
    private Long id;

    @NotBlank(message = "Email tidak boleh kosong")
    private String email;

    @NotBlank(message = "Password tidak boleh kosong")
    @Size(min = 6, message = "Minimal panjang password 6 karakter")
    private String password;

    private Role role;

    @NotBlank(message = "Nama tidak boleh kosong")
    private String nama;

    @Override
    @JsonIgnore
    public Collection<?extends GrantedAuthority> getAuthorities() { //memberikan daftar hak akses yang dimiliki yang dalam hal ini null
        return null;
    }

    @Override
    @JsonIgnore
    public String getUsername() {
        return this.email;
    }

    @Override
    @JsonIgnore
    public boolean isAccountNonLocked(){ //memeriksa akun pengguna tidak terkunci
        return true;
    }

    @Override
    @JsonIgnore
    public boolean isCredentialsNonExpired(){ // memeriksa apakah kredensial ( misal pw ) belum kadaluarsa
        return true;
    }

    @Override
    @JsonIgnore
    public boolean isEnabled(){ //memeriksa akun pengguna aktif
        return true;
    }
}
