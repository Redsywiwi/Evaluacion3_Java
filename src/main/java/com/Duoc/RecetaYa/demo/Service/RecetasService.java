package com.Duoc.RecetaYa.demo.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.Duoc.RecetaYa.demo.Model.Recetas;
import com.Duoc.RecetaYa.demo.Repository.RecetasRepository;
import com.Duoc.RecetaYa.demo.Exceptions.RecetaPerdidaException;

@Service
public class RecetasService {

    @Autowired
    private RecetasRepository recetasRepository;

    @Autowired
    private ReservaProducer reservaProducer;

    public List<Recetas> listar() {
        return recetasRepository.findAll();
    }

    public Recetas buscarPorId(String id) {
        return recetasRepository.findById(id)
            .orElseThrow(() -> new RecetaPerdidaException("Receta no encontrada"));
    }

    public Recetas crear(Recetas recetas) {
        recetas.setEstado("PENDIENTE_RESERVA");
        Recetas guardada = recetasRepository.save(recetas);
        reservaProducer.enviar(guardada);
        return guardada;
    }

    public Recetas actualizar(String id, Recetas coso) {
        Recetas recnueva = buscarPorId(id);
        recnueva.setNombre(coso.getNombre());
        recnueva.setDescripcion(coso.getDescripcion());
        recnueva.setTotal(coso.getTotal());
        recnueva.setMedicamentoId(coso.getMedicamentoId());
        recnueva.setCantidad(coso.getCantidad());
        return recetasRepository.save(recnueva);
    }

    public void eliminar(String id) {
        Recetas eliminarrec = buscarPorId(id);
        recetasRepository.delete(eliminarrec);
    }
}