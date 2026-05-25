package Ventas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Menu.Tienda_Maleta;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import java.awt.Font;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class GuiVende extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JLabel txtModelo;
	private JLabel txtPrecio;
	private JLabel txtCantidad;
	private JComboBox cboM;
	private JTextField txtPre;
	private JTextField txtCant;
	private JButton btnVender;
	private JButton btnCerrar;
	private DefaultTableModel modelo;
	
	// Declaracion de variables globales
	static double  montoPrecio,totalVendido,cuotaDiaria,importeCompra0=0,importeCompra1=0,importeCompra2=0,
			importeCompra3=0,importeCompra4=0,descuento0=0,descuento1=0,descuento2=0,descuento3=0,descuento4=0,
			importePago0,importePago1,importePago2,importePago3, importePago4, porcContri0, 
			porcContri1, porcContri2, porcContri3,porcContri4;
	int		model,cant,cantidadVendida=0, obsequio;
	String	nomModelo,tipoObs;
	double	descuento,impo,desc,impa,numero,importeTotalCompra=0,importeTotalDescuento=0,importeTotalPago=0;
	private JScrollPane scrollPane;
	private JTable table;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			GuiVende dialog = new GuiVende();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public GuiVende() {
		setTitle("Vender");
		setBounds(100, 100, 660, 478);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(51, 153, 153));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		txtModelo = new JLabel("Modelo");
		txtModelo.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		txtModelo.setBounds(73, 11, 67, 14);
		contentPanel.add(txtModelo);
		
		txtPrecio = new JLabel("Precio (S/.)");
		txtPrecio.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		txtPrecio.setBounds(73, 36, 73, 14);
		contentPanel.add(txtPrecio);
		
		txtCantidad = new JLabel("Cantidad");
		txtCantidad.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		txtCantidad.setBounds(73, 61, 73, 14);
		contentPanel.add(txtCantidad);
		
		cboM = new JComboBox();
		cboM.setBackground(new Color(204, 255, 255));
		cboM.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		cboM.addActionListener(this);
		cboM.setModel(new DefaultComboBoxModel(new String[] {"Aviator", "Century", "Benneton", "Lucas", "Samsonite"}));
		cboM.setBounds(236, 7, 209, 23);
		contentPanel.add(cboM);
		
		txtPre = new JTextField();
		txtPre.setBackground(new Color(204, 255, 255));
		txtPre.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		txtPre.setEditable(false);
		txtPre.setBounds(236, 33, 209, 20);
		contentPanel.add(txtPre);
		txtPre.setColumns(10);
		
		txtCant = new JTextField();
		txtCant.setBackground(new Color(204, 255, 255));
		txtCant.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		txtCant.setBounds(236, 58, 209, 20);
		contentPanel.add(txtCant);
		txtCant.setColumns(10);
		
		btnVender = new JButton("Vender");
		btnVender.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		btnVender.addActionListener(this);
		btnVender.setBounds(509, 7, 89, 23);
		contentPanel.add(btnVender);
		
		btnCerrar = new JButton("Cerrar");
		btnCerrar.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		btnCerrar.addActionListener(this);
		btnCerrar.setBounds(509, 57, 89, 23);
		contentPanel.add(btnCerrar);
		
		cboM.setToolTipText(Tienda_Maleta.modelo0);
		txtPre.setText(""+Tienda_Maleta.precio0);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 86, 624, 342);
		contentPanel.add(scrollPane);
		
		table = new JTable();
		table.setFillsViewportHeight(true);
		scrollPane.setViewportView(table);
		modelo = new DefaultTableModel();
		table.setModel(modelo);
		modelo.addColumn("Modelo");         
		modelo.addColumn("Precio");         
		modelo.addColumn("Cantidad");         
		modelo.addColumn("Imp. de compra");         
		modelo.addColumn("Imp. de descuento");
		modelo.addColumn("Imp. de pago");
		modelo.addColumn("Tipo de obs.");
		modelo.addColumn("Cantidad de obs."); 
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == cboM) {
			actionPerformedCboM(e);
		}
		if (e.getSource() == btnVender) {
			actionPerformedBtnVender(e);
		}
		if (e.getSource() == btnCerrar) {
			actionPerformedBtnCerrar(e);
		}
	}
	protected void actionPerformedBtnCerrar(ActionEvent e) {
	// Proceso para cerrar ventana
		dispose();
	}
	protected void actionPerformedBtnVender(ActionEvent e) {
	// Declaracion de procesos
		ingresarDatos();
		mostrarNombreModelo();
		mostrarPrecio();
		importeCompra();
		importeDescuento();
		importePagar();
		calcularImporteCompraModelo();
		calculoDescuentoModelo();
		calcularImportePagoModelo();
		TipoObsequio();
		Obsequio();
		CalculoImporteTotalCompra();
		CalculoImporteTotalDescuento();
		CalculoImporteTotalPago();
		CalculoCuotaDiaria();
		CalculoGeneralVendido();
		TotalAcumuladoVendido();
		VentasporModelo();
		CalculoPorcentajeContribucion();
		mostrarResultados();
	}
	// Proceso de entrada de datos
	void ingresarDatos() {
		model=cboM.getSelectedIndex();
		cant=Integer.parseInt(txtCant.getText());
	}
	// Proceso para los modelos
	void mostrarNombreModelo() {
		switch (model) {
		case 0:
			nomModelo= Tienda_Maleta.modelo0;
			break;
		case 1:
			nomModelo= Tienda_Maleta.modelo1;
			break;
		case 2:
			nomModelo= Tienda_Maleta.modelo2;
			break;
		case 3:
			nomModelo= Tienda_Maleta.modelo3;
			break;
		default:
			nomModelo= Tienda_Maleta.modelo4;
		}
		}
	// Proceso para los precios
	void mostrarPrecio() {
			switch (model) {
			case 0:
				montoPrecio= Tienda_Maleta.precio0;
				break;
			case 1:
				montoPrecio= Tienda_Maleta.precio1;
				break;
			case 2:
				montoPrecio= Tienda_Maleta.precio2;
				break;
			case 3:
				montoPrecio= Tienda_Maleta.precio3;
				break;
			default:
				montoPrecio= Tienda_Maleta.precio4;
		}
	}
	// Proceso para Importe de compra
	void importeCompra() {
		switch (model) {
		case 0:
			impo= Tienda_Maleta.precio0*cant;
			break;
		case 1:
			impo= Tienda_Maleta.precio1*cant;
			break;
		case 2:
			impo= Tienda_Maleta.precio2*cant;
			break;
		case 3:
			impo= Tienda_Maleta.precio3*cant;
			break;
		default:
			impo= Tienda_Maleta.precio4*cant;
	}
	}
	//Proceso para el descuento
	void importeDescuento() {
		if (model==0) {
			if (cant>=1 && cant<=5)	
				desc= impo*(Tienda_Maleta.porcentaje1/100);
			else if (cant>=6 && cant<=10)
				desc= impo*(Tienda_Maleta.porcentaje2/100);
			else if (cant>=11 && cant<=15)
				desc= impo*(Tienda_Maleta.porcentaje3/100);
			else 
				desc= impo*(Tienda_Maleta.porcentaje4/100);
		}
			if (model==1) {
				if (cant>=1 && cant<=5)	
					desc= impo*(Tienda_Maleta.porcentaje1/100);
				else if (cant>=6 && cant<=10)
					desc= impo*(Tienda_Maleta.porcentaje2/100);
				else if (cant>=11 && cant<=15)
					desc= impo*(Tienda_Maleta.porcentaje3/100);
				else 
					desc= impo*(Tienda_Maleta.porcentaje4/100);
			}
			if (model==2) {
				if (cant>=1 && cant<=5)	
					desc= impo*(Tienda_Maleta.porcentaje1/100);
				else if (cant>=6 && cant<=10)
					desc= impo*(Tienda_Maleta.porcentaje2/100);
				else if (cant>=11 && cant<=15)
					desc= impo*(Tienda_Maleta.porcentaje3/100);
				else 
					desc= impo*(Tienda_Maleta.porcentaje4/100);
			}
			if (model==3) {
				if (cant>=1 && cant<=5)	
					desc= impo*(Tienda_Maleta.porcentaje1/100);
				else if (cant>=6 && cant<=10)
					desc= impo*(Tienda_Maleta.porcentaje2/100);
				else if (cant>=11 && cant<=15)
					desc= impo*(Tienda_Maleta.porcentaje3/100);
				else 
					desc= impo*(Tienda_Maleta.porcentaje4/100);
			}
			if (model==4) {
				if (cant>=1 && cant<=5)	
					desc= impo*(Tienda_Maleta.porcentaje1/100);
				else if (cant>=6 && cant<=10)
					desc= impo*(Tienda_Maleta.porcentaje2/100);
				else if (cant>=11 && cant<=15)
					desc= impo*(Tienda_Maleta.porcentaje3/100);
				else 
					desc= impo*(Tienda_Maleta.porcentaje4/100);
			}
	}
	//Proceso para el importe a pagar
	void importePagar() {
		switch (model) {
		case 0:
			impa= impo-desc;
			break;
		case 1:
			impa= impo-desc;
			break;
		case 2:
			impa= impo-desc;
			break;
		case 3:
			impa= impo-desc;
			break;
		default:
			impa= impo-desc;
	}
	}
	//Proceso para calcular el importe de compras por Modelo
	void calcularImporteCompraModelo() {
			switch (model) {
			case 0:
				importeCompra0= Tienda_Maleta.precio0*cant;
				break;
			case 1:
				importeCompra1= Tienda_Maleta.precio1*cant;
				break;
			case 2:
				importeCompra2= Tienda_Maleta.precio2*cant;
				break;
			case 3:
				importeCompra3= Tienda_Maleta.precio3*cant;
				break;
			default:
				importeCompra4= Tienda_Maleta.precio4*cant;
		}
	}
	// Proceso para los descuentos por Modelo
	void calculoDescuentoModelo() {
			if (model==0) {
			if (cant>=1 && cant<=5)	
				descuento0= importeCompra0*(Tienda_Maleta.porcentaje1/100);
			else if (cant>=6 && cant<=10)
				descuento0= importeCompra0*(Tienda_Maleta.porcentaje2/100);
			else if (cant>=11 && cant<=15)
				descuento0= importeCompra0*(Tienda_Maleta.porcentaje3/100);
			else 
				descuento0= importeCompra0*(Tienda_Maleta.porcentaje4/100);
		}
			if (model==1) {
				if (cant>=1 && cant<=5)	
					descuento1= importeCompra1*(Tienda_Maleta.porcentaje1/100);
				else if (cant>=6 && cant<=10)
					descuento1= importeCompra1*(Tienda_Maleta.porcentaje2/100);
				else if (cant>=11 && cant<=15)
					descuento1= importeCompra1*(Tienda_Maleta.porcentaje3/100);
				else 
					descuento1= importeCompra1*(Tienda_Maleta.porcentaje4/100);
			}
			if (model==2) {
				if (cant>=1 && cant<=5)	
					descuento2= importeCompra2*(Tienda_Maleta.porcentaje1/100);
				else if (cant>=6 && cant<=10)
					descuento2= importeCompra2*(Tienda_Maleta.porcentaje2/100);
				else if (cant>=11 && cant<=15)
					descuento2= importeCompra2*(Tienda_Maleta.porcentaje3/100);
				else 
					descuento2= importeCompra2*(Tienda_Maleta.porcentaje4/100);
			}
			if (model==3) {
				if (cant>=1 && cant<=5)	
					descuento3= importeCompra3*(Tienda_Maleta.porcentaje1/100);
				else if (cant>=6 && cant<=10)
					descuento3= importeCompra3*(Tienda_Maleta.porcentaje2/100);
				else if (cant>=11 && cant<=15)
					descuento3= importeCompra3*(Tienda_Maleta.porcentaje3/100);
				else 
					descuento3= importeCompra3*(Tienda_Maleta.porcentaje4/100);
			}
			if (model==4) {
				if (cant>=1 && cant<=5)	
					descuento4= importeCompra4*(Tienda_Maleta.porcentaje1/100);
				else if (cant>=6 && cant<=10)
					descuento4= importeCompra4*(Tienda_Maleta.porcentaje2/100);
				else if (cant>=11 && cant<=15)
					descuento4= importeCompra4*(Tienda_Maleta.porcentaje3/100);
				else 
					descuento4= importeCompra4*(Tienda_Maleta.porcentaje4/100);
			}
	}
	// Proceso para el importe a pagar por Modelo
	void calcularImportePagoModelo() {
			switch (model) {
			case 0:
				importePago0= importeCompra0-descuento0;
				break;
			case 1:
				importePago1= importeCompra1-descuento1;
				break;
			case 2:
				importePago2= importeCompra2-descuento2;
				break;
			case 3:
				importePago3= importeCompra3-descuento3;
				break;
			default:
				importePago4= importeCompra4-descuento4;
		}
	}
	// Proceso para el tipo de obsequio
	void TipoObsequio() {
		tipoObs= Tienda_Maleta.tipoObsequio;
	}
	// Proceso para la cantidad de obsequios
	void Obsequio() {
		if (cant>=1 && cant<=5)
			obsequio= Tienda_Maleta.obsequioCantidad1*cant;
		else if (cant>=6 && cant<=10)
			obsequio= Tienda_Maleta.obsequioCantidad2*cant;
		else
			obsequio= Tienda_Maleta.obsequioCantidad3*cant;
	}
	// Proceso para calcular el importe total de compras
	void CalculoImporteTotalCompra() {
		importeTotalCompra= importeCompra0+importeCompra1+importeCompra2+importeCompra3+importeCompra4;
	}
	// Proceso para calcular el descuento total
	void CalculoImporteTotalDescuento() {
		importeTotalDescuento= descuento0+descuento1+descuento2+descuento3+descuento4;
	}
	// Proceso para calcular el importe de pago total
	void CalculoImporteTotalPago() {
		importeTotalPago= importePago0+importePago1+importePago2+importePago3+importePago4;
	}
	// Proceso para calcular la cuota diaria
	void CalculoCuotaDiaria() {
		cuotaDiaria= importeTotalPago/Tienda_Maleta.cuotaDiaria*100;
	}
	// Proceso para calcular las ventas realizadas
	void CalculoGeneralVendido() {
		cantidadVendida++;
	}
	// Proceso para calcular el total de ventas
	void TotalAcumuladoVendido() {
		totalVendido+=importeTotalPago;
	}
	// Proceso para calcular las venta unitaria y cantidad de ventas
	void VentasporModelo() {
		switch (model) {
		case 0:
			Tienda_Maleta.impTota0 +=importePago0;
			Tienda_Maleta.cantUni0 +=cant;
			Tienda_Maleta.cantVen0++;
			break;
	
		case 1:
			Tienda_Maleta.impTota1 +=importePago1;
			Tienda_Maleta.cantUni1 +=cant;
			Tienda_Maleta.cantVen1++;
			break;
		case 2:
			Tienda_Maleta.impTota2 +=importePago1;
			Tienda_Maleta.cantUni2 +=cant;
			Tienda_Maleta.cantVen2++;
			break;
		case 3:
			Tienda_Maleta.impTota3 +=importePago3;
			Tienda_Maleta.cantUni3 +=cant;
			Tienda_Maleta.cantVen3++;
			break;
		case 4:
			Tienda_Maleta.impTota4 +=importePago4;
			Tienda_Maleta.cantUni4 +=cant;
			Tienda_Maleta.cantVen4++;
			break;
		}
	}
	// Proceso para calcular el porcentaje del cumplimiento de ventas
	void CalculoPorcentajeContribucion() {
		if (model==0)
			porcContri0= importePago0/Tienda_Maleta.cuotaDiaria*100;
		else if (model==1)
			porcContri1= importePago1/Tienda_Maleta.cuotaDiaria*100;
		else if (model==2)
			porcContri2= importePago2/Tienda_Maleta.cuotaDiaria*100;
		else if (model==3)
			porcContri3= importePago3/Tienda_Maleta.cuotaDiaria*100;
		else if (model==4)
			porcContri4= importePago4/Tienda_Maleta.cuotaDiaria*100;
		}
	// Proceso para la salida de resultados
	void mostrarResultados() {
 
		 modelo.addRow(new Object[] { nomModelo, montoPrecio, cant, impo, desc, impa, tipoObs, obsequio});
		 
		
	// Proceso para ventana emergente
	if (cantidadVendida==5) 
		JOptionPane.showMessageDialog(null,"Venta Nro."+cantidadVendida+"\n Importetotal general acumulado:S/."+String.format("%.2f",totalVendido).replace(",",".")+"\n Porcentaje de la cuotadiaria : " + String.format("%.2f",cuotaDiaria).replace(",",".")+"%","Avance de ventas", JOptionPane.INFORMATION_MESSAGE);
	}
	
	protected void actionPerformedCboM(ActionEvent e) {
	// Proceso para mostrar el precio por modelo
		ingresoDatos();
		mostrarValor();
		mostrarResultado();
	}
	// Proceso de ingreso de datos
	void ingresoDatos() {
		model=cboM.getSelectedIndex();
		numero=Double.parseDouble(txtPre.getText());
		 }
	// Proceso de datos de precio
	void mostrarValor() {

		if (model==0)
			numero=Tienda_Maleta.precio0;
		else if (model==1)
			numero=Tienda_Maleta.precio1;
		else if (model==2)
			numero=Tienda_Maleta.precio2;
		else if (model==3)
			numero=Tienda_Maleta.precio3;
		else
			numero=Tienda_Maleta.precio4;
	}
	// Proceso para mostrar datos
	void mostrarResultado() {
		txtPre.setText(numero+"\n");
	}
	}

