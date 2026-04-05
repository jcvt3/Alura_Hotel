package views;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.Toolkit;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import modelodatos.Pedido;
import modelodatos.SistemaPedidos;

@SuppressWarnings("serial")
public class PedidosView extends JFrame {

	private JPanel contentPane;
	private JTextField txtCliente;
	private JTextField txtDetalle;
	private JTable tablaPedidos;
	private DefaultTableModel modeloTabla;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PedidosView frame = new PedidosView();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public PedidosView() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(PedidosView.class.getResource("/imagenes/aH-40px.png")));
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 950, 620);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		setLocationRelativeTo(null);
		setResizable(false);
		setUndecorated(true);

		JPanel header = new JPanel();
		header.setBackground(Color.WHITE);
		header.setBounds(0, 0, 950, 36);
		header.setLayout(null);
		contentPane.add(header);

		JPanel btnExit = new JPanel();
		btnExit.setBackground(Color.WHITE);
		btnExit.setBounds(897, 0, 53, 36);
		btnExit.setLayout(null);
		header.add(btnExit);

		JLabel lblExit = new JLabel("X");
		lblExit.setHorizontalAlignment(SwingConstants.CENTER);
		lblExit.setFont(new Font("Roboto", Font.PLAIN, 18));
		lblExit.setBounds(0, 0, 53, 36);
		btnExit.add(lblExit);
		btnExit.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(java.awt.event.MouseEvent e) {
				dispose();
			}
		});

		JPanel panelTitulo = new JPanel();
		panelTitulo.setBackground(new Color(12, 138, 199));
		panelTitulo.setBounds(0, 36, 950, 90);
		panelTitulo.setLayout(null);
		contentPane.add(panelTitulo);

		JLabel lblTitulo = new JLabel("Sistema de pedidos");
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("Roboto", Font.BOLD, 28));
		lblTitulo.setBounds(339, 25, 285, 40);
		panelTitulo.add(lblTitulo);

		JLabel lblCliente = new JLabel("Cliente");
		lblCliente.setFont(new Font("Roboto", Font.PLAIN, 16));
		lblCliente.setBounds(32, 153, 90, 24);
		contentPane.add(lblCliente);

		txtCliente = new JTextField();
		txtCliente.setBounds(32, 181, 280, 33);
		contentPane.add(txtCliente);
		txtCliente.setColumns(10);

		JLabel lblDetalle = new JLabel("Pedido");
		lblDetalle.setFont(new Font("Roboto", Font.PLAIN, 16));
		lblDetalle.setBounds(332, 153, 90, 24);
		contentPane.add(lblDetalle);

		txtDetalle = new JTextField();
		txtDetalle.setColumns(10);
		txtDetalle.setBounds(332, 181, 420, 33);
		contentPane.add(txtDetalle);

		JButton btnCrearPedido = new JButton("Crear pedido");
		btnCrearPedido.setBackground(SystemColor.textHighlight);
		btnCrearPedido.setForeground(Color.WHITE);
		btnCrearPedido.setFont(new Font("Roboto", Font.BOLD, 14));
		btnCrearPedido.setBounds(772, 181, 146, 33);
		btnCrearPedido.addActionListener(e -> crearPedido());
		contentPane.add(btnCrearPedido);

		JButton btnAtenderPedido = new JButton("Atender siguiente");
		btnAtenderPedido.setForeground(Color.WHITE);
		btnAtenderPedido.setFont(new Font("Roboto", Font.BOLD, 14));
		btnAtenderPedido.setBackground(new Color(28, 171, 95));
		btnAtenderPedido.setBounds(772, 225, 146, 33);
		btnAtenderPedido.addActionListener(e -> atenderSiguientePedido());
		contentPane.add(btnAtenderPedido);

		JButton btnVolver = new JButton("Volver");
		btnVolver.setIcon(new ImageIcon(PedidosView.class.getResource("/imagenes/reservas.png")));
		btnVolver.setBounds(32, 567, 120, 32);
		btnVolver.addActionListener(e -> {
			MenuUsuario menuUsuario = new MenuUsuario();
			menuUsuario.setVisible(true);
			dispose();
		});
		contentPane.add(btnVolver);

		modeloTabla = new DefaultTableModel(new Object[] { "N°", "Cliente", "Pedido", "Estado", "Creado", "Atendido" }, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tablaPedidos = new JTable(modeloTabla);
		JScrollPane scrollPane = new JScrollPane(tablaPedidos);
		scrollPane.setBounds(32, 269, 886, 281);
		contentPane.add(scrollPane);

		refrescarTabla();
	}

	private void crearPedido() {
		String cliente = txtCliente.getText().trim();
		String detalle = txtDetalle.getText().trim();

		if (cliente.isEmpty() || detalle.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Debe completar cliente y pedido.");
			return;
		}

		SistemaPedidos.getInstancia().crearPedido(cliente, detalle);
		txtCliente.setText("");
		txtDetalle.setText("");
		refrescarTabla();
		JOptionPane.showMessageDialog(this, "Pedido registrado correctamente.");
	}

	private void atenderSiguientePedido() {
		Pedido pedidoAtendido = SistemaPedidos.getInstancia().atenderSiguientePendiente();
		if (pedidoAtendido == null) {
			JOptionPane.showMessageDialog(this, "No hay pedidos pendientes por atender.");
			return;
		}

		refrescarTabla();
		JOptionPane.showMessageDialog(this,
				"Pedido atendido: #" + pedidoAtendido.getId() + " - " + pedidoAtendido.getCliente());
	}

	private void refrescarTabla() {
		modeloTabla.setRowCount(0);
		List<Pedido> pedidos = SistemaPedidos.getInstancia().listarPedidos();
		for (Pedido pedido : pedidos) {
			modeloTabla.addRow(new Object[] { pedido.getId(), pedido.getCliente(), pedido.getDetalle(), pedido.getEstado(),
					pedido.getFechaCreacionFormateada(), pedido.getFechaAtencionFormateada() });
		}
	}
}
