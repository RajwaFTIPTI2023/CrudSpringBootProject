package latihan12.BemApp.Domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pengurus {
    private String idPengurus;
    private String nim;
    private String nama;
    private String jabatan;
    private String divisi;
    private Integer angkatan;
    private String email;
    private String noHp;
    private Boolean aktif;
}
