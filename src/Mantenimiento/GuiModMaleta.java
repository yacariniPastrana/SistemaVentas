package Mantenimiento;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Menu.Tienda_Maleta;

import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import java.awt.Color;
import java.awt.Font;

public class GuiModMaleta extends JDialog implements ActionListener, ItemListener {
	// Declaracion de variables
	int model;
	double preNuevo, ancNuevo, altNuevo, fonNuevo;

	private final JPanel contentPanel = new JPanel();
	private JTextField txtPre;
	private JTextField txtAnc;
	private JTextField txtAlt;
	private JTextField txtFon;
	private JButton btnCerrar;
	private JButton btnGrabar;
	private JComboBox cboM;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			GuiModMaleta dialog = new GuiModMaleta();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public GuiModMaleta() {
		setTitle("Modificar maleta");
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(51, 153, 153));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
			JLabel txtModelo = new JLabel("Modelo");
			txtModelo.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtModelo.setBounds(10, 32, 78, 14);
			contentPanel.add(txtModelo);
		
		
			JLabel txtFondo = new JLabel("Fondo (cm)");
			txtFondo.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtFondo.setBounds(10, 225, 78, 14);
			contentPanel.add(txtFondo);
		
		
			JLabel txtPrecio = new JLabel("Precio (S/)");
			txtPrecio.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtPrecio.setBounds(10, 82, 78, 14);
			contentPanel.add(txtPrecio);
	
		
			JLabel txtAncho = new JLabel("Ancho (cm)");
			txtAncho.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtAncho.setBounds(10, 129, 78, 14);
			contentPanel.add(txtAncho);
		
		
			JLabel txtAlto = new JLabel("Alto (cm)");
			txtAlto.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtAlto.setBounds(10, 177, 78, 14);
			contentPanel.add(txtAlto);
	
		
			cboM = new JComboBox();
			cboM.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			cboM.setBackground(new Color(204, 255, 255));
			cboM.addItemListener(this);
			cboM.setModel(new DefaultComboBoxModel(new String[] {"Aviator", "Century", "Benneton", "Lucas", "Samsonite"}));
			cboM.setBounds(105, 28, 201, 22);
			contentPanel.add(cboM);
		
		
			txtPre = new JTextField();
			txtPre.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtPre.setBackground(new Color(204, 255, 255));
			txtPre.setColumns(10);
			txtPre.setBounds(105, 79, 201, 20);
			contentPanel.add(txtPre);
		
		
			txtAnc = new JTextField();
			txtAnc.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtAnc.setBackground(new Color(204, 255, 255));
			txtAnc.setColumns(10);
			txtAnc.setBounds(105, 126, 201, 20);
			contentPanel.add(txtAnc);
		
		
			txtAlt = new JTextField();
			txtAlt.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtAlt.setBackground(new Color(204, 255, 255));
			txtAlt.setColumns(10);
			txtAlt.setBounds(105, 174, 201, 20);
			contentPanel.add(txtAlt);
		
		
			txtFon = new JTextField();
			txtFon.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			txtFon.setBackground(new Color(204, 255, 255));
			txtFon.setColumns(10);
			txtFon.setBounds(105, 222, 201, 20);
			contentPanel.add(txtFon);
		
		
			btnCerrar = new JButton("Cerrar");
			btnCerrar.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			btnCerrar.addActionListener(this);
			btnCerrar.setBounds(316, 28, 89, 23);
			contentPanel.add(btnCerrar);
		
		
			btnGrabar = new JButton("Grabar");
			btnGrabar.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
			btnGrabar.addActionListener(this);
			btnGrabar.setBounds(316, 78, 89, 23);
			contentPanel.add(btnGrabar);
			
		// Proceso para mostrar los valores
			cboM.setToolTipText(Tienda_Maleta.modelo0);
			txtPre.setText(""+Tienda_Maleta.precio0);
			txtAnc.setText(""+Tienda_Maleta.ancho0);
			txtAlt.setText(""+Tienda_Maleta.alto0);
			txtFon.setText(""+Tienda_Maleta.fondo0);
		
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnGrabar) {
			actionPerformedBtnGrabar(e);
		}
		if (e.getSource() == btnCerrar) {
			actionPerformedBtnCerrar(e);
		}
	}
	protected void actionPerformedBtnCerrar(ActionEvent e) {
	// Proceso para cerrar ventana
		dispose();
	}
	protected void actionPerformedBtnGrabar(ActionEvent e) {
	// Declaracion de procesos para modificar
		IngresarDatos();
		NuevoPrecio();
		NuevoAncho();
		NuevoAlto();
		NuevoFondo();
		MostrarResultados();
	}
	// Proceso para ingreso de datos
	void IngresarDatos() {
		preNuevo=Double.parseDouble(txtPre.getText());
		ancNuevo=Double.parseDouble(txtAnc.getText());
		altNuevo=Double.parseDouble(txtAlt.getText());
		fonNuevo=Double.parseDouble(txtFon.getText());
	}
	// Proceso para los precios nuevos
	void NuevoPrecio() {
		switch (model) {
		case 0:
			Tienda_Maleta.precio0=preNuevo;
		case 1:
			Tienda_Maleta.precio1=preNuevo;
		case 2:
			Tienda_Maleta.precio2=preNuevo;
		case 3:
			Tienda_Maleta.precio3=preNuevo;
		default:
			Tienda_Maleta.precio4=preNuevo;
		}
	}
	// Proceso para los anchos nuevos
	void NuevoAncho() {
		switch (model) {
		case 0:
			Tienda_Maleta.ancho0=ancNuevo;
		case 1:
			Tienda_Maleta.ancho1=ancNuevo;
		case 2:
			Tienda_Maleta.ancho2=ancNuevo;
		case 3:
			Tienda_Maleta.ancho3=ancNuevo;
		default:
			Tienda_Maleta.ancho4=ancNuevo;
		}
	}
	// Proceso para el nuevo alto
	void NuevoAlto() {
		switch (model) {
		case 0:
			Tienda_Maleta.alto0=altNuevo;
		case 1:
			Tienda_Maleta.alto1=altNuevo;
		case 2:
			Tienda_Maleta.alto2=altNuevo;
		case 3:
			Tienda_Maleta.alto3=altNuevo;
		default:
			Tienda_Maleta.alto4=altNuevo;
		}
	}
	// Proceso para el nuevo fondo
	void NuevoFondo() {
		switch (model) {
		case 0:
			Tienda_Maleta.fondo0=fonNuevo;
		case 1:
			Tienda_Maleta.fondo1=fonNuevo;
		case 2:
			Tienda_Maleta.fondo2=fonNuevo;
		case 3:
			Tienda_Maleta.fondo3=fonNuevo;
		default:
			Tienda_Maleta.fondo4=fonNuevo;
		}
	}
	// Proceso de salida
	void MostrarResultados() {
		txtPre.setText(preNuevo + "\n");
		txtAnc.setText(ancNuevo + "\n");
		txtAlt.setText(altNuevo + "\n");
		txtFon.setText(fonNuevo + "\n");
	}
	
	
	public void itemStateChanged(ItemEvent e) {
		if (e.getSource() == cboM) {
			itemStateChangedCboM(e);
		}
	}
	protected void itemStateChangedCboM(ItemEvent e) {
	// Declaracion de variables locales
		double pre, anc, alt, fon;
	
	// Declaracion de procesos
		model = determinarModelo();
		pre = determinarPrecio(model);
		anc = determinarAncho(model);
		alt = determinarAlto(model);
		fon = determinarFondo(model);
		mostrarResultados(pre,anc,alt,fon);
	}
	
	// Inicio de proceso
	// Proceso para selecionar modelo
	public int determinarModelo() {
		return cboM.getSelectedIndex();
	}
	// Proceso para los precios de las maletas
	double determinarPrecio(int model) {
		switch (model) {
		case 0:
			return Tienda_Maleta.precio0;
		case 1:
			return Tienda_Maleta.precio1;
		case 2:
			return Tienda_Maleta.precio2;
		case 3:
			return Tienda_Maleta.precio3;
		default:
			return Tienda_Maleta.precio4;
		}
	}
	// Proceso para el ancho de las maletas
	double determinarAncho(int model) {
		switch (model) {
		case 0:
			return Tienda_Maleta.ancho0;
		case 1:
			return Tienda_Maleta.ancho1;
		case 2:
			return Tienda_Maleta.ancho2;
		case 3:
			return Tienda_Maleta.ancho3;
		default:
			return Tienda_Maleta.ancho4;
		}
	}
	// Proceso para el alto de las maletas
	double determinarAlto(int model) {
		switch (model) {
		case 0:
			return Tienda_Maleta.alto0;
		case 1:
			return Tienda_Maleta.alto1;
		case 2:
			return Tienda_Maleta.alto2;
		case 3:
			return Tienda_Maleta.alto3;
		default:
			return Tienda_Maleta.alto4;
		}
	}
	// Proceso para el fondo de las maletas
	double determinarFondo(int model) {
		switch (model) {
		case 0:
			return Tienda_Maleta.fondo0;
		case 1:
			return Tienda_Maleta.fondo1;
		case 2:
			return Tienda_Maleta.fondo2;
		case 3:
			return Tienda_Maleta.fondo3;
		default:
			return Tienda_Maleta.fondo4;
		}
	}
	// Proceso de salida
	void mostrarResultados(double pre, double anc, double alt, double fon) {
		txtPre.setText(pre + "");
		txtAnc.setText(anc + "");
		txtAlt.setText(alt + "");
		txtFon.setText(fon + "");
	}
}
