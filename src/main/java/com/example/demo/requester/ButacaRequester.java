package com.example.demo.requester;

import java.util.List;
import org.springframework.http.ResponseEntity;
import com.example.demo.dto.ButacaDTO;

public interface ButacaRequester {

    List<ButacaDTO> listarButacasPorFuncion(int funcionId) throws Exception;

    ResponseEntity<ButacaDTO> actualizarButaca(ButacaDTO butaca) throws Exception;
}
