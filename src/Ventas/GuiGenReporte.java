package Ventas;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Menu.Tienda_Maleta;

import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextArea;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.Color;

public class GuiGenReporte extends JDialog implements ActionListener {
	// Variables globales
	int opciones, cant_model_sup_opt=0, cant_model_no_sup_opt=0, cant_model_igu_opt=0;
	double precioMenor=0, precioMayor=0, promedio=0;
	

	private final JPanel contentPanel = new JPanel();
	private JLabel txtReporte;
	private JButton btnCerrar;
	private JComboBox cboR;
	private JTextArea txtR;
	private JScrollPane scrollPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			GuiGenReporte dialog = new GuiGenReporte();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public GuiGenReporte() {
		setTitle("Generar reportes");
		setBounds(100, 100, 529, 339);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(51, 153, 153));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		txtReporte = new JLabel("Tipo de reporte");
		txtReporte.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		txtReporte.setBounds(10, 11, 115, 14);
		contentPanel.add(txtReporte);
		
		btnCerrar = new JButton("Cerrar");
		btnCerrar.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		btnCerrar.addActionListener(this);
		btnCerrar.setBounds(414, 7, 89, 23);
		contentPanel.add(btnCerrar);
		
		cboR = new JComboBox();
		cboR.setBackground(new Color(204, 255, 255));
		cboR.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		cboR.addActionListener(this);
		cboR.setModel(new DefaultComboBoxModel(new String[] {"Ventas por modelo", "Raz\u00F3n de precios en relaci\u00F3n al precio mayor", "Estad\u00EDsticas sobre la cantidad optima", "Estad\u00EDsticas sobre el precio"}));
		cboR.setBounds(121, 7, 283, 23);
		contentPanel.add(cboR);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 36, 493, 253);
		contentPanel.add(scrollPane);
		
		txtR = new JTextArea();
		txtR.setBackground(new Color(204, 255, 255));
		scrollPane.setViewportView(txtR);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == cboR) {
			actionPerformedCboR(e);
		}
		if (e.getSource() == btnCerrar) {
			actionPerformedBtnCerrar(e);
		}
	}
	protected void actionPerformedBtnCerrar(ActionEvent e) {
	// Proceso para cerrar ventana
		dispose();
	}
	protected void actionPerformedCboR(ActionEvent e) {
		
		
	// Declaracion de procesos
		ingresarDatos();
		obtenerPromedio();
		precioMenor();
		precioMayor();
		relacionPrecioRazon();
		superiorCantidadOptima();
		inferiorCantidadOptima();
		igualCantidadOptima();
		mostrarResultados();
	}
	// Proceso para elegir las opciones
	void ingresarDatos() {
		opciones=cboR.getSelectedIndex();
	}
	// Proceso para el promedio
	void obtenerPromedio() {
		promedio = (Tienda_Maleta.precio0+Tienda_Maleta.precio1+Tienda_Maleta.precio2+Tienda_Maleta.precio3+Tienda_Maleta.precio4)/5;
	}
	// Proceso para obtener el precio menor
	void precioMenor() {
		if (Tienda_Maleta.precio0<=Tienda_Maleta.precio1 && Tienda_Maleta.precio0<=Tienda_Maleta.precio2 && Tienda_Maleta.precio0<=Tienda_Maleta.precio3 && Tienda_Maleta.precio0<=Tienda_Maleta.precio4)
		precioMenor= Tienda_Maleta.precio0;
		else if (Tienda_Maleta.precio1<=Tienda_Maleta.precio0 && Tienda_Maleta.precio1<=Tienda_Maleta.precio2 && Tienda_Maleta.precio1<=Tienda_Maleta.precio3 && Tienda_Maleta.precio1<=Tienda_Maleta.precio4)
		precioMenor= Tienda_Maleta.precio1;
		else if (Tienda_Maleta.precio2<=Tienda_Maleta.precio0 && Tienda_Maleta.precio2<=Tienda_Maleta.precio1 && Tienda_Maleta.precio2<=Tienda_Maleta.precio3 && Tienda_Maleta.precio2<=Tienda_Maleta.precio4)
		precioMenor= Tienda_Maleta.precio2;
		else if (Tienda_Maleta.precio3<=Tienda_Maleta.precio0 && Tienda_Maleta.precio3<=Tienda_Maleta.precio1 && Tienda_Maleta.precio3<=Tienda_Maleta.precio2 && Tienda_Maleta.precio3<=Tienda_Maleta.precio4)
		precioMenor= Tienda_Maleta.precio3;
		else 
		precioMenor= Tienda_Maleta.precio4;
	}
	// Proceso para obtener el precio mayor
	void precioMayor() {
		if (Tienda_Maleta.precio0>=Tienda_Maleta.precio1 && Tienda_Maleta.precio0>=Tienda_Maleta.precio2 && Tienda_Maleta.precio0>=Tienda_Maleta.precio3 && Tienda_Maleta.precio0>=Tienda_Maleta.precio4)
		precioMayor= Tienda_Maleta.precio0;
		else if (Tienda_Maleta.precio1>=Tienda_Maleta.precio0 && Tienda_Maleta.precio1>=Tienda_Maleta.precio2 && Tienda_Maleta.precio1>=Tienda_Maleta.precio3 && Tienda_Maleta.precio1>=Tienda_Maleta.precio4)
		precioMayor= Tienda_Maleta.precio1;
		else if (Tienda_Maleta.precio2>=Tienda_Maleta.precio0 && Tienda_Maleta.precio2>=Tienda_Maleta.precio1 && Tienda_Maleta.precio2>=Tienda_Maleta.precio3 && Tienda_Maleta.precio2>=Tienda_Maleta.precio4)
		precioMayor= Tienda_Maleta.precio2;
		else if (Tienda_Maleta.precio3>=Tienda_Maleta.precio0 && Tienda_Maleta.precio3>=Tienda_Maleta.precio1 && Tienda_Maleta.precio3>=Tienda_Maleta.precio2 && Tienda_Maleta.precio3>=Tienda_Maleta.precio4)
		precioMayor= Tienda_Maleta.precio3;
		else 
		precioMayor= Tienda_Maleta.precio4;
	}
	// Proceso para obtener el precio razon al mayor
	void relacionPrecioRazon() {
		Tienda_Maleta.preRaz0=Tienda_Maleta.precio0/precioMayor;
		Tienda_Maleta.preRaz1=Tienda_Maleta.precio1/precioMayor;
		Tienda_Maleta.preRaz2=Tienda_Maleta.precio2/precioMayor;
		Tienda_Maleta.preRaz3=Tienda_Maleta.precio3/precioMayor;
		Tienda_Maleta.preRaz4=Tienda_Maleta.precio4/precioMayor;
	}
	// Proceso para los que superan la cantidad optima
	void superiorCantidadOptima() {
		while (Tienda_Maleta.cantidadOptima<Tienda_Maleta.cantUni0 && cant_model_sup_opt<5) {
			cant_model_sup_opt++;
		}
		while (Tienda_Maleta.cantidadOptima<Tienda_Maleta.cantUni1 && cant_model_sup_opt<5) {
			cant_model_sup_opt++;
		}
		while (Tienda_Maleta.cantidadOptima<Tienda_Maleta.cantUni2 && cant_model_sup_opt<5) {
			cant_model_sup_opt++;
		}
		while (Tienda_Maleta.cantidadOptima<Tienda_Maleta.cantUni3 && cant_model_sup_opt<5) {
			cant_model_sup_opt++;
		}
		while (Tienda_Maleta.cantidadOptima<Tienda_Maleta.cantUni4 && cant_model_sup_opt<5) {
			cant_model_sup_opt++;
		}
}
	// Proceso para los que no superan la cantidad optima
	void inferiorCantidadOptima() {
		while (Tienda_Maleta.cantidadOptima>Tienda_Maleta.cantUni0 && cant_model_no_sup_opt<5) {
			cant_model_no_sup_opt++;
		}
		while (Tienda_Maleta.cantidadOptima>Tienda_Maleta.cantUni1 && cant_model_no_sup_opt<5) {
			cant_model_no_sup_opt++;
		}
		while (Tienda_Maleta.cantidadOptima>Tienda_Maleta.cantUni2 && cant_model_no_sup_opt<5) {
			cant_model_no_sup_opt++;
		}
		while (Tienda_Maleta.cantidadOptima>Tienda_Maleta.cantUni3 && cant_model_no_sup_opt<5) {
			cant_model_no_sup_opt++;
		}
		while (Tienda_Maleta.cantidadOptima>Tienda_Maleta.cantUni4 && cant_model_no_sup_opt<5) {
			cant_model_no_sup_opt++;
		}
	}
	// Proceso para los que igualan a la cantidad optima
	void igualCantidadOptima() {
		while (Tienda_Maleta.cantidadOptima==Tienda_Maleta.cantUni0 && cant_model_igu_opt<5) {
			cant_model_igu_opt++;
		}
		while (Tienda_Maleta.cantidadOptima==Tienda_Maleta.cantUni1 && cant_model_igu_opt<5) {
			cant_model_igu_opt++;
		}
		while (Tienda_Maleta.cantidadOptima==Tienda_Maleta.cantUni2 && cant_model_igu_opt<5) {
			cant_model_igu_opt++;
		}
		while (Tienda_Maleta.cantidadOptima==Tienda_Maleta.cantUni3 && cant_model_igu_opt<5) {
			cant_model_igu_opt++;
		}
		while (Tienda_Maleta.cantidadOptima==Tienda_Maleta.cantUni4 && cant_model_igu_opt<5) {
			cant_model_igu_opt++;
		}
	}
	// Proceso para mostrar el resultado de cada opcion
	void mostrarResultados() {
	// Opcion ventas por cada modelo
		switch (opciones) {
		case 0:
			txtR.setText("\t\tVENTAS POR MODELO" + "\n");
			imprimir("");
			imprimir("Modelo\t\t\t:   "+Tienda_Maleta.modelo0);
			imprimir("Cantidad de ventas\t\t:   "+Tienda_Maleta.cantVen0);
			imprimir("Cantidad de unidades vendidas\t\t:   "+Tienda_Maleta.cantUni0);
			imprimir("Importe Total vendido\t\t:   S/."+String.format("%.2f",GuiVende.importeCompra0).replace(",","."));
			imprimir("Aporte a la cuota diaria\t\t:   "+String.format("%.2f",GuiVende.porcContri0).replace(",",".")+"%");
			imprimir("");
			imprimir("Modelo\t\t\t:   "+Tienda_Maleta.modelo1);
			imprimir("Cantidad de ventas\t\t:   "+Tienda_Maleta.cantVen1);
			imprimir("Cantidad de unidades vendidas\t\t:   "+Tienda_Maleta.cantUni1);
			imprimir("Importe Total vendido\t\t:   S/."+String.format("%.2f",GuiVende.importeCompra1).replace(",","."));
			imprimir("Aporte a la cuota diaria\t\t:   "+String.format("%.2f",GuiVende.porcContri1).replace(",",".")+"%");
			imprimir("");
			imprimir("Modelo\t\t\t:   "+Tienda_Maleta.modelo2);
			imprimir("Cantidad de ventas\t\t:   "+Tienda_Maleta.cantVen2);
			imprimir("Cantidad de unidades vendidas\t\t:   "+Tienda_Maleta.cantUni2);
			imprimir("Importe Total vendido\t\t:   S/."+String.format("%.2f",GuiVende.importeCompra2).replace(",","."));
			imprimir("Aporte a la cuota diaria\t\t:   "+String.format("%.2f",GuiVende.porcContri2).replace(",",".")+"%");
			imprimir("");
			imprimir("Modelo\t\t\t:   "+Tienda_Maleta.modelo3);
			imprimir("Cantidad de ventas\t\t:   "+Tienda_Maleta.cantVen3);
			imprimir("Cantidad de unidades vendidas\t\t:   "+Tienda_Maleta.cantUni3);
			imprimir("Importe Total vendido\t\t:   S/."+String.format("%.2f",GuiVende.importeCompra3).replace(",","."));
			imprimir("Aporte a la cuota diaria\t\t:   "+String.format("%.2f",GuiVende.porcContri3).replace(",",".")+"%");
			imprimir("");
			imprimir("Modelo\t\t\t:   "+Tienda_Maleta.modelo4);
			imprimir("Cantidad de ventas\t\t:   "+Tienda_Maleta.cantVen4);
			imprimir("Cantidad de unidades vendidas\t\t:   "+Tienda_Maleta.cantUni4);
			imprimir("Importe Total vendido\t\t:   S/."+String.format("%.2f",GuiVende.importeCompra4).replace(",","."));
			imprimir("Aporte a la cuota diaria\t\t:   "+String.format("%.2f",GuiVende.porcContri4).replace(",",".")+"%");
		break;
		// Opcion la razon del precio en relacion al precio mayor
		case 1: 
			txtR.setText("\tRAZÓN DE PRECIOS EN RELACIÓN AL PRECIO MAYOR"+"\n");
			imprimir("");
			imprimir("Modelo\t\t\t:   "+Tienda_Maleta.modelo0);
			imprimir("Precio\t\t\t:   S/."+Tienda_Maleta.precio0);
			imprimir("Razón\t\t\t:   "+String.format("%.2f",Tienda_Maleta.preRaz0).replace(",","."));
			imprimir("");
			imprimir("Modelo\t\t\t:   "+Tienda_Maleta.modelo1);
			imprimir("Precio\t\t\t:   S/."+Tienda_Maleta.precio1);
			imprimir("Razón\t\t\t:   "+String.format("%.2f",Tienda_Maleta.preRaz1).replace(",","."));
			imprimir("");
			imprimir("Modelo\t\t\t:   "+Tienda_Maleta.modelo2);
			imprimir("Precio\t\t\t:   S/."+Tienda_Maleta.precio2);
			imprimir("Razón\t\t\t:   "+String.format("%.2f",Tienda_Maleta.preRaz2).replace(",","."));
			imprimir("");
			imprimir("Modelo\t\t\t:   "+Tienda_Maleta.modelo3);
			imprimir("Precio\t\t\t:   S/."+Tienda_Maleta.precio3);
			imprimir("Razón\t\t\t:   "+String.format("%.2f",Tienda_Maleta.preRaz3).replace(",","."));
			imprimir("");
			imprimir("Modelo\t\t\t:   "+Tienda_Maleta.modelo4);
			imprimir("Precio\t\t\t:   S/."+Tienda_Maleta.precio4);
			imprimir("Razón\t\t\t:   "+String.format("%.2f",Tienda_Maleta.preRaz4).replace(",","."));
		break;
		// Opcion de las estadisticas de ventas por la cantidad optima
		case 2: 
			txtR.setText("\tESTADÍSTICA SOBRE LA CANTIDAD ÓPTIMA"+"\n");
			imprimir("");
			imprimir("Cantidad de modelos que superaron la cantidad óptima\t:   "+cant_model_sup_opt);
			imprimir("Cantidad de modelos que no superaron la cantidad óptima\t:   "+cant_model_no_sup_opt);
			imprimir("Cantidad de modelos que igualaron la cantidad óptima\t:   "+cant_model_igu_opt);
		break;
		// Opcion de las estadisticas del precio
		default:
			txtR.setText("\tESTADÍSTICA SOBRE EL PRECIO"+"\n");
			imprimir("");
			imprimir("Precio promedio\t\t:   S/."+promedio);
			imprimir("Precio mayor\t\t\t:   S/."+precioMayor);
			imprimir("Precio menor\t\t\t:   S/."+precioMenor);
		}
	}
		// Proceso para imprimir
	void imprimir(String s) {
		txtR.append(s+"\n");
	}
}
