package modelodatos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pedido {

	private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

	private final int id;
	private final String cliente;
	private final String detalle;
	private final LocalDateTime fechaCreacion;
	private LocalDateTime fechaAtencion;

	public Pedido(int id, String cliente, String detalle) {
		this.id = id;
		this.cliente = cliente;
		this.detalle = detalle;
		this.fechaCreacion = LocalDateTime.now();
	}

	public int getId() {
		return id;
	}

	public String getCliente() {
		return cliente;
	}

	public String getDetalle() {
		return detalle;
	}

	public String getEstado() {
		return fechaAtencion == null ? "Pendiente" : "Atendido";
	}

	public String getFechaCreacionFormateada() {
		return fechaCreacion.format(FORMATO_FECHA);
	}

	public String getFechaAtencionFormateada() {
		return fechaAtencion == null ? "-" : fechaAtencion.format(FORMATO_FECHA);
	}

	public void marcarComoAtendido() {
		if (fechaAtencion == null) {
			fechaAtencion = LocalDateTime.now();
		}
	}
}
