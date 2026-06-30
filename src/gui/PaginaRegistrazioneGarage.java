package gui;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controller.Controller;
import dto.Garage;
import dto.Utente;

import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;

public class PaginaRegistrazioneGarage extends JFrame {
	private Controller theController;
	
	private static final long serialVersionUID = 1L;
	private JTextField txtNome;
	private JTextField txtIndirizzo;
	private JTextField txtDimensioni;
	private JTextField txtNumPiani;
	private JTextField txtNumPosti;
	private JTextField txtNumIngressi;
	private JTextField txtNumUscite;

	public PaginaRegistrazioneGarage(Controller c, Utente utente) {
		theController = c;
		
		setTitle("Pagina registrazione garage");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//		setExtendedState(MAXIMIZED_BOTH);
		setSize(450, 300);
		getContentPane().setLayout(new BorderLayout(0, 0));
		
		JPanel panelTop = new JPanel();
		panelTop.setBackground(SystemColor.info);
		getContentPane().add(panelTop, BorderLayout.NORTH);
		
		JLabel lblWelcome = new JLabel("Registra il tuo garage");
		lblWelcome.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblWelcome.setHorizontalAlignment(SwingConstants.CENTER);
		panelTop.add(lblWelcome);
		
		JPanel panelBottom = new JPanel();
		getContentPane().add(panelBottom, BorderLayout.SOUTH);
		
		JButton btnRegistra = new JButton("Registra");
		btnRegistra.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//CONTROLLO CHE I VALORI SIANO TUTTI CORRETTI:
				if(ctrlField()) {
					//FUNZIONE CHE MI SERVE PER INSERIRE IL GARAGE NEL DB:
					Garage garage = new Garage(txtNome.getText().trim(), txtIndirizzo.getText().trim(), Double.valueOf(txtDimensioni.getText().trim()), Integer.valueOf(txtNumPiani.getText().trim()), Integer.valueOf(txtNumPosti.getText().trim()), Integer.valueOf(txtNumIngressi.getText().trim()), Integer.valueOf(txtNumUscite.getText().trim()));
					int confirm = JOptionPane.showConfirmDialog(null, "Confermare l'operazione?", "Fienstra di conferma", JOptionPane.YES_NO_OPTION);
					if(confirm == JOptionPane.YES_OPTION) {
						if(theController.creaUtente(utente) && theController.registraGarage(garage, utente)) {
							JOptionPane.showMessageDialog(null, "Registrazione avvenuta con successo!");
						}
					}else {
						JOptionPane.showMessageDialog(null, "L'operazione è stata ANNULLATA correttamente");
					}
					
				}
			}
		});
		btnRegistra.setFont(new Font("Tahoma", Font.PLAIN, 13));
		panelBottom.add(btnRegistra);
		
		JPanel panelCentral = new JPanel();
		getContentPane().add(panelCentral, BorderLayout.CENTER);
		
		JLabel lblNome = new JLabel("Nome");
		lblNome.setHorizontalAlignment(SwingConstants.CENTER);
		lblNome.setFont(new Font("Tahoma", Font.PLAIN, 14));
		
		txtNome = new JTextField();
		txtNome.setColumns(10);
		
		JLabel lblIndirizzo = new JLabel("Indirizzo");
		lblIndirizzo.setHorizontalAlignment(SwingConstants.CENTER);
		lblIndirizzo.setFont(new Font("Tahoma", Font.PLAIN, 14));
		
		txtIndirizzo = new JTextField();
		txtIndirizzo.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Dimensioni");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
		
		txtDimensioni = new JTextField();
		txtDimensioni.setColumns(10);
		
		JLabel lblPiani = new JLabel("Num. Piani");
		lblPiani.setHorizontalAlignment(SwingConstants.CENTER);
		lblPiani.setFont(new Font("Tahoma", Font.PLAIN, 14));
		
		JLabel lblNumPosti = new JLabel("Num. Posti");
		lblNumPosti.setHorizontalAlignment(SwingConstants.CENTER);
		lblNumPosti.setFont(new Font("Tahoma", Font.PLAIN, 14));
		
		txtNumPiani = new JTextField();
		txtNumPiani.setColumns(10);
		
		txtNumPosti = new JTextField();
		txtNumPosti.setColumns(10);
		
		JLabel lblNumIngressi = new JLabel("Num. Ingressi");
		lblNumIngressi.setHorizontalAlignment(SwingConstants.CENTER);
		lblNumIngressi.setFont(new Font("Tahoma", Font.PLAIN, 14));
		
		JLabel lblNumUscite = new JLabel("Num. Uscite");
		lblNumUscite.setHorizontalAlignment(SwingConstants.CENTER);
		lblNumUscite.setFont(new Font("Tahoma", Font.PLAIN, 14));
		
		txtNumIngressi = new JTextField();
		txtNumIngressi.setColumns(10);
		
		txtNumUscite = new JTextField();
		txtNumUscite.setColumns(10);
		GroupLayout gl_panelCentral = new GroupLayout(panelCentral);
		gl_panelCentral.setHorizontalGroup(
			gl_panelCentral.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panelCentral.createSequentialGroup()
					.addGap(85)
					.addGroup(gl_panelCentral.createParallelGroup(Alignment.TRAILING)
						.addComponent(lblNumUscite, GroupLayout.DEFAULT_SIZE, 174, Short.MAX_VALUE)
						.addComponent(lblNumIngressi, GroupLayout.DEFAULT_SIZE, 174, Short.MAX_VALUE)
						.addComponent(lblNumPosti, GroupLayout.DEFAULT_SIZE, 174, Short.MAX_VALUE)
						.addComponent(lblPiani, GroupLayout.DEFAULT_SIZE, 174, Short.MAX_VALUE)
						.addComponent(lblNewLabel, GroupLayout.DEFAULT_SIZE, 174, Short.MAX_VALUE)
						.addComponent(lblIndirizzo, GroupLayout.DEFAULT_SIZE, 174, Short.MAX_VALUE)
						.addComponent(lblNome, GroupLayout.DEFAULT_SIZE, 174, Short.MAX_VALUE))
					.addGap(36)
					.addGroup(gl_panelCentral.createParallelGroup(Alignment.TRAILING, false)
						.addComponent(txtNome, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE)
						.addComponent(txtIndirizzo, Alignment.LEADING)
						.addComponent(txtDimensioni)
						.addComponent(txtNumPiani)
						.addComponent(txtNumPosti)
						.addComponent(txtNumIngressi)
						.addComponent(txtNumUscite))
					.addGap(136))
		);
		gl_panelCentral.setVerticalGroup(
			gl_panelCentral.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panelCentral.createSequentialGroup()
					.addGap(23)
					.addGroup(gl_panelCentral.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNome)
						.addComponent(txtNome, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(19)
					.addGroup(gl_panelCentral.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblIndirizzo, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
						.addComponent(txtIndirizzo, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(21)
					.addGroup(gl_panelCentral.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel)
						.addComponent(txtDimensioni, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panelCentral.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblPiani)
						.addComponent(txtNumPiani, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panelCentral.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNumPosti)
						.addComponent(txtNumPosti, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panelCentral.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNumIngressi)
						.addComponent(txtNumIngressi, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panelCentral.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNumUscite)
						.addComponent(txtNumUscite, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(37, Short.MAX_VALUE))
		);
		panelCentral.setLayout(gl_panelCentral);


	}
	
//METODI
	private boolean ctrlField() {
		if(txtNome.getText().isBlank()) {
			JOptionPane.showMessageDialog(null, "Errore, il campo 'Nome' non può essere vuoto");
			return false;
		}
		if(! txtIndirizzo.getText().trim().matches("^[A-Za-zÀ-ÿ0-9'\\s\\.]+,\\s(\\d{1,4}[A-Za-z]?|[Ss][Nn][Cc]|[Kk][Mm]\\s?\\d+),\\s\\d{5}\\s[A-Za-zÀ-ÿ'\\s]+\\s\\([A-Z]{2}\\)$")) {
			JOptionPane.showMessageDialog(null, "Errore, l'indirizzo inserito non è corretto");
			return false;
		}
		if(Integer.valueOf(txtDimensioni.getText().trim()) <= 0) {
			JOptionPane.showMessageDialog(null, "Errore, il campo 'dimensione' può avere un valore minore o uguale a 0");
			return false;
		}
		if(Integer.valueOf(txtNumPiani.getText().trim()) <= 0) {
			JOptionPane.showMessageDialog(null, "Errore, il campo 'Piani' non può avere un valore minore o uguale a 0");
			return false;
		}
		if(Integer.valueOf(txtNumPosti.getText().trim()) <= 0) {
			JOptionPane.showMessageDialog(null, "Errore, il campo 'Posti' non può avere un valore minore o uguale a 0");
			return false;
		}
		if(Integer.valueOf(txtNumIngressi.getText().trim()) <= 0) {
			JOptionPane.showMessageDialog(null, "Errore, il campo 'Ingressi' non può avere un valore minore o uguale a 0");
			return false;
		}
		if(Integer.valueOf(txtNumUscite.getText().trim()) <= 0) {
			JOptionPane.showMessageDialog(null, "Errore, il campo 'Uscite' non può avere un valore minore o uguale a 0");
			return false;
		}
		return true;
	}
}
