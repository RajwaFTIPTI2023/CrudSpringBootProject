package latihan12.BemApp.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import latihan12.BemApp.Entity.PengurusEntity;

@Repository
public interface PengurusRepository extends JpaRepository<PengurusEntity, String> {

    @Query("SELECT MAX(p.idPengurus) FROM PengurusEntity p")
    String findMaxIdPengurus();

    boolean existsByNim(String nim);
    boolean existsByEmail(String email);

    Optional<PengurusEntity> findByIdPengurus(String idPengurus);
}
