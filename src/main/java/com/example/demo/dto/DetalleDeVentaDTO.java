	package com.example.demo.dto;
	import java.util.Date;
	import java.util.List;
	import lombok.Data;
	@Data
	public class DetalleDeVentaDTO {
	   private Long ventaId;
	   private Date fecha;
	   private double total;
	   private Long usuarioId; // 🔹 agregamos usuarioId
	
	   private List<DetalleDTO> detalles;
	   @Data
	   public static class DetalleDTO {
	       private String pelicula;
	       private String sala;
	       private Date fecha;
	       private String horario;
	       private String filaButaca;
	       private int numeroButaca;
	       private String combo;
	       private double precioEntrada;
	       private double precioCombo;
	       private double total;
	   }
	}
