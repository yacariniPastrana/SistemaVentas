package Menu;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;
import javax.swing.SwingConstants;

public class GuiLogin extends JFrame implements ActionListener {

	private JPanel contentPane;
	private JLabel txtU;
	private JLabel txtC;
	private JTextField txtUsuario;
	private JPasswordField pswContra;
	private JButton btnEntrar;
	private JButton btnCerrar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GuiLogin frame = new GuiLogin();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public GuiLogin() {
		setFont(new Font("Arial Black", Font.PLAIN, 12));
		setBackground(Color.GREEN);
		setTitle("Login tienda");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(51, 153, 153));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		txtU = new JLabel("Usuario:");
		txtU.setHorizontalAlignment(SwingConstants.CENTER);
		txtU.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		txtU.setBounds(60, 33, 66, 14);
		contentPane.add(txtU);
		
		txtC = new JLabel("Contrase\u00F1a:");
		txtC.setHorizontalAlignment(SwingConstants.CENTER);
		txtC.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		txtC.setBounds(60, 93, 82, 14);
		contentPane.add(txtC);
		
		txtUsuario = new JTextField();
		txtUsuario.setHorizontalAlignment(SwingConstants.CENTER);
		txtUsuario.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		txtUsuario.setBackground(new Color(204, 255, 255));
		txtUsuario.setBounds(152, 30, 86, 20);
		contentPane.add(txtUsuario);
		txtUsuario.setColumns(10);
		
		pswContra = new JPasswordField();
		pswContra.setHorizontalAlignment(SwingConstants.CENTER);
		pswContra.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		pswContra.setBackground(new Color(204, 255, 255));
		pswContra.setBounds(152, 90, 86, 17);
		contentPane.add(pswContra);
		
		btnEntrar = new JButton("Entrar");
		btnEntrar.setForeground(new Color(0, 0, 0));
		btnEntrar.setBackground(new Color(240, 255, 255));
		btnEntrar.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		btnEntrar.addActionListener(this);
		btnEntrar.setBounds(60, 174, 89, 23);
		contentPane.add(btnEntrar);
		
		btnCerrar = new JButton("Cerrar");
		btnCerrar.setBackground(new Color(240, 255, 255));
		btnCerrar.setFont(new Font("Berlin Sans FB", Font.PLAIN, 14));
		btnCerrar.addActionListener(this);
		btnCerrar.setBounds(242, 174, 89, 23);
		contentPane.add(btnCerrar);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCerrar) {
			actionPerformedBtnCerrar(e);
		}
		if (e.getSource() == btnEntrar) {
			actionPerformedBtnEntrar(e);
		}
	}
	protected void actionPerformedBtnEntrar(ActionEvent e) {
		//Declaracion de variables
		String usuario, contra;
		
		//Entrada de datos
		usuario= txtUsuario.getText();
		contra= pswContra.getText();
		
		//Proceso de ingreso 
		//Caso si algun campo este vacio
		if(usuario.isEmpty() || contra.isEmpty()) {
				JOptionPane.showMessageDialog(null, "Algun campos esta vacio");
		}
		
		//Caso para el ingreso exitoso
		else{
			if(usuario.equals("admin") && contra.equals("1234")) {
				JOptionPane.showMessageDialog(null, "Bienvenido");
				Tienda_Maleta menu= new Tienda_Maleta ();
				menu.setExtendedState(MAXIMIZED_BOTH);
				menu.setVisible(true);
				this.dispose();
		}
		
		//Caso de que algun campo este incorrecto
		else{
			JOptionPane.showMessageDialog(null, "El Usuario o Contraseña es incorrecta");
		}
		}
		}
		
		
	protected void actionPerformedBtnCerrar(ActionEvent e) {
		//Proceso para cerrar la ventana
		System.exit(0);
	}
	}
