package no.uib.inf101.wordfeud;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import no.uib.inf101.wordfeud.model.WordfeudModel;
import no.uib.inf101.wordfeud.view.WordfeudView;
import no.uib.inf101.wordfeud.controller.WordfeudController;

public class Main {
    public static void main(String[] args) {
		String player1 = JOptionPane.showInputDialog(null, "Enter name for Player 1:", "Player Setup", JOptionPane.PLAIN_MESSAGE);
        if (player1 == null || player1.isBlank()) player1 = "Player 1";

		String player2;
        do {
            player2 = JOptionPane.showInputDialog(null, "Enter name for Player 2:", "Player Setup", JOptionPane.PLAIN_MESSAGE);
            if (player2 == null || player2.isBlank()) player2 = "Player 2";

            if (player2.equalsIgnoreCase(player1)) {
                JOptionPane.showMessageDialog(null, "Player 2 must have a different name than Player 1.", "Invalid name", JOptionPane.WARNING_MESSAGE);
                player2 = null;
            }
        } while (player2 == null);
		
        WordfeudModel model = new WordfeudModel(player1, player2);
		WordfeudView wordfeudView = new WordfeudView(model);
		wordfeudView.setPreferredSize(new Dimension(650,1200));
		WordfeudController controller = new WordfeudController(model, wordfeudView);

		JPanel container = new JPanel();
		container.add(wordfeudView);  
		container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
		container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
		container.setBackground(new Color(54, 60, 69));

		JFrame frame = new JFrame();
		frame.setContentPane(container);
		frame.setTitle("Wordfeud");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.pack();
		frame.setVisible(true);

		Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
		frame.setLocation(dim.width / 2 - frame.getSize().width / 2, (int) (dim.height / 2 - frame.getSize().getHeight() / 2));
    }
}

