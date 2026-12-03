package icop.parcialpromocionallariol.service.impl;

import icop.parcialpromocionallariol.dto.RequestSocioDto;
import icop.parcialpromocionallariol.dto.ResponseSocioDto;
import icop.parcialpromocionallariol.entity.Socio;
import icop.parcialpromocionallariol.exception.RecursoNoEncontradoException;
import icop.parcialpromocionallariol.exception.ReglaNegocioException;
import icop.parcialpromocionallariol.mapper.SocioMapper;
import icop.parcialpromocionallariol.repository.SocioRepository;
import icop.parcialpromocionallariol.service.SocioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SocioServiceImpl implements SocioService {

    private final SocioRepository socioRepository;
    private final SocioMapper socioMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ResponseSocioDto> listar() {
        return socioRepository.findAll().stream()
                .map(socioMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ResponseSocioDto buscarPorId(Long id) {
        return socioMapper.toDto(obtenerSocio(id));
    }

    @Override
    @Transactional
    public ResponseSocioDto registrar(RequestSocioDto dto) {
        if (socioRepository.existsByDni(dto.getDni())) {
            throw new ReglaNegocioException("Ya existe un socio con el DNI: " + dto.getDni());
        }
        Socio socio = socioRepository.save(socioMapper.toEntity(dto));
        return socioMapper.toDto(socio);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Socio socio = obtenerSocio(id);
        if (!socio.getPrestamos().isEmpty()) {
            throw new ReglaNegocioException(
                    "No se puede eliminar el socio con id: " + id + " porque tiene préstamos asociados");
        }
        socioRepository.delete(socio);
    }

    private Socio obtenerSocio(Long id) {
        return socioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Socio no encontrado con id: " + id));
    }
}
