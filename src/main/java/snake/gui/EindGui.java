package snake.gui;

import snake.config.SpelTimer;
import snake.core.Bord;
import snake.core.SlangHoofdProgramma;
import snake.personen.Eten;
import snake.personen.Slang;

import javax.swing.*;
import java.awt.*;

public class EindGui {
    private JFrame eindFrame;
    private JPanel eindScherm;
    private JLabel eindStatus;
    private JLabel eindTijd;
    private JButton quit;
    private JButton retry;
    private SpelTimer spelTimer;

    public EindGui(SlangHoofdProgramma slangHoofdProgramma, Bord bord, Slang slang, String richting, Eten eten, Startergui startergui, SpelTimer spelTimer, SettingsGui settingsGui, EindGui eindGui){
        this.spelTimer = spelTimer;
        eindFrame = new JFrame("Eind Status");
        eindScherm = new JPanel(new GridBagLayout());
        eindStatus = new JLabel();
        eindTijd = new JLabel();
        retry = new JButton("Retry");
        quit = new JButton("Quit");
        eindFrame.setSize(600,800);
        eindFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        eindFrame.setResizable(false);
        eindFrame.setVisible(false);
        eindFrame.add(eindScherm);

        Dimension knopgrootte = new Dimension(200,30);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10,10,5,10);
        eindStatus.setFont(new Font("Arial",Font.BOLD,20));
        eindStatus.setText("Game over! je score is: "+ slangHoofdProgramma.getScore());
        eindScherm.add(eindStatus, gbc);

        GridBagConstraints gbc2 = new GridBagConstraints();
        gbc2.gridx = 0;
        gbc2.gridy = 1;
        gbc2.insets = new Insets(1,10,5,10);
        eindTijd.setFont(new Font("Arial",Font.BOLD,10));
        eindTijd.setText("");
        eindScherm.add(eindTijd, gbc2);

        GridBagConstraints gbc3 = new GridBagConstraints();
        gbc3.gridx = 0;
        gbc3.gridy = 2;
        gbc3.insets = new Insets(10,10,10,10);
        retry.setPreferredSize(knopgrootte);
        eindScherm.add(retry, gbc3);

        GridBagConstraints gbc4 = new GridBagConstraints();
        gbc4.gridx = 0;
        gbc4.gridy = 3;
        gbc4.insets = new Insets(5,10,10,10);
        quit.setPreferredSize(knopgrootte);
        eindScherm.add(quit, gbc4);

        retry.addActionListener(e -> {
            eindFrame.setVisible(false);
            slangHoofdProgramma.reset();
            startergui.StartGui();

        });

        quit.addActionListener(e -> {
            System.exit(0);
        });
    }
    public void startEndGui(Startergui startergui,SlangHoofdProgramma slangHoofdProgramma){
        eindStatus.setText("Game over! je score is: " + slangHoofdProgramma.getScore());
        eindTijd.setText("Tijd: "+spelTimer.getTijd());
        eindFrame.setVisible(true);
    }

}
