package com.emanuelcantu.tareas.repository;

import com.emanuelcantu.tareas.model.Tarea;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Repositorio en memoria. Cumple el mismo contrato que tendría
 * un repositorio con base de datos, así que se puede cambiar
 * después por JPA sin tocar el servicio ni el controlador.
 */
@Repository
public class TareaRepository {

    private final Map<Long, Tarea> tareas = new ConcurrentHashMap<>();
    private final AtomicLong siguienteId = new AtomicLong(1);

    public List<Tarea> listar() {
        return new ArrayList<>(tareas.values());
    }

    public Optional<Tarea> buscarPorId(Long id) {
        return Optional.ofNullable(tareas.get(id));
    }

    public Tarea guardar(Tarea tarea) {
        if (tarea.getId() == null) {
            tarea.setId(siguienteId.getAndIncrement());
            tarea.setCreadaEn(LocalDateTime.now());
        }
        tareas.put(tarea.getId(), tarea);
        return tarea;
    }

    public void eliminar(Long id) {
        tareas.remove(id);
    }
}
