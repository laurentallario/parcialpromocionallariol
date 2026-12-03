package icop.parcialpromocionallariol.service;

import icop.parcialpromocionallariol.dto.RequestPrestamoDto;
import icop.parcialpromocionallariol.dto.ResponsePrestamoDto;

import java.util.List;

public interface PrestamoService {

    ResponsePrestamoDto registrar(RequestPrestamoDto dto);

    List<ResponsePrestamoDto> listarPorSocio(Long socioId);
}
