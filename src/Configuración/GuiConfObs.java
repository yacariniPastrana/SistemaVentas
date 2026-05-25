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
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.Color;
import java.awt.Font;

public class GuiConfObs extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtA2;
	private JTextField txtA3;
	private JTextField txtA4;
	private JButton btnCancelar;
	private JButton btnAceptar;
	private JComboBox cboA1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			GuiConfObs dialog = new GuiConfObs();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public GuiConfObs() {
		setTitle("Configurar obsequios");
		setBounds(100, 100, 450, 266);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(51, 153, 153));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel txtA1 = new JLabel("Tipo de obsequio");
			txtA1.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtA1.setBounds(10, 42, 99, 14);
			contentPanel.add(txtA1);
		}
		{
			JLabel txtA2 = new JLabel("1 a 5 unidades");
			txtA2.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtA2.setBounds(10, 85, 99, 14);
			contentPanel.add(txtA2);
		}
		{
			JLabel txtA3 = new JLabel("6 a 10 unidades");
			txtA3.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtA3.setBounds(10, 131, 99, 14);
			contentPanel.add(txtA3);
		}
		{
			JLabel txtA4 = new JLabel("11 a m\u00E1s unidades");
			txtA4.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtA4.setBounds(10, 180, 119, 14);
			contentPanel.add(txtA4);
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
			btnAceptar = new JButton("Aceptar");
			btnAceptar.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			btnAceptar.addActionListener(this);
			btnAceptar.setBounds(303, 38, 89, 23);
			contentPanel.add(btnAceptar);
		}
		{
			btnCancelar = new JButton("Cancelar");
			btnCancelar.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			btnCancelar.addActionListener(this);
			btnCancelar.setBounds(303, 72, 89, 23);
			contentPanel.add(btnCancelar);
		}
		{
			cboA1 = new JComboBox();
			cboA1.setBackground(new Color(204, 255, 255));
			cboA1.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			cboA1.setModel(new DefaultComboBoxModel(new String[] {"USB", "Cuaderno", "Lapicero"}));
			cboA1.setBounds(139, 40, 86, 20);
			contentPanel.add(cboA1);
		}
	// Proceso para mostar valor actual
			txtA2.setText(""+Tienda_Maleta.obsequioCantidad1);
			txtA3.setText(""+Tienda_Maleta.obsequioCantidad2);
			txtA4.setText(""+Tienda_Maleta.obsequioCantidad3);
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
	// Proceso para escoger el obsequio
		int tipoObs=cboA1.getSelectedIndex();
		
		if (tipoObs==0)  
			Tienda_Maleta.tipoObsequio=Tienda_Maleta.obsequio1;
		else if (tipoObs==1)
			Tienda_Maleta.tipoObsequio=Tienda_Maleta.obsequio2;
		else if (tipoObs==2)
			Tienda_Maleta.tipoObsequio=Tienda_Maleta.obsequio3;
	// Proceso para cambiar la cantidad de los obsequios y cerrar
		String obsequio2=txtA2.getText();
		Tienda_Maleta.obsequioCantidad1=Integer.parseInt((obsequio2));
		
		String obsequio3=txtA3.getText();
		Tienda_Maleta.obsequioCantidad2=Integer.parseInt((obsequio3));
		
		String obsequio4=txtA4.getText();
		Tienda_Maleta.obsequioCantidad3=Integer.parseInt((obsequio4));
		dispose();
		}
	
	}

