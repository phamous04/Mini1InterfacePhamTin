package application;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.Button;
import java.awt.Color;
import java.awt.Checkbox;
import javax.swing.JSlider;
import java.awt.event.ItemListener;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.Random;
import java.awt.event.ItemEvent;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JSpinner;
import javax.swing.JComboBox;
import javax.swing.JTextPane;
import java.awt.Label;
import java.awt.event.ContainerAdapter;
import java.awt.event.ContainerEvent;
import javax.swing.JTextArea;
import javax.swing.JCheckBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Component;
import javax.swing.JToggleButton;
import javax.swing.DefaultComboBoxModel;
import javax.swing.border.TitledBorder;
import javax.swing.ButtonGroup;
import javax.swing.event.ChangeListener;
import javax.swing.event.ChangeEvent;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;

public class AppJeuMise extends JFrame {

	// Pham, Tin

	private JPanel contentPane;
	private final ButtonGroup buttonGroupMise = new ButtonGroup();
	private Random generateur;
	private int nbGenere;
	private String nombreGenereString;
	private int mise;
	int montantRest;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AppJeuMise frame = new AppJeuMise();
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
	public AppJeuMise() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 930, 503);

		JMenuBar menuBar = new JMenuBar();
		menuBar.setBackground(Color.LIGHT_GRAY);
		setJMenuBar(menuBar);

		JMenu mnInformation = new JMenu("Information");
		menuBar.add(mnInformation);

		JMenuItem mntmPropos = new JMenuItem("À propos");
		mntmPropos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// début
				JOptionPane.showMessageDialog(null,
						"Cette application permet de jouer à un jeu de mise avec un dé à 6 faces. Cette application a été crée par Tin Pham.");

				// fin
			}
		});
		mnInformation.add(mntmPropos);

		JMenuItem mntmQuitter = new JMenuItem("Quitter");
		mntmQuitter.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		mnInformation.add(mntmQuitter);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(240, 240, 240));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel titreLabel = new JLabel("Jeu de mise : misez sur la facette d'un dé au hasard");
		titreLabel.setHorizontalAlignment(SwingConstants.CENTER);
		titreLabel.setFont(new Font("Eras Demi ITC", Font.PLAIN, 24));
		titreLabel.setBounds(167, 11, 578, 78);
		contentPane.add(titreLabel);

		JLabel lblNbLance = new JLabel("?");
		lblNbLance.setFont(new Font("Tahoma", Font.BOLD, 47));
		lblNbLance.setBounds(684, 113, 46, 66);
		contentPane.add(lblNbLance);
		lblNbLance.setAlignmentX(Component.CENTER_ALIGNMENT);

		
		

		JPanel panelTaillePolice = new JPanel();
		panelTaillePolice.setBorder(
				new TitledBorder(null, "Taille de la police", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panelTaillePolice.setBounds(655, 184, 222, 93);
		contentPane.add(panelTaillePolice);
		panelTaillePolice.setLayout(null);

		JSlider sliderTaillePolice = new JSlider();
		sliderTaillePolice.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				lblNbLance.setFont(new Font("Tahoma", Font.BOLD, sliderTaillePolice.getValue()));
			}
		});
		sliderTaillePolice.setBounds(10, 21, 202, 49);
		panelTaillePolice.add(sliderTaillePolice);
		sliderTaillePolice.setMajorTickSpacing(10);
		sliderTaillePolice.setToolTipText("");
		sliderTaillePolice.setPaintLabels(true);
		sliderTaillePolice.setSnapToTicks(true);
		sliderTaillePolice.setMinorTickSpacing(1);
		sliderTaillePolice.setMinimum(40);
		sliderTaillePolice.setMaximum(70);
		sliderTaillePolice.setPaintTicks(true);

		JPanel panelMontant = new JPanel();
		panelMontant
		.setBorder(new TitledBorder(null, "Votre montant", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panelMontant.setBounds(4, 84, 228, 78);
		contentPane.add(panelMontant);
		panelMontant.setLayout(null);

		JLabel lblArgent = new JLabel("10");
		lblArgent.setBounds(100, 15, 60, 61);
		panelMontant.add(lblArgent);
		lblArgent.setFont(new Font("Century", Font.PLAIN, 39));

		JLabel lblMontantActuel = new JLabel("Vous avez : ");
		lblMontantActuel.setBounds(6, 44, 138, 20);
		panelMontant.add(lblMontantActuel);
		lblMontantActuel.setFont(new Font("Tahoma", Font.PLAIN, 16));

		JPanel panelMise = new JPanel();
		panelMise.setBorder(new TitledBorder(null, "Votre mise", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panelMise.setBounds(19, 200, 169, 148);
		contentPane.add(panelMise);
		panelMise.setLayout(null);

		JRadioButton unDollarRadioButton = new JRadioButton("1$");
		buttonGroupMise.add(unDollarRadioButton);
		unDollarRadioButton.setBounds(6, 16, 109, 23);
		panelMise.add(unDollarRadioButton);

		JRadioButton toutMiserRadioButton = new JRadioButton("Tout miser");
		buttonGroupMise.add(toutMiserRadioButton);
		toutMiserRadioButton.setBounds(6, 65, 109, 23);
		panelMise.add(toutMiserRadioButton);

		JRadioButton autreMontantRadioButton = new JRadioButton("Autre montant");
		buttonGroupMise.add(autreMontantRadioButton);
		autreMontantRadioButton.setBounds(6, 119, 109, 23);
		panelMise.add(autreMontantRadioButton);

		JSpinner spinnerAutreMontant = new JSpinner();
		spinnerAutreMontant.setBounds(133, 120, 30, 20);
		panelMise.add(spinnerAutreMontant);

		JPanel panelChoix = new JPanel();
		panelChoix.setBorder(new TitledBorder(null, "Votre choix", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panelChoix.setBounds(366, 97, 88, 87);
		contentPane.add(panelChoix);
		panelChoix.setLayout(null);

		JComboBox comboBoxChoixChiffre = new JComboBox();
		comboBoxChoixChiffre.setBounds(10, 25, 62, 37);
		panelChoix.add(comboBoxChoixChiffre);
		comboBoxChoixChiffre.setModel(new DefaultComboBoxModel(new String[] { "1", "2", "3", "4", "5", "6" }));

		
		

		
		
		JPanel panelRetroaction = new JPanel();
		panelRetroaction
		.setBorder(new TitledBorder(null, "Rétroaction", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panelRetroaction.setBounds(286, 271, 336, 134);
		contentPane.add(panelRetroaction);
		panelRetroaction.setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
		scrollPane.setBounds(6, 16, 324, 112);
		panelRetroaction.add(scrollPane);

		JTextArea retroactionTextArea = new JTextArea();
		scrollPane.setViewportView(retroactionTextArea);
		retroactionTextArea.setBackground(new Color(192, 192, 192));
		retroactionTextArea.setEditable(false);

		JLabel lblSigneDollar = new JLabel("$");
		lblSigneDollar.setBounds(176, 29, 46, 34);
		panelMontant.add(lblSigneDollar);
		lblSigneDollar.setForeground(new Color(0, 0, 0));
		lblSigneDollar.setFont(new Font("Century", Font.PLAIN, 39));

		JCheckBox chckbxJourNuit = new JCheckBox("Mode Jour/Nuit");
		chckbxJourNuit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// debut
				if (chckbxJourNuit.isSelected())
					contentPane.setBackground(new Color(153, 153, 153));
				else
					contentPane.setBackground(Color.white);
				// fin
			}
		});
		chckbxJourNuit.setBounds(799, 7, 109, 23);
		contentPane.add(chckbxJourNuit);
		
		JToggleButton tglbtnLancer = new JToggleButton("Lancer le dé!");
		tglbtnLancer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				generateur = new Random();
				nbGenere = (1+ generateur.nextInt(6));
				nombreGenereString = String.valueOf(nbGenere);

				lblNbLance.setText(nombreGenereString);
				
				// debut
				montantRest = Integer.parseInt(lblArgent.getText());

				if (unDollarRadioButton.isSelected()) {
					mise = 1;
				} else if (toutMiserRadioButton.isSelected()) {
					mise = Integer.parseInt(lblArgent.getText());
				} else {
					mise = (int) spinnerAutreMontant.getValue();
				}

				
				if (comboBoxChoixChiffre.getSelectedIndex() == nbGenere) {
					lblArgent.setText(String.valueOf((montantRest) + (mise*5)));
					retroactionTextArea.append("\n Vous avez gagné : " + mise*5 + "$");
					
				} else if(comboBoxChoixChiffre.getSelectedIndex() != nbGenere) {
					lblArgent.setText(String.valueOf(montantRest - mise));
					retroactionTextArea.append("\n Vous avez perdu : " + mise + "$");
				}
				if(montantRest == 0) {
					retroactionTextArea.append("Vous avez perdu le jeu, il ne vous reste plus d'argent!");
					montantRest = 10;
					lblArgent.setText(String.valueOf(montantRest));
				}
				
				
				// fin
			}
		});
		tglbtnLancer.setFont(new Font("Tahoma", Font.PLAIN, 21));
		tglbtnLancer.setBounds(477, 113, 163, 66);
		contentPane.add(tglbtnLancer);

	}
}
