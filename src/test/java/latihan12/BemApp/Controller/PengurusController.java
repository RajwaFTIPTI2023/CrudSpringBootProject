package latihan12.BemApp.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import latihan12.BemApp.Domain.Pengurus;
import latihan12.BemApp.Domain.PengurusRequest;
import latihan12.BemApp.Service.PengurusService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/pengurus")
@RequiredArgsConstructor
public class PengurusController {

    private final PengurusService service;

    @GetMapping
    public List<Pengurus> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Pengurus getById(@PathVariable String id) {
        return service.getById(id);
    }

    @PostMapping
    public Pengurus create(@Valid @RequestBody PengurusRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public Pengurus update(@PathVariable String id,
                           @Valid @RequestBody PengurusRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}
