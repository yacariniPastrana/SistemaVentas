package Configuración;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Menu.Tienda_Maleta;

import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;

public class GuiConfCuoDia extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtCuota;
	private JButton btnCancelar;
	private JButton btnAceptar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			GuiConfCuoDia dialog = new GuiConfCuoDia();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public GuiConfCuoDia() {
		setTitle("Configurar cuota diaria");
		setBounds(100, 100, 450, 114);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(51, 153, 153));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel txtCuotDia = new JLabel("Cuota diaria esperada (S/.)");
			txtCuotDia.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtCuotDia.setBounds(10, 11, 177, 14);
			contentPanel.add(txtCuotDia);
		}
		{
			txtCuota = new JTextField();
			txtCuota.setBackground(new Color(204, 255, 255));
			txtCuota.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtCuota.setBounds(185, 8, 86, 20);
			contentPanel.add(txtCuota);
			txtCuota.setColumns(10);
		}
		{
			btnAceptar = new JButton("Aceptar");
			btnAceptar.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			btnAceptar.addActionListener(this);
			btnAceptar.setBounds(306, 7, 89, 23);
			contentPanel.add(btnAceptar);
		}
		{
			btnCancelar = new JButton("Cancelar");
			btnCancelar.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			btnCancelar.addActionListener(this);
			btnCancelar.setBounds(306, 32, 89, 23);
			contentPanel.add(btnCancelar);
		}
	// Proceso para mostrar el valor actual
		txtCuota.setText(""+Tienda_Maleta.cuotaDiaria);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnAceptar) {
			actionPerformedBtnAceptar(e);
		}
		if (e.getSource() == btnCancelar) {
			actionPerformedBtnCancelar(e);
		}
	}
	protected void actionPerformedBtnCancelar(ActionEvent e) {
	// Proceso para cerrar la ventana
		dispose();
	}
	protected void actionPerformedBtnAceptar(ActionEvent e) {
	// Proceso para modificar las cuota diaria de venta y cerrar
		String cuotDiar=txtCuota.getText();
		Tienda_Maleta.cuotaDiaria=Double.parseDouble((cuotDiar));
		dispose();
	}
}
