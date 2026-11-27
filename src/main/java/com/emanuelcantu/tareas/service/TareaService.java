package com.emanuelcantu.tareas.service;

import com.emanuelcantu.tareas.exception.TareaNoEncontradaException;
import com.emanuelcantu.tareas.model.Tarea;
import com.emanuelcantu.tareas.repository.TareaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaService {

    private final TareaRepository repository;

    public TareaService(TareaRepository repository) {
        this.repository = repository;
    }

    public List<Tarea> listar(Boolean completada) {
        List<Tarea> tareas = repository.listar();
        if (completada == null) {
            return tareas;
        }
        return tareas.stream()
                .filter(tarea -> tarea.isCompletada() == completada)
                .toList();
    }

    public Tarea buscarPorId(Long id) {
        return repository.buscarPorId(id)
                .orElseThrow(() -> new TareaNoEncontradaException(id));
    }

    public Tarea crear(Tarea tarea) {
        tarea.setId(null);
        tarea.setCompletada(false);
        return repository.guardar(tarea);
    }

    public Tarea actualizar(Long id, Tarea datos) {
        Tarea tarea = buscarPorId(id);
        tarea.setTitulo(datos.getTitulo());
        tarea.setDescripcion(datos.getDescripcion());
        tarea.setCompletada(datos.isCompletada());
        return repository.guardar(tarea);
    }

    public Tarea cambiarCompletada(Long id, boolean completada) {
        Tarea tarea = buscarPorId(id);
        tarea.setCompletada(completada);
        return repository.guardar(tarea);
    }

    public void eliminar(Long id) {
        buscarPorId(id);
        repository.eliminar(id);
    }
}
