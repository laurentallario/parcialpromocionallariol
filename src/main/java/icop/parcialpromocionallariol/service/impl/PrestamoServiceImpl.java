package icop.parcialpromocionallariol.service.impl;

import icop.parcialpromocionallariol.dto.RequestPrestamoDto;
import icop.parcialpromocionallariol.dto.ResponsePrestamoDto;
import icop.parcialpromocionallariol.entity.Prestamo;
import icop.parcialpromocionallariol.entity.Socio;
import icop.parcialpromocionallariol.exception.RecursoNoEncontradoException;
import icop.parcialpromocionallariol.exception.ReglaNegocioException;
import icop.parcialpromocionallariol.mapper.PrestamoMapper;
import icop.parcialpromocionallariol.repository.PrestamoRepository;
import icop.parcialpromocionallariol.repository.SocioRepository;
import icop.parcialpromocionallariol.service.PrestamoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PrestamoServiceImpl implements PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final SocioRepository socioRepository;
    private final PrestamoMapper prestamoMapper;

    @Override
    @Transactional
    public ResponsePrestamoDto registrar(RequestPrestamoDto dto) {
        Socio socio = obtenerSocio(dto.getSocioId());
        if (prestamoRepository.existsByTituloLibroAndDevueltoFalse(dto.getTituloLibro())) {
            throw new ReglaNegocioException("El libro " + dto.getTituloLibro() + " ya se encuentra prestado");
        }
        Prestamo prestamo = prestamoRepository.save(prestamoMapper.toEntity(dto, socio));
        return prestamoMapper.toDto(prestamo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResponsePrestamoDto> listarPorSocio(Long socioId) {
        // La lista se obtiene navegando la relación del socio
        return obtenerSocio(socioId).getPrestamos().stream()
                .map(prestamoMapper::toDto)
                .toList();
    }

    private Socio obtenerSocio(Long id) {
        return socioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Socio no encontrado con id: " + id));
    }
}
