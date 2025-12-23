package com.spring_app.Servicio;

import com.spring_app.Entidad.Registro;
import com.spring_app.Repositorio.RegistroRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RegistroServicio {

    @Autowired
    private RegistroRepositorio registroRepositorio;

    //Leer
    public List<Registro> mostrarRegistros() {
        return registroRepositorio.findAll();
    }

    //Buscar
    public Optional<Registro> buscarRegistroById(Long id) {
        return registroRepositorio.findById(id);
    }

    //Guardar
    public Registro guardarRegistro(Registro registro) {
        return registroRepositorio.save(registro);
    }

    //Actualizar
    public Registro actualizarRegistro(Long id,Registro registro) {
        Registro registroExistente = buscarRegistroById(id)
        .orElseThrow(() -> new RuntimeException("Registro no encontrado"));
        registroExistente.setNombre(registro.getNombre());
        registroExistente.setDescripcion(registro.getDescripcion());
        registroExistente.setPrecio(registro.getPrecio());
        registroExistente.setCategoria(registro.getCategoria());
        registroExistente.setDisponibilidad(registro.getDisponibilidad());
        return registroRepositorio.save(registroExistente);
    }

    //Eliminar
    public void eliminarRegistro(Long id) {
    Registro registro = buscarRegistroById(id)
        .orElseThrow(() -> new RuntimeException("Registro no encontrado"));
        registroRepositorio.delete(registro);
    }
}
