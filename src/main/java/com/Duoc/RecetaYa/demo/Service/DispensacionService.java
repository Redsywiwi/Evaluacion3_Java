package com.Duoc.RecetaYa.demo.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Duoc.RecetaYa.demo.Exceptions.DispensacionPerdidaException;
import com.Duoc.RecetaYa.demo.Model.Dispensacion;
import com.Duoc.RecetaYa.demo.Repository.DispensacionRepository;

@Service 
public class DispensacionService {
    
    @Autowired 
    private DispensacionRepository dispensacionrepository;

    public List<Dispensacion> listar() {
        return dispensacionrepository.findAll();
    }

    public Dispensacion buscarPorId(String id) {
        return dispensacionrepository.findById(id)
            .orElseThrow(() -> new DispensacionPerdidaException("Dispensacion no encontrada"));
    }

    public Dispensacion crear(Dispensacion dispensacion){
        return dispensacionrepository.save(dispensacion);
    }

    public Dispensacion actualizar(String id, Dispensacion coso){
        Dispensacion disnueva = buscarPorId(id);
        disnueva.setProductodispensado(coso.getProductodispensado());
        disnueva.setFechadispensacion(coso.getFechadispensacion());
        disnueva.setCantidad(coso.getCantidad());
        disnueva.setPreciofinal(coso.getPreciofinal());

        return dispensacionrepository.save(disnueva);
    }

    public void eliminar(String id) {
        Dispensacion eliminardis= buscarPorId(id);
        dispensacionrepository.delete(eliminardis);
    }
}
