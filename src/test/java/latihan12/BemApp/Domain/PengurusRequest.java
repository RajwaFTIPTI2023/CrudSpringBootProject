package latihan12.BemApp.Domain;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class PengurusRequest {

    @NotBlank(message = "NIM wajib diisi")
    private String nim;

    @NotBlank(message = "Nama wajib diisi")
    private String nama;

    @NotBlank(message = "Jabatan wajib diisi")
    private String jabatan;

    @NotBlank(message = "Divisi wajib diisi")
    private String divisi;

    @NotNull(message = "Angkatan wajib diisi")
    private Integer angkatan;

    @Email(message = "Email tidak valid")
    @NotBlank(message = "Email wajib diisi")
    private String email;

    @NotBlank(message = "No HP wajib diisi")
    private String noHp;

    @NotNull(message = "Status aktif wajib diisi")
    private Boolean aktif;
}
