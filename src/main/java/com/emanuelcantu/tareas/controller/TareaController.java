package com.emanuelcantu.tareas.controller;

import com.emanuelcantu.tareas.model.Tarea;
import com.emanuelcantu.tareas.service.TareaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    private final TareaService service;

    public TareaController(TareaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Tarea> listar(@RequestParam(required = false) Boolean completada) {
        return service.listar(completada);
    }

    @GetMapping("/{id}")
    public Tarea buscarPorId(@PathVariable("id") Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Tarea> crear(@Valid @RequestBody Tarea tarea) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(tarea));
    }

    @PutMapping("/{id}")
    public Tarea actualizar(@PathVariable("id") Long id, @Valid @RequestBody Tarea tarea) {
        return service.actualizar(id, tarea);
    }

    @PatchMapping("/{id}/completada")
    public Tarea cambiarCompletada(@PathVariable("id") Long id, @RequestBody Map<String, Boolean> cuerpo) {
        return service.cambiarCompletada(id, Boolean.TRUE.equals(cuerpo.get("completada")));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable("id") Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
