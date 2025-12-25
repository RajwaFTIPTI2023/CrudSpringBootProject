package latihan12.BemApp.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import latihan12.BemApp.Config.DuplicateResourceException;
import latihan12.BemApp.Config.ResourceNotFoundException;
import latihan12.BemApp.Domain.Pengurus;
import latihan12.BemApp.Domain.PengurusRequest;
import latihan12.BemApp.Entity.PengurusEntity;
import latihan12.BemApp.Repository.PengurusRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PengurusService {

    private final PengurusRepository repository;

    public List<Pengurus> getAll() {
        return repository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public Pengurus getById(String id) {
        return toDto(findEntity(id));
    }

    public Pengurus create(PengurusRequest request) {
        if (repository.existsByNim(request.getNim())) {
            throw new DuplicateResourceException("NIM sudah terdaftar");
        }
        if (repository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email sudah terdaftar");
        }

        PengurusEntity entity = new PengurusEntity();
        entity.setIdPengurus(generateId());
        mapRequest(entity, request);

        return toDto(repository.save(entity));
    }

    public Pengurus update(String id, PengurusRequest request) {
        PengurusEntity entity = findEntity(id);

        if (!entity.getNim().equals(request.getNim()) && repository.existsByNim(request.getNim())) {
            throw new DuplicateResourceException("NIM sudah terdaftar");
        }
        if (!entity.getEmail().equals(request.getEmail()) && repository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email sudah terdaftar");
        }

        mapRequest(entity, request);
        return toDto(repository.save(entity));
    }

    public void delete(String id) {
        repository.delete(findEntity(id));
    }

    private PengurusEntity findEntity(String id) {
        return repository.findByIdPengurus(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pengurus tidak ditemukan"));
    }

    private void mapRequest(PengurusEntity e, PengurusRequest r) {
        e.setNim(r.getNim());
        e.setNama(r.getNama());
        e.setJabatan(r.getJabatan());
        e.setDivisi(r.getDivisi());
        e.setAngkatan(r.getAngkatan());
        e.setEmail(r.getEmail());
        e.setNoHp(r.getNoHp());
        e.setAktif(r.getAktif());
    }

    private Pengurus toDto(PengurusEntity e) {
        return new Pengurus(
                e.getIdPengurus(),
                e.getNim(),
                e.getNama(),
                e.getJabatan(),
                e.getDivisi(),
                e.getAngkatan(),
                e.getEmail(),
                e.getNoHp(),
                e.getAktif()
        );
    }

    private String generateId() {
        String maxId = repository.findMaxIdPengurus();
        int next = (maxId == null) ? 1 : Integer.parseInt(maxId.substring(1)) + 1;
        return "P" + String.format("%05d", next);
    }
}
