package com.Jara.T2.services;

import com.Jara.T2.models.Docente;
import com.Jara.T2.models.DocenteRequest;

import java.util.List;

public interface IDocenteService {

    Docente create(DocenteRequest docente);

    Docente update(Long id, DocenteRequest docente);

    List<Docente> getAll();

    Docente get(Long id);

    boolean delete(Long id);
}
