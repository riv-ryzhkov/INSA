/*
 * interface.java
 *
 * Copyright 2024 achil <achil@ORDI-ACHILLE>
 *
 * This program is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation; either version 2 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston,
 * MA 02110-1301, USA.
 *
 *
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;


public class DesChiffresetdesLettres {
    private static AtomicInteger score1 = new AtomicInteger(0);
    private static AtomicInteger score2 = new AtomicInteger(0);
    private static AtomicInteger run1 = new AtomicInteger(0);
    private static AtomicInteger run2 = new AtomicInteger(0);
    private static JFrame frame1;
    private static JFrame frame2;

    public static void exit() {
        if (run1.get() == 10) {
            frame1.dispose();
        }
        if (run2.get() == 10) {
            frame2.dispose();
        }
        if (run1.get() == 10 && run2.get() == 10) {
            if (score1.get() > score2.get()) {
                JOptionPane.showMessageDialog(new JFrame(), "Player 1 a gagné: " + score1.get() + " - " + score2.get());
            } else if (score1.get() < score2.get()) {
                JOptionPane.showMessageDialog(new JFrame(), "Player 2 a gagné: " + score1.get() + " - " + score2.get());
            } else {
                JOptionPane.showMessageDialog(new JFrame(), " Match nul : " + score2.get());
            }
        }
    }

    public static void enterChiffres(JPanel panel, AtomicInteger score, AtomicInteger run) {
        if (run.get() == 10) {
            exit();
        } else {
            run.getAndIncrement();

            List<Integer> genereredChiffres = modechiffre.genererChiffres();
            int cible = modechiffre.genererCible();

            panel.removeAll();

            panel.setLayout(new GridLayout(6, 2, 10, 10));

            JLabel label1 = new JLabel("Chiffres:");
            JTextField textField1 = new JTextField(15);
            textField1.setText(genereredChiffres.toString());
            JLabel label2 = new JLabel("Cible:");
            JTextField textField2 = new JTextField(15);
            textField2.setText(String.valueOf(cible));
            JLabel label3 = new JLabel("Expression:");
            JTextField textField3 = new JTextField(15);
            JButton valider = new JButton("Valider");
            
         

            JLabel timerLabel = new JLabel("Temps restant: 00:00", SwingConstants.CENTER);
            timerLabel.setFont(new Font("Arial", Font.BOLD, 24));

            // Configurer la logique du minuteur
            final int[] timeLeft = {60}; // Temps initial en secondes
            Timer timer = new Timer(1000, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (timeLeft[0] > 0) {
                        timeLeft[0]--;
                        int minutes = timeLeft[0] / 60;
                        int seconds = timeLeft[0] % 60;
                        timerLabel.setText(String.format("Temps restant: %02d:%02d", minutes, seconds));
                    } else {
                        ((Timer) e.getSource()).stop();
                        enterLettres(panel, score, run);
                    }
                }
            });

         valider.addActionListener(actionEvent -> {
    String expression = textField3.getText();
    boolean isCorrect = modechiffre.verifierSolution(expression, cible); // Vérification de la solution
    if (isCorrect) {
        score.getAndIncrement(); // Si la réponse est correcte, augmenter le score
        JOptionPane.showMessageDialog(frame1, "Bonne réponse !"); // Afficher un message de succès
    } else {
        JOptionPane.showMessageDialog(frame1, "Mauvaise réponse !"); // Afficher un message d'erreur
    }
    timer.stop(); // Arrêter le timer
    enterLettres(panel, score, run); // Passer à la prochaine étape (lettres)
});

            panel.add(label1);
            panel.add(textField1);
            panel.add(label2);
            panel.add(textField2);
            panel.add(label3);
            panel.add(textField3);
            panel.add(valider);
            panel.add(timerLabel);

            panel.revalidate();
            panel.repaint();
            timer.start();
        }
    }

    public static void enterLettres(JPanel panel, AtomicInteger score, AtomicInteger run) {
        if (run.get() == 10) {
            exit();
        } else {
            run.getAndIncrement();

            String[] randomLettres = lettres2.genererLettres();

            panel.removeAll();

            panel.setLayout(new GridLayout(4, 2, 10, 10));

            JLabel timerLabel = new JLabel("Temps restant: 00:00", SwingConstants.CENTER);
            timerLabel.setFont(new Font("Arial", Font.BOLD, 24));

            // Configurer la logique du minuteur
            final int[] timeLeft = {60}; // Temps initial en secondes
            Timer timer = new Timer(1000, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (timeLeft[0] > 0) {
                        timeLeft[0]--;
                        int minutes = timeLeft[0] / 60;
                        int seconds = timeLeft[0] % 60;
                        timerLabel.setText(String.format("Temps restant: %02d:%02d", minutes, seconds));
                    } else {
                        ((Timer) e.getSource()).stop();
                        enterChiffres(panel, score, run);
                    }
                }
            });

            JLabel label1 = new JLabel("Lettres:");
            JTextField textField1 = new JTextField(15);
            textField1.setText(Arrays.toString(randomLettres));
            JLabel label2 = new JLabel("Mot:");
            JTextField textField2 = new JTextField(15);
            JButton valider = new JButton("Valider");

            panel.add(label1);
            panel.add(textField1);
            panel.add(label2);
            panel.add(textField2);
            panel.add(valider);
            panel.add(timerLabel);

       valider.addActionListener(actionEvent -> {
    Lettress lettresLib = new Lettress();
     List<String> mot_Valide = new ArrayList<>();
     boolean isCorrect = lettresLib.verification_Lettres( textField2.getText()); // Vérification des lettres
    if (isCorrect) {
        score.getAndIncrement(); // Si la réponse est correcte, augmenter le score
        JOptionPane.showMessageDialog(frame2, "Bonne réponse !"); // Afficher un message de succès
    } else {
        JOptionPane.showMessageDialog(frame2, "Mauvaise réponse !"); // Afficher un message d'erreur
   
             System.out.println("Les mots valides sont:");
            for (int i = 0; i < mot_Valide.size(); i++) {
                System.out.println(mot_Valide.get(i));
                 }
            }
       
    timer.stop(); // Arrêter le timer
    enterChiffres(panel, score, run); // Passer à la prochaine étape (chiffres)
});

            panel.revalidate();
            panel.repaint();
            timer.start();
        }
    }

    public static void main(String[] args) {
        // Créer la première fenêtre
        frame1 = new JFrame("Player 1");
        frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame1.setSize(600, 400);

        JPanel panel1 = new JPanel();

        panel1.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        frame1.add(panel1);
        frame1.setVisible(true);
        frame1.setLocation(50, 200);

        // Créer la deuxième fenêtre
        frame2 = new JFrame("Player 2");
        frame2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame2.setSize(600, 400);

        JPanel panel2 = new JPanel();

        panel2.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        frame2.add(panel2);
        frame2.setVisible(true);
        frame2.setLocation(650, 200);

        enterChiffres(panel1, score1, run1);
        enterChiffres(panel2, score2, run2);
    }
}

	


