package gui;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

import controller.Controller;

import java.awt.BorderLayout;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JMenuBar;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Date;
import java.sql.Time;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import java.awt.event.WindowFocusListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JMenu;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JMenuItem;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class PaginaPrincipale extends JFrame {
	private Controller theController;
	
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblWelcome;
	private LocalDateTime dataOra;
	private DateTimeFormatter formatter;
	private Timer timer;
	private JTable table;
	private DefaultTableModel model;
	
	public PaginaPrincipale(Controller c) {
		theController = c;
		formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
		
		addWindowListener(new WindowAdapter() {
			@Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                startTimer();
            }

            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                stopTimer();
            }
		});
		
		
		setTitle("Pagina principale");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setMaximizedBounds(getMaximizedBounds());
		setSize(605, 330);
		setLocationRelativeTo(null);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnTariffario = new JMenu("Tariffario");
		menuBar.add(mnTariffario);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("Crea");
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//VAI ALLA FINESTRA PER CREARE UN NUOVO TARIFFARIO: ( type : 1 )
				setVisible(false);
				
				theController.goToFinestraCreaOModificaTariffario(1);
			}
		});
		mnTariffario.add(mntmNewMenuItem);
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("Modifica ");
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//VAI ALLA FINESTRA PER MODIFICARE IL TARIFFARIO ( type : 2 )
				setVisible(false);
				theController.goToFinestraCreaOModificaTariffario(2);
			}
		});
		mnTariffario.add(mntmNewMenuItem_1);
		
		JMenuItem mntmNewMenuItem_2 = new JMenuItem("Visualizza");
		mntmNewMenuItem_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//VAI ALLA FINESTRA PER VISUALIZZARE VECCHI TARIFFARI E NEL CASO ATTIVARLI:
				
			}
		});
		mnTariffario.add(mntmNewMenuItem_2);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panelTop = new JPanel();
		contentPane.add(panelTop, BorderLayout.NORTH);
		
		lblWelcome = new JLabel();
		lblWelcome.setFont(new Font("Tahoma", Font.PLAIN, 20));
		panelTop.add(lblWelcome);
		
		JPanel panelCentral = new JPanel();
		contentPane.add(panelCentral, BorderLayout.CENTER);
		panelCentral.setLayout(new BorderLayout(0, 0));
		
		JScrollPane scrollPane = new JScrollPane();
		panelCentral.add(scrollPane, BorderLayout.CENTER);
		
		model = new DefaultTableModel(
					new Object[][]{},
					new String[]{"Data", "Ora", "Targa", "Tipo"}
				);
		
		table = new JTable(model);
		scrollPane.setColumnHeaderView(table);
		scrollPane.setViewportView(table);
		
		JPanel panelBottom = new JPanel();
		contentPane.add(panelBottom, BorderLayout.SOUTH);
		panelBottom.setLayout(new BorderLayout(0, 0));

	}
	
//METODI:
	private void startTimer() {
	    timer = new Timer();
	    TimerTask task = new TimerTask() {
	        @Override
	        public void run() {
	            LocalDateTime now = LocalDateTime.now();
	            String formattedDateTime = now.format(formatter);
	            SwingUtilities.invokeLater(() -> {
	                lblWelcome.setText("Data e ora odierna: " + formattedDateTime);
	            });
	        }
	    };
	    timer.scheduleAtFixedRate(task, 0, 1000); // Ogni 1000 millisecondi (1 secondo)
    }

	private void stopTimer() {
	    if (timer != null) {
	        timer.cancel();
	    }
	}
}
