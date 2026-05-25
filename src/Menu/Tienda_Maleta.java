package Menu;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JToolBar;
import javax.swing.JEditorPane;
import javax.swing.JMenuBar;
import java.awt.Insets;
import javax.swing.JMenu;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JInternalFrame;
import javax.swing.JTabbedPane;
import javax.swing.JMenuItem;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import Mantenimiento.*;
import Ventas.*;
import Configuración.*;
import Ayuda.*;
import java.awt.Color;
import java.awt.SystemColor;
import java.awt.Font;
import javax.swing.UIManager;

public class Tienda_Maleta extends JFrame implements ActionListener {
	
	// Datos m�nimos de la primera maleta 
	public static String modelo0 = "Aviator"; 
	public static double precio0 = 124.9; 
	public static double ancho0 = 63.5;
	public static double alto0 = 30.9; 
	public static double fondo0 = 29.2;
	public static double preRaz0;
	public static int cantVen0;
	public static int cantUni0;
	public static double impTota0;
	// Datos m�nimos del segundo maleta 
	public static String modelo1 = "Century"; 
	public static double precio1 = 174.9; 
	public static double ancho1 = 75.0; 
	public static double alto1 = 28.5; 
	public static double fondo1 = 30.0;
	public static double preRaz1;
	public static int cantVen1;
	public static int cantUni1;
	public static double impTota1;
	// Datos m�nimos del tercer maleta 
	public static String modelo2 = "Benneton"; 
	public static double precio2 = 159.9; 
	public static double ancho2 = 65.2; 
	public static double alto2 = 31.2; 
	public static double fondo2 = 29.4;
	public static double preRaz2;
	public static int cantVen2;
	public static int cantUni2;
	public static double impTota2;
	// Datos m�nimos del cuarto maleta 
	public static String modelo3 = "Lucas"; 
	public static double precio3 = 99.9; 
	public static double ancho3 = 45.0; 
	public static double alto3 = 70.0; 
	public static double fondo3 = 25.0;
	public static double preRaz3;
	public static int cantVen3;
	public static int cantUni3;
	public static double impTota3;
	// Datos m�nimos del quinto maleta 
	public static String modelo4 = "Samsonite"; 
	public static double precio4 = 84.9; 
	public static double ancho4 = 50.2; 
	public static double alto4 = 60.4; 
	public static double fondo4 = 25.0; 
	public static double preRaz4;
	public static int cantVen4;
	public static int cantUni4;
	public static double impTota4;
	// Porcentajes de descuento 
	public static double porcentaje1 = 7.5; 
	public static double porcentaje2 = 10.0; 
	public static double porcentaje3 = 12.5; 
	public static double porcentaje4 = 15.0; 
	 
	// Obsequios 
	public static String tipoObsequio = "Lapicero"; 
	public static int obsequioCantidad1 = 2;
	public static int obsequioCantidad2 = 3; 
	public static int obsequioCantidad3 = 4; 
	 
	public static String obsequio1 = "USB"; 
	public static String obsequio2 = "Cuaderno"; 
	public static String obsequio3 = "Lapicero";
	
	// Cantidad �ptima de unidades vendidas
	public static int cantidadOptima= 10;
	
	// Cuota diaria
	public static double cuotaDiaria= 30000;
	
	private JPanel contentPane;
	private JMenuBar menuBar;
	private JMenu mnArchivo;
	private JMenu mnMantenimiento;
	private JMenu mnVentas;
	private JMenu mnConfiguracion;
	private JMenu mnAyuda;
	private JMenuItem mntmSalir;
	private JMenuItem mntmConsMaleta;
	private JMenuItem mntmModMaleta;
	private JMenuItem mntmListMaleta;
	private JMenuItem mntmVender;
	private JMenuItem mntmGenRepor;
	private JMenuItem mntmConfDesc;
	private JMenuItem mntmConfObse;
	private JMenuItem mntmCantOpti;
	private JMenuItem mntmConfCuoDia;
	private JMenuItem mntmAcerDeTienda;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tienda_Maleta frame = new Tienda_Maleta();
					frame.setExtendedState(MAXIMIZED_BOTH);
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
	public Tienda_Maleta() {
		setBackground(UIManager.getColor("Button.darkShadow"));
		setTitle("Tienda 1.0");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		
		menuBar = new JMenuBar();
		menuBar.setBackground(new Color(153, 204, 204));
		setJMenuBar(menuBar);
		
		mnArchivo = new JMenu("Archivo");
		mnArchivo.setBackground(new Color(204, 204, 204));
		mnArchivo.setFont(new Font("Clarendon BT", Font.BOLD, 13));
		menuBar.add(mnArchivo);
		
		mntmSalir = new JMenuItem("Salir");
		mntmSalir.setBackground(new Color(153, 204, 204));
		mntmSalir.addActionListener(this);
		mnArchivo.add(mntmSalir);
		
		mnMantenimiento = new JMenu("Mantenimiento");
		mnMantenimiento.setBackground(new Color(204, 204, 204));
		mnMantenimiento.setFont(new Font("Clarendon BT", Font.BOLD, 13));
		menuBar.add(mnMantenimiento);
		
		mntmConsMaleta = new JMenuItem("Consultar maleta");
		mntmConsMaleta.setBackground(new Color(153, 204, 204));
		mntmConsMaleta.addActionListener(this);
		mnMantenimiento.add(mntmConsMaleta);
		
		mntmModMaleta = new JMenuItem("Modificar maleta");
		mntmModMaleta.setBackground(new Color(153, 204, 204));
		mntmModMaleta.addActionListener(this);
		mnMantenimiento.add(mntmModMaleta);
		
		mntmListMaleta = new JMenuItem("Listar maleta");
		mntmListMaleta.setBackground(new Color(153, 204, 204));
		mntmListMaleta.addActionListener(this);
		mnMantenimiento.add(mntmListMaleta);
		
		mnVentas = new JMenu("Ventas");
		mnVentas.setBackground(new Color(204, 204, 204));
		mnVentas.setFont(new Font("Clarendon BT", Font.BOLD, 13));
		menuBar.add(mnVentas);
		
		mntmVender = new JMenuItem("Vender");
		mntmVender.setBackground(new Color(153, 204, 204));
		mntmVender.addActionListener(this);
		mnVentas.add(mntmVender);
		
		mntmGenRepor = new JMenuItem("Generar reportes");
		mntmGenRepor.setBackground(new Color(153, 204, 204));
		mntmGenRepor.addActionListener(this);
		mnVentas.add(mntmGenRepor);
		
		mnConfiguracion = new JMenu("Configuraci\u00F3n");
		mnConfiguracion.setBackground(new Color(204, 204, 204));
		mnConfiguracion.setFont(new Font("Clarendon BT", Font.BOLD, 13));
		menuBar.add(mnConfiguracion);
		
		mntmConfDesc = new JMenuItem("Configurar descuento");
		mntmConfDesc.setBackground(new Color(153, 204, 204));
		mntmConfDesc.addActionListener(this);
		mnConfiguracion.add(mntmConfDesc);
		
		mntmConfObse = new JMenuItem("Configurar obsequio");
		mntmConfObse.setBackground(new Color(153, 204, 204));
		mntmConfObse.addActionListener(this);
		mnConfiguracion.add(mntmConfObse);
		
		mntmCantOpti = new JMenuItem("Cantidad \u00F3ptima");
		mntmCantOpti.setBackground(new Color(153, 204, 204));
		mntmCantOpti.addActionListener(this);
		mnConfiguracion.add(mntmCantOpti);
		
		mntmConfCuoDia = new JMenuItem("Configurar cuota diaria");
		mntmConfCuoDia.setBackground(new Color(153, 204, 204));
		mntmConfCuoDia.addActionListener(this);
		mnConfiguracion.add(mntmConfCuoDia);
		
		mnAyuda = new JMenu("Ayuda");
		mnAyuda.setBackground(new Color(204, 204, 204));
		mnAyuda.setFont(new Font("Clarendon BT", Font.BOLD, 13));
		menuBar.add(mnAyuda);
		
		mntmAcerDeTienda = new JMenuItem("Acerca de Tienda");
		mntmAcerDeTienda.setBackground(new Color(153, 204, 204));
		mntmAcerDeTienda.addActionListener(this);
		mnAyuda.add(mntmAcerDeTienda);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(51, 153, 153));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
	}
	// event handler
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == mntmAcerDeTienda) {
			actionPerformedMntmAcerDeTienda(e);
		}
		if (e.getSource() == mntmConfCuoDia) {
			actionPerformedMntmConfCuoDia(e);
		}
		if (e.getSource() == mntmCantOpti) {
			actionPerformedMntmCantOpti(e);
		}
		if (e.getSource() == mntmConfObse) {
			actionPerformedMntmConfObse(e);
		}
		if (e.getSource() == mntmConfDesc) {
			actionPerformedMntmConfDesc(e);
		}
		if (e.getSource() == mntmGenRepor) {
			actionPerformedMntmGenRepor(e);
		}
		if (e.getSource() == mntmVender) {
			actionPerformedMntmVender(e);
		}
		if (e.getSource() == mntmListMaleta) {
			actionPerformedMntmListMaleta(e);
		}
		if (e.getSource() == mntmModMaleta) {
			actionPerformedMntmModMaleta(e);
		}
		if (e.getSource() == mntmConsMaleta) {
			actionPerformedMntmConsMaleta(e);
		}
		if (e.getSource() == mntmSalir) {
			actionPerformedMntmSalir(e);
		}
	}
	protected void actionPerformedMntmSalir(ActionEvent e) {
	// Proceso para cerrar ventana
		System.exit(0);
	}
	// Mantenimiento
	// Gui para abrir consultar maleta
	protected void actionPerformedMntmConsMaleta(ActionEvent e) {
		GuiConsMaleta consma= new GuiConsMaleta();
		consma.setVisible(true);
	}
	// Gui para abrir modificar maleta
	protected void actionPerformedMntmModMaleta(ActionEvent e) {
		GuiModMaleta modma= new GuiModMaleta();
		modma.setVisible(true);
	}
	// Gui para abrir listado de maletas
	protected void actionPerformedMntmListMaleta(ActionEvent e) {
		GuiListMaleta listma= new GuiListMaleta();
		listma.setVisible(true);
	}
	// Ventas
	// Gui para abrir vender
	protected void actionPerformedMntmVender(ActionEvent e) {
		GuiVende vend= new GuiVende();
		vend.setVisible(true);
	}
	// Gui para abrir generar reporte
	protected void actionPerformedMntmGenRepor(ActionEvent e) {
		GuiGenReporte genrep= new GuiGenReporte();
		genrep.setVisible(true);
	}
	// Configuracion
	// Gui para abrir configurar descuento
	protected void actionPerformedMntmConfDesc(ActionEvent e) {
		GuiConfDesc confdesc= new GuiConfDesc();
		confdesc.setVisible(true);
	}
	// Gui para abrir configurar obsequio
	protected void actionPerformedMntmConfObse(ActionEvent e) {
		GuiConfObs confobs= new GuiConfObs();
		confobs.setVisible(true);
	}
	// Gui para abrir cantidad optima
	protected void actionPerformedMntmCantOpti(ActionEvent e) {
		CantOpt cantopt= new CantOpt();
		cantopt.setVisible(true);
	}
	// Gui para abrir configurar cuota diaria
	protected void actionPerformedMntmConfCuoDia(ActionEvent e) {
		GuiConfCuoDia confcuodia= new GuiConfCuoDia();
		confcuodia.setVisible(true);
	}
	// Ayuda
	// Gui para abrir ayuda
	protected void actionPerformedMntmAcerDeTienda(ActionEvent e) {
		GuiAcerTienda acertien= new GuiAcerTienda();
		acertien.setVisible(true);
	}
}
