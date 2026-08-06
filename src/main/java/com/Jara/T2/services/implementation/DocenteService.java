package com.Jara.T2.services.implementation;

import com.Jara.T2.entities.DocenteEntity;
import com.Jara.T2.models.Docente;
import com.Jara.T2.models.DocenteRequest;
import com.Jara.T2.repository.IDocenteRepository;
import com.Jara.T2.services.IDocenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;
import java.util.List;
import tools.jackson.core.type.TypeReference;


@Service
@RequiredArgsConstructor
public class DocenteService implements IDocenteService {

    private final IDocenteRepository iDocenteRepository;

    private final ObjectMapper objectMapper;

    @Override
    public Docente create(DocenteRequest docenteRequest) {

        DocenteEntity docenteEntity =
                objectMapper.convertValue(docenteRequest, DocenteEntity.class);

        DocenteEntity respuesta =
                iDocenteRepository.save(docenteEntity);

        return objectMapper.convertValue(respuesta, Docente.class);
    }
    @Override
    public Docente update(Long id, DocenteRequest docenteRequest) {

        DocenteEntity docenteEntity =
                iDocenteRepository.findById(id).orElse(null);

        if (docenteEntity == null) {
            return null;
        }


        docenteEntity.setNombres(docenteRequest.getNombres());
        docenteEntity.setApellidos(docenteRequest.getApellidos());
        docenteEntity.setCorreo(docenteRequest.getCorreo());
        docenteEntity.setTelefono(docenteRequest.getTelefono());
        docenteEntity.setEspecialidad(docenteRequest.getEspecialidad());
        docenteEntity.setFechaIngreso(docenteRequest.getFechaIngreso());


        DocenteEntity actualizado =
                iDocenteRepository.save(docenteEntity);


        return objectMapper.convertValue(actualizado, Docente.class);
    }
    @Override
    public List<Docente> getAll() {

        return objectMapper.convertValue(
                iDocenteRepository.findAll(),
                new TypeReference<List<Docente>>() {}
        );
    }
    @Override
    public Docente get(Long id) {

        DocenteEntity docenteEntity =
                iDocenteRepository.findById(id).orElse(null);

        if (docenteEntity == null) {
            return null;
        }

        return objectMapper.convertValue(
                docenteEntity,
                Docente.class
        );
    }


    @Override
    public boolean delete(Long id) {

        if (!iDocenteRepository.existsById(id)) {
            return false;
        }

        iDocenteRepository.deleteById(id);

        return true;
    }
}
