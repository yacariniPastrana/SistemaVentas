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

public class CantOpt extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtCanOpt;
	private JButton btnCancelar;
	private JButton btnAceptar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			CantOpt dialog = new CantOpt();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public CantOpt() {
		setTitle("Configurar cantidad \u00F3ptima");
		setBounds(100, 100, 516, 112);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(51, 153, 153));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel txtCanOpt = new JLabel("Cantidad \u00F3ptima de unidades vendidas");
			txtCanOpt.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtCanOpt.setBounds(10, 11, 228, 14);
			contentPanel.add(txtCanOpt);
		}
		{
			txtCanOpt = new JTextField();
			txtCanOpt.setBackground(new Color(204, 255, 255));
			txtCanOpt.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtCanOpt.setBounds(248, 8, 127, 20);
			contentPanel.add(txtCanOpt);
			txtCanOpt.setColumns(10);
		}
		{
			btnAceptar = new JButton("Aceptar");
			btnAceptar.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			btnAceptar.addActionListener(this);
			btnAceptar.setBounds(401, 7, 89, 23);
			contentPanel.add(btnAceptar);
		}
		{
			btnCancelar = new JButton("Cancelar");
			btnCancelar.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			btnCancelar.addActionListener(this);
			btnCancelar.setBounds(401, 39, 89, 23);
			contentPanel.add(btnCancelar);
		}
	// Proceso para mostrar el valor actual
		txtCanOpt.setText(""+Tienda_Maleta.cantidadOptima);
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
	// Proceso para cerrar ventana
		dispose();
	}
	protected void actionPerformedBtnAceptar(ActionEvent e) {
	// Proceso para modificar la cantidad optima y cerrar
		String CantOptima=txtCanOpt.getText();
		Tienda_Maleta.cantidadOptima=Integer.parseInt((CantOptima));
		dispose();
	}
}
