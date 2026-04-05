package modelodatos;

import java.util.ArrayList;
import java.util.List;

public class SistemaPedidos {

	private static final SistemaPedidos INSTANCIA = new SistemaPedidos();

	private final List<Pedido> pedidos = new ArrayList<>();
	private int secuenciaPedido = 1;

	private SistemaPedidos() {
	}

	public static SistemaPedidos getInstancia() {
		return INSTANCIA;
	}

	public synchronized Pedido crearPedido(String cliente, String detalle) {
		Pedido pedido = new Pedido(secuenciaPedido++, cliente, detalle);
		pedidos.add(pedido);
		return pedido;
	}

	public synchronized Pedido atenderSiguientePendiente() {
		for (Pedido pedido : pedidos) {
			if ("Pendiente".equals(pedido.getEstado())) {
				pedido.marcarComoAtendido();
				return pedido;
			}
		}
		return null;
	}

	public synchronized List<Pedido> listarPedidos() {
		return new ArrayList<>(pedidos);
	}
}
