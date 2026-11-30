package com.Duoc.RecetaYa.demo.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.Duoc.RecetaYa.demo.Model.Inventario;
import com.Duoc.RecetaYa.demo.Model.Recetas;
import com.Duoc.RecetaYa.demo.Repository.InventarioRepository;
import com.Duoc.RecetaYa.demo.Repository.RecetasRepository;
import com.Duoc.RecetaYa.demo.Exceptions.InventarioPerdidoException;
import com.Duoc.RecetaYa.demo.Exceptions.RecetaPerdidaException;

@Service
public class InventarioService {

    @Autowired
    private InventarioRepository inventariorepository;

    @Autowired
    private RecetasRepository recetasRepository;

    public List<Inventario> listar() {
        return inventariorepository.findAll();
    }

    public Inventario buscarPorId(String id) {
        return inventariorepository.findById(id)
            .orElseThrow(() -> new InventarioPerdidoException("Inventario no encontrado"));
    }

    public Inventario crear(Inventario inventario) {
        return inventariorepository.save(inventario);
    }

    public Inventario actualizar(String id, Inventario coso) {
        Inventario invnuevo = buscarPorId(id);
        invnuevo.setNombre(coso.getNombre());
        invnuevo.setCantidad(coso.getCantidad());
        invnuevo.setFechaVencimiento(coso.getFechaVencimiento());
        invnuevo.setUnidadMedida(coso.getUnidadMedida());
        invnuevo.setCategoria(coso.getCategoria());
        invnuevo.setDescripcion(coso.getDescripcion());
        invnuevo.setPrecio(coso.getPrecio());
        return inventariorepository.save(invnuevo);
    }

    public void eliminar(String id) {
        Inventario eliminarinv = buscarPorId(id);
        inventariorepository.delete(eliminarinv);
    }

    public boolean reservar(String recetaId, String medicamentoId, int cantidad) {
        Recetas receta = recetasRepository.findById(recetaId)
            .orElseThrow(() -> new RecetaPerdidaException("Receta no encontrada"));
        if (!"PENDIENTE_RESERVA".equals(receta.getEstado())) {
            return true; // ya procesada: SQS puede entregar un mensaje dos veces
        }
        Inventario item = buscarPorId(medicamentoId);
        if (item.getCantidad() < cantidad) {
            receta.setEstado("SIN_STOCK");
            recetasRepository.save(receta);
            return false;
        }
        item.setCantidad(item.getCantidad() - cantidad);
        inventariorepository.save(item);
        receta.setEstado("RESERVADA");
        recetasRepository.save(receta);
        return true;
    }
}