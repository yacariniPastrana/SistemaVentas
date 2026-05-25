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
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.Color;

public class GuiConsMaleta extends JDialog implements ItemListener, ActionListener {
	
	private final JPanel contentPanel = new JPanel();
	private JLabel txtModelo;
	private JLabel txtPrecio;
	private JLabel txtAncho;
	private JLabel txtAlto;
	private JLabel txtFondo;
	private JComboBox comboBox;
	private JComboBox cboM;
	private JButton btnCerrar;
	private JTextField txtPre;
	private JTextField txtAnc;
	private JTextField txtAlt;
	private JTextField txtFon;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			GuiConsMaleta dialog = new GuiConsMaleta();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public GuiConsMaleta() {
		setTitle("Consultar maleta");
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(51, 153, 153));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		txtModelo = new JLabel("Modelo");
		txtModelo.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		txtModelo.setBounds(10, 32, 85, 14);
		contentPanel.add(txtModelo);
		
		txtPrecio = new JLabel("Precio (S/)");
		txtPrecio.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		txtPrecio.setBounds(10, 81, 85, 14);
		contentPanel.add(txtPrecio);
		
		txtAncho = new JLabel("Ancho (cm)");
		txtAncho.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		txtAncho.setBounds(10, 129, 85, 14);
		contentPanel.add(txtAncho);
		
		txtAlto = new JLabel("Alto (cm)");
		txtAlto.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		txtAlto.setBounds(10, 177, 85, 14);
		contentPanel.add(txtAlto);
		
		txtFondo = new JLabel("Fondo (cm)");
		txtFondo.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		txtFondo.setBounds(10, 225, 85, 14);
		contentPanel.add(txtFondo);
		
		cboM = new JComboBox();
		cboM.setBackground(new Color(204, 255, 255));
		cboM.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		cboM.addItemListener(this);
		cboM.setModel(new DefaultComboBoxModel(new String[] {"Aviator", "Century", "Benneton", "Lucas", "Samsonite"}));
		cboM.setBounds(105, 28, 201, 22);
		contentPanel.add(cboM);
		
		btnCerrar = new JButton("Cerrar");
		btnCerrar.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		btnCerrar.addActionListener(this);
		btnCerrar.setBounds(316, 28, 89, 23);
		contentPanel.add(btnCerrar);
		
		txtPre = new JTextField();
		txtPre.setBackground(new Color(204, 255, 255));
		txtPre.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		txtPre.setEditable(false);
		txtPre.setBounds(105, 78, 201, 20);
		contentPanel.add(txtPre);
		txtPre.setColumns(10);
		
		txtAnc = new JTextField();
		txtAnc.setBackground(new Color(204, 255, 255));
		txtAnc.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		txtAnc.setEditable(false);
		txtAnc.setBounds(105, 126, 201, 20);
		contentPanel.add(txtAnc);
		txtAnc.setColumns(10);
		
		txtAlt = new JTextField();
		txtAlt.setBackground(new Color(204, 255, 255));
		txtAlt.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		txtAlt.setEditable(false);
		txtAlt.setBounds(105, 174, 201, 20);
		contentPanel.add(txtAlt);
		txtAlt.setColumns(10);
		
		txtFon = new JTextField();
		txtFon.setBackground(new Color(204, 255, 255));
		txtFon.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		txtFon.setEditable(false);
		txtFon.setBounds(105, 222, 201, 20);
		contentPanel.add(txtFon);
		txtFon.setColumns(10);
		
		comboBox = new JComboBox();
		comboBox.setBounds(105, 28, 201, 23);
		contentPanel.add(comboBox);
		
	// Proceso para mostrar los valores
		cboM.setToolTipText(Tienda_Maleta.modelo0);
		txtPre.setText(""+Tienda_Maleta.precio0);
		txtAnc.setText(""+Tienda_Maleta.ancho0);
		txtAlt.setText(""+Tienda_Maleta.alto0);
		txtFon.setText(""+Tienda_Maleta.fondo0);
	}
	
	
	public void itemStateChanged(ItemEvent e) {
		if (e.getSource() == cboM) {
			itemStateChangedCboM(e);
		}
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCerrar) {
			actionPerformedBtnCerrar(e);
		}
	}
	protected void actionPerformedBtnCerrar(ActionEvent e) {
	// Proceso de cerrar ventana
		dispose();
	}
	protected void itemStateChangedCboM(ItemEvent e) {
	// Declaracion de variables
		int model;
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
	int determinarModelo() {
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
		txtPre.setText(pre +"");
		txtAnc.setText(anc +"");
		txtAlt.setText(alt +"");
		txtFon.setText(fon +"");
	}
}

