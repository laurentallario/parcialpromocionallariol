package icop.parcialpromocionallariol.mapper;

import icop.parcialpromocionallariol.dto.RequestPrestamoDto;
import icop.parcialpromocionallariol.dto.ResponsePrestamoDto;
import icop.parcialpromocionallariol.entity.Prestamo;
import icop.parcialpromocionallariol.entity.Socio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PrestamoMapper {

    private final SocioMapper socioMapper;

    public Prestamo toEntity(RequestPrestamoDto dto, Socio socio) {
        Prestamo prestamo = new Prestamo();
        prestamo.setTituloLibro(dto.getTituloLibro());
        prestamo.setFechaPrestamo(dto.getFechaPrestamo());
        prestamo.setDevuelto(false);
        prestamo.setSocio(socio);
        return prestamo;
    }

    public ResponsePrestamoDto toDto(Prestamo prestamo) {
        return new ResponsePrestamoDto(
                prestamo.getId(),
                prestamo.getTituloLibro(),
                prestamo.getFechaPrestamo(),
                prestamo.isDevuelto(),
                socioMapper.nombreCompleto(prestamo.getSocio()));
    }
}
