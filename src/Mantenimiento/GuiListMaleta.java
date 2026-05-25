package Mantenimiento;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Menu.Tienda_Maleta;

import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;

public class GuiListMaleta extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JTextArea txtR;
	private JScrollPane scrollPane;
	private JButton btnCerrar;
	private JButton btnListar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			GuiListMaleta dialog = new GuiListMaleta();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public GuiListMaleta() {
		setTitle("Listado de maletas");
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(51, 153, 153));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 11, 414, 208);
		contentPanel.add(scrollPane);
		
		txtR = new JTextArea();
		txtR.setBackground(new Color(204, 255, 255));
		scrollPane.setViewportView(txtR);
		
		btnCerrar = new JButton("Cerrar");
		btnCerrar.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		btnCerrar.addActionListener(this);
		btnCerrar.setBounds(110, 227, 89, 23);
		contentPanel.add(btnCerrar);
		
		btnListar = new JButton("Listar");
		btnListar.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		btnListar.addActionListener(this);
		btnListar.setBounds(220, 227, 89, 23);
		contentPanel.add(btnListar);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnListar) {
			actionPerformedBtnListar(e);
		}
		if (e.getSource() == btnCerrar) {
			actionPerformedBtnCerrar(e);
		}
	}
	protected void actionPerformedBtnCerrar(ActionEvent e) {
	// Proceso para cerrar ventana
		dispose();
	}
	protected void actionPerformedBtnListar(ActionEvent e) {
	// Mostrar listado de maletas
		txtR.setText("\tLISTADO DE MALETAS" + "\n");
		txtR.append("\n");
		txtR.append("- Modelo:\t\t "+Tienda_Maleta.modelo0+" \n");
		txtR.append("- Precio:\t\tS/."+Tienda_Maleta.precio0+" \n");
		txtR.append("- Ancho:\t\t"+Tienda_Maleta.ancho0+" cm \n");
		txtR.append("- Alto:\t\t"+Tienda_Maleta.alto0+" cm \n");
		txtR.append("- Profundidad:\t\t"+Tienda_Maleta.fondo0+" cm \n");
		txtR.append("\n");
		txtR.append("- Modelo:\t\t "+Tienda_Maleta.modelo1+" \n");
		txtR.append("- Precio:\t\tS/."+Tienda_Maleta.precio1+" \n");
		txtR.append("- Ancho:\t\t"+Tienda_Maleta.ancho1+" cm \n");
		txtR.append("- Alto:\t\t"+Tienda_Maleta.alto1+" cm \n");
		txtR.append("- Profundidad:\t\t"+Tienda_Maleta.fondo1+" cm \n");
		txtR.append("\n");
		txtR.append("- Modelo:\t\t "+Tienda_Maleta.modelo2+" \n");
		txtR.append("- Precio:\t\tS/."+Tienda_Maleta.precio2+" \n");
		txtR.append("- Ancho:\t\t"+Tienda_Maleta.ancho2+" cm \n");
		txtR.append("- Alto:\t\t"+Tienda_Maleta.alto2+" cm \n");
		txtR.append("- Profundidad:\t\t"+Tienda_Maleta.fondo2+" cm \n");
		txtR.append("\n");
		txtR.append("- Modelo:\t\t "+Tienda_Maleta.modelo3+" \n");
		txtR.append("- Precio:\t\tS/."+Tienda_Maleta.precio3+" \n");
		txtR.append("- Ancho:\t\t"+Tienda_Maleta.ancho3+" cm \n");
		txtR.append("- Alto:\t\t"+Tienda_Maleta.alto3+" cm \n");
		txtR.append("- Profundidad:\t\t"+Tienda_Maleta.fondo3+" cm \n");
		txtR.append("\n");
		txtR.append("- Modelo:\t\t "+Tienda_Maleta.modelo4+" \n");
		txtR.append("- Precio:\t\tS/."+Tienda_Maleta.precio4+" \n");
		txtR.append("- Ancho:\t\t"+Tienda_Maleta.ancho4+" cm \n");
		txtR.append("- Alto:\t\t"+Tienda_Maleta.alto4+" cm \n");
		txtR.append("- Profundidad:\t\t"+Tienda_Maleta.fondo4+" cm \n");
		txtR.append("\n");
	}
}
