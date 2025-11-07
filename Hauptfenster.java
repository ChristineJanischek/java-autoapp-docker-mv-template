package klassen;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;

import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Hauptfenster extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField tfTankvolumen;
	private JTextField tfVerbrauch;
	private JTextField tfKennzeichen;
	private JTextField tfStrecke;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Hauptfenster frame = new Hauptfenster();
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
	public Hauptfenster() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 658, 404);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lbIcon = new JLabel("Verbrauchsrechner");
		lbIcon.setIcon(new ImageIcon(Hauptfenster.class.getResource("/images/autoneu.png")));
		lbIcon.setFont(new Font("Tahoma", Font.BOLD, 19));
		lbIcon.setBounds(32, 11, 395, 166);
		contentPane.add(lbIcon);
		
		JLabel lbBanner = new JLabel("");
		lbBanner.setIcon(new ImageIcon(Hauptfenster.class.getResource("/images/logo_final.png")));
		lbBanner.setBounds(464, 328, 170, 28);
		contentPane.add(lbBanner);
		
		JLabel lbTankvolumen = new JLabel("Tankvolumen:");
		lbTankvolumen.setBounds(60, 198, 86, 14);
		contentPane.add(lbTankvolumen);
		
		JLabel lbVerbrauch = new JLabel("Verbrauch:");
		lbVerbrauch.setBounds(60, 243, 86, 14);
		contentPane.add(lbVerbrauch);
		
		JLabel lbKennzeichen = new JLabel("Kennzeichen:");
		lbKennzeichen.setBounds(60, 291, 103, 14);
		contentPane.add(lbKennzeichen);
		
		tfTankvolumen = new JTextField();
		tfTankvolumen.setToolTipText("");
		tfTankvolumen.setBounds(173, 195, 96, 20);
		contentPane.add(tfTankvolumen);
		tfTankvolumen.setColumns(10);
		
		tfVerbrauch = new JTextField();
		tfVerbrauch.setBounds(173, 240, 96, 20);
		contentPane.add(tfVerbrauch);
		tfVerbrauch.setColumns(10);
		
		tfKennzeichen = new JTextField();
		tfKennzeichen.setBounds(173, 288, 96, 20);
		contentPane.add(tfKennzeichen);
		tfKennzeichen.setColumns(10);
		
		JLabel lbFahren = new JLabel("Fahren:");
		lbFahren.setFont(new Font("Tahoma", Font.BOLD, 11));
		lbFahren.setBounds(349, 167, 74, 20);
		contentPane.add(lbFahren);
		
		JLabel lbStrecke = new JLabel("Strecke:");
		lbStrecke.setBounds(359, 198, 49, 14);
		contentPane.add(lbStrecke);
		
		tfStrecke = new JTextField();
		tfStrecke.setBounds(418, 195, 96, 20);
		contentPane.add(tfStrecke);
		tfStrecke.setColumns(10);
		
		JButton btFahren = new JButton("fahren");
		btFahren.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

			}
		});
		btFahren.setBounds(349, 287, 89, 23);
		contentPane.add(btFahren);
		
		JButton btTanken = new JButton("tanken");
		btTanken.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				
			}
		});
		btTanken.setBounds(480, 287, 89, 23);
		contentPane.add(btTanken);
	}
	
	//Hilfsmethoden
	

	private void leseTankvolumen() {

	}
	
	private void leseVerbrauch() {

	}
	
	private void leseKennzeichen() {

	}
	
	private void leseStrecke() {

	}
	
	private void schreibeErgebnis(boolean pFlag) {

		
	}
}
