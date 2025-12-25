package latihan12.BemApp.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "pengurus")
@Data
public class PengurusEntity {

    @Id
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
