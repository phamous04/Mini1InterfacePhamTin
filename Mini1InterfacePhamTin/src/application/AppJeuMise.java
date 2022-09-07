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
import java.awt.event.ItemEvent;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JRadioButton;
import javax.swing.JSpinner;
import javax.swing.JComboBox;
import javax.swing.JTextPane;
import java.awt.Label;
import java.awt.event.ContainerAdapter;
import java.awt.event.ContainerEvent;
import javax.swing.JTextArea;

public class AppJeuMise extends JFrame {

	// Pham, Tin

	private JPanel contentPane;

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
		
		JMenu mnNewMenu = new JMenu("Information");
		menuBar.add(mnNewMenu);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("À propos");
		mnNewMenu.add(mntmNewMenuItem);
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("Quitter");
		mnNewMenu.add(mntmNewMenuItem_1);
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

		Button buttonLancer = new Button("Lancer le dé !");
		buttonLancer.setBackground(new Color(0, 255, 64));
		buttonLancer.setFont(new Font("DejaVu Serif", Font.PLAIN, 20));
		buttonLancer.setBounds(657, 162, 161, 66);
		contentPane.add(buttonLancer);

		Checkbox checkbox = new Checkbox("Mode jour/nuit");
		checkbox.setState(true);
		checkbox.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				// début
				if (checkbox.isEnabled()) {
					contentPane.setBackground(Color.darkGray);
				} else {
					contentPane.setBackground(Color.white);
				}

				// fin
			}
		});
		checkbox.setBounds(10, 393, 126, 32);
		contentPane.add(checkbox);

		JSlider sliderTaille = new JSlider();
		sliderTaille.setBounds(657, 305, 200, 26);
		contentPane.add(sliderTaille);
		
		JRadioButton unDollarRadioButton = new JRadioButton("1$");
		unDollarRadioButton.setBounds(27, 185, 109, 23);
		contentPane.add(unDollarRadioButton);
		
		JRadioButton toutMiserRadioButton = new JRadioButton("Tout miser");
		toutMiserRadioButton.setBounds(27, 221, 109, 23);
		contentPane.add(toutMiserRadioButton);
		
		JRadioButton autreMontantRadioButton = new JRadioButton("Autre montant");
		autreMontantRadioButton.setBounds(27, 257, 109, 23);
		contentPane.add(autreMontantRadioButton);
		
		JSpinner spinner = new JSpinner();
		spinner.setBounds(142, 258, 30, 20);
		contentPane.add(spinner);
		
		JComboBox choixChiffrecomboBox = new JComboBox();
		choixChiffrecomboBox.addContainerListener(new ContainerAdapter() {
			@Override
			public void componentAdded(ContainerEvent e) {
			}
		});
		choixChiffrecomboBox.setBounds(347, 178, 62, 37);
		contentPane.add(choixChiffrecomboBox);
		
		Label choixMiselabel = new Label("Votre choix :");
		choixMiselabel.setBounds(346, 150, 76, 22);
		contentPane.add(choixMiselabel);
		
		JTextArea rétroactionTextArea = new JTextArea();
		rétroactionTextArea.setEditable(false);
		rétroactionTextArea.setBounds(27, 289, 599, 98);
		contentPane.add(rétroactionTextArea);
	}
}
