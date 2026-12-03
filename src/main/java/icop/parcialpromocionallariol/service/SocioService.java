package icop.parcialpromocionallariol.service;

import icop.parcialpromocionallariol.dto.RequestSocioDto;
import icop.parcialpromocionallariol.dto.ResponseSocioDto;

import java.util.List;

public interface SocioService {

    List<ResponseSocioDto> listar();

    ResponseSocioDto buscarPorId(Long id);

    ResponseSocioDto registrar(RequestSocioDto dto);

    void eliminar(Long id);
}
