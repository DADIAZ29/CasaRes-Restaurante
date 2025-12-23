package com.spring_app.Repositorio;

import com.spring_app.Entidad.Registro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistroRepositorio extends JpaRepository<Registro,Long> {

}
