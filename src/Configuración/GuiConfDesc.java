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

public class GuiConfDesc extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtA1;
	private JTextField txtA2;
	private JTextField txtA3;
	private JTextField txtA4;
	private JButton btnCerrar;
	private JButton btnAceptar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			GuiConfDesc dialog = new GuiConfDesc();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public GuiConfDesc() {
		setTitle("Configurar porcentajes de descuento");
		setBounds(100, 100, 450, 266);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(51, 153, 153));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel txtB = new JLabel("6 a 10 unidades");
			txtB.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtB.setBounds(10, 85, 99, 14);
			contentPanel.add(txtB);
		}
		{
			JLabel txtA = new JLabel("1 a 5 unidades");
			txtA.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtA.setBounds(10, 42, 99, 14);
			contentPanel.add(txtA);
		}
		{
			JLabel txtC = new JLabel("11 a 15 unidades");
			txtC.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtC.setBounds(10, 131, 106, 14);
			contentPanel.add(txtC);
		}
		{
			JLabel txtD = new JLabel("M\u00E1s de 15 unidades");
			txtD.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtD.setBounds(10, 180, 129, 14);
			contentPanel.add(txtD);
		}
		{
			txtA1 = new JTextField();
			txtA1.setBackground(new Color(204, 255, 255));
			txtA1.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtA1.setBounds(139, 40, 86, 20);
			contentPanel.add(txtA1);
			txtA1.setColumns(10);
		}
		{
			txtA2 = new JTextField();
			txtA2.setBackground(new Color(204, 255, 255));
			txtA2.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtA2.setColumns(10);
			txtA2.setBounds(139, 83, 86, 20);
			contentPanel.add(txtA2);
		}
		{
			txtA3 = new JTextField();
			txtA3.setBackground(new Color(204, 255, 255));
			txtA3.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtA3.setColumns(10);
			txtA3.setBounds(139, 129, 86, 20);
			contentPanel.add(txtA3);
		}
		{
			txtA4 = new JTextField();
			txtA4.setBackground(new Color(204, 255, 255));
			txtA4.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtA4.setColumns(10);
			txtA4.setBounds(139, 178, 86, 20);
			contentPanel.add(txtA4);
		}
		{
			JLabel txt_A = new JLabel("%");
			txt_A.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txt_A.setBounds(228, 43, 46, 14);
			contentPanel.add(txt_A);
		}
		{
			JLabel txt_B = new JLabel("%");
			txt_B.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txt_B.setBounds(228, 86, 46, 14);
			contentPanel.add(txt_B);
		}
		{
			JLabel txt_C = new JLabel("%");
			txt_C.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txt_C.setBounds(228, 132, 46, 14);
			contentPanel.add(txt_C);
		}
		{
			JLabel txt_D = new JLabel("%");
			txt_D.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txt_D.setBounds(228, 181, 46, 14);
			contentPanel.add(txt_D);
		}
		{
			btnAceptar = new JButton("Aceptar");
			btnAceptar.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			btnAceptar.addActionListener(this);
			btnAceptar.setBounds(303, 38, 89, 23);
			contentPanel.add(btnAceptar);
		}
		{
			btnCerrar = new JButton("Cancelar");
			btnCerrar.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			btnCerrar.addActionListener(this);
			btnCerrar.setBounds(303, 72, 89, 23);
			contentPanel.add(btnCerrar);
		}
	// Proceso para mostar valor actual
			txtA1.setText(""+Tienda_Maleta.porcentaje1);
			txtA2.setText(""+Tienda_Maleta.porcentaje2);
			txtA3.setText(""+Tienda_Maleta.porcentaje3);
			txtA4.setText(""+Tienda_Maleta.porcentaje4);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnAceptar) {
			actionPerformedBtnAceptar(e);
		}
		if (e.getSource() == btnCerrar) {
			actionPerformedBtnCerrar(e);
		}
	}
	protected void actionPerformedBtnCerrar(ActionEvent e) {
	// Proceso para cerrar ventana
		dispose();
	}
	protected void actionPerformedBtnAceptar(ActionEvent e) {
	// Proceso para modificar los descuentos y cerrar
		String porcentaje1=txtA1.getText();
		Tienda_Maleta.porcentaje1=Double.parseDouble((porcentaje1));

		String porcentaje2=txtA2.getText();
		Tienda_Maleta.porcentaje2=Double.parseDouble((porcentaje2));
		
		String porcentaje3=txtA3.getText();
		Tienda_Maleta.porcentaje3=Double.parseDouble((porcentaje3));
		
		String porcentaje4=txtA4.getText();
		Tienda_Maleta.porcentaje4=Double.parseDouble((porcentaje4));
		dispose(); 
	}
}
