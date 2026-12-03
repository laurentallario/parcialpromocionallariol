package icop.parcialpromocionallariol.mapper;

import icop.parcialpromocionallariol.dto.RequestSocioDto;
import icop.parcialpromocionallariol.dto.ResponseSocioDto;
import icop.parcialpromocionallariol.entity.Socio;
import org.springframework.stereotype.Component;

@Component
public class SocioMapper {

    public Socio toEntity(RequestSocioDto dto) {
        Socio socio = new Socio();
        socio.setNombre(dto.getNombre());
        socio.setApellido(dto.getApellido());
        socio.setDni(dto.getDni());
        return socio;
    }

    public ResponseSocioDto toDto(Socio socio) {
        return new ResponseSocioDto(nombreCompleto(socio), socio.getDni());
    }

    public String nombreCompleto(Socio socio) {
        return socio.getNombre() + " " + socio.getApellido();
    }
}
