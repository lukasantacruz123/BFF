package com.example.demo.dto;

import java.util.List;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VentaDTO {

    @NotNull
    private Long usuarioId;

    private String usuarioEmail; 

    @NotNull
    private List<DetalleVentaItem> items;

    @Data
    public static class DetalleVentaItem {
        private Long funcionId;
        private String filaButaca;
        private int numeroButaca;
        private List<Long> comboIds;
    }
}
