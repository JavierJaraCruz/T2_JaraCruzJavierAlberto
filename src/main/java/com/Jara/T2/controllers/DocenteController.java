package com.Jara.T2.controllers;

import com.Jara.T2.models.Docente;
import com.Jara.T2.models.DocenteRequest;
import com.Jara.T2.services.IDocenteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/docentes")
@RequiredArgsConstructor
public class DocenteController
{

    private final IDocenteService iDocenteService;
    @PostMapping
    public ResponseEntity<Docente> create(
            @RequestBody @Valid DocenteRequest docenteRequest) {

        return ResponseEntity
                .status(201)
                .body(iDocenteService.create(docenteRequest));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Docente> update(
            @PathVariable Long id,
            @RequestBody @Valid DocenteRequest docenteRequest) {

        Docente respuesta = iDocenteService.update(id, docenteRequest);

        if (respuesta == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(respuesta);
    }
    @GetMapping
    public ResponseEntity<List<Docente>> getAll() {
        return ResponseEntity.ok(iDocenteService.getAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Docente> get(
            @PathVariable Long id) {

        Docente docente = iDocenteService.get(id);

        if (docente == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(docente);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        boolean eliminado = iDocenteService.delete(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
