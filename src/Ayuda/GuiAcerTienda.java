package Ayuda;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import com.jgoodies.forms.factories.DefaultComponentFactory;
import java.awt.Component;
import javax.swing.Box;
import java.awt.Font;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;

public class GuiAcerTienda extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JLabel lblNewLabel;
	private JSeparator separator;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JLabel lblNewLabel_4;
	private JLabel lblNewLabel_5;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			GuiAcerTienda dialog = new GuiAcerTienda();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public GuiAcerTienda() {
		setTitle("Acerca de Tienda");
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		lblNewLabel = new JLabel("Tienda 1.0");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 22));
		lblNewLabel.setBounds(155, 11, 136, 46);
		contentPanel.add(lblNewLabel);
		
		separator = new JSeparator();
		separator.setBounds(10, 58, 414, 2);
		contentPanel.add(separator);
		
		lblNewLabel_1 = new JLabel("Autores");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_1.setBounds(174, 81, 77, 14);
		contentPanel.add(lblNewLabel_1);
		
		lblNewLabel_2 = new JLabel("Pilar Villanueva Santamaria");
		lblNewLabel_2.setFont(new Font("Square721 BT", Font.PLAIN, 11));
		lblNewLabel_2.setBounds(145, 116, 171, 14);
		contentPanel.add(lblNewLabel_2);
		
		lblNewLabel_3 = new JLabel("Renato Martin Ubillus Puelles");
		lblNewLabel_3.setFont(new Font("Square721 BT", Font.PLAIN, 11));
		lblNewLabel_3.setBounds(145, 141, 171, 14);
		contentPanel.add(lblNewLabel_3);
		
		lblNewLabel_4 = new JLabel("Jean Yacarini Pastrana");
		lblNewLabel_4.setFont(new Font("Square721 BT", Font.PLAIN, 11));
		lblNewLabel_4.setBounds(145, 166, 171, 14);
		contentPanel.add(lblNewLabel_4);
		
		lblNewLabel_5 = new JLabel("Edward Alex Sulla Huamancha");
		lblNewLabel_5.setFont(new Font("Square721 BT", Font.PLAIN, 11));
		lblNewLabel_5.setBounds(145, 191, 171, 14);
		contentPanel.add(lblNewLabel_5);
	}
}
