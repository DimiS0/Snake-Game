package snake.gui;

import snake.config.SpelSound;
import snake.config.SpelTimer;
import snake.core.Bord;
import snake.core.SlangHoofdProgramma;
import snake.personen.Eten;
import snake.personen.Slang;

import javax.swing.*;
import java.awt.*;

public class BeginGui {
    private JFrame frame;
    private JPanel panel;
    private JLabel text;
    private JButton spelen;
    private JButton settings;
    private JButton quit;
    private SettingsGui settingsGui;


    public BeginGui(SlangHoofdProgramma slangHoofdProgramma, Bord bord, Slang slang, String richting, Eten eten, Startergui startergui, SpelTimer spelTimer, SettingsGui settingsGui, EindGui eindGui, SpelSound spelSound) {
        frame = new JFrame("Slang spel");
        panel = new JPanel(new GridBagLayout());
        text = new JLabel();
        spelen = new JButton("Spelen");
        settings = new JButton("Settings");
        quit = new JButton("Quit");
        this.settingsGui = settingsGui;

        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(600, 800);
        frame.setResizable(false);
        frame.setVisible(true);

        frame.add(panel);

        GridBagConstraints gbc0 = new GridBagConstraints();
        Dimension knopGrootte = new Dimension(200,30);
        gbc0.gridx = 0;
        gbc0.gridy = 0;
        text.setFont(new Font("Arial", Font.BOLD,30));
        text.setText("Hungry Snake");
        gbc0.insets = new Insets(10,10,5,10);
        panel.add(text,gbc0);


        GridBagConstraints gbc1 = new GridBagConstraints();

        gbc1.gridx = 0;
        gbc1.gridy = 1;
        gbc1.insets = new Insets(10,10,5,10);
        panel.add(spelen,gbc1);
        spelen.setPreferredSize(knopGrootte);

        GridBagConstraints gbc2 = new GridBagConstraints();
        gbc2.gridx = 0;
        gbc2.gridy = 2;
        gbc2.insets = new Insets(5,10,5,10);
        panel.add(settings,gbc2);
        settings.setPreferredSize(knopGrootte);

        GridBagConstraints gbc3 = new GridBagConstraints();
        gbc3.gridx = 0;
        gbc3.gridy = 3;
        gbc3.insets = new Insets(5,10,5,10);
        panel.add(quit,gbc3);
        quit.setPreferredSize(knopGrootte);


        spelen.addActionListener(e -> {
            startergui.StartGui();
            spelTimer.timerStart(slangHoofdProgramma,bord,slang,richting, eten, startergui,settingsGui,eindGui,spelSound);
            frame.setVisible(false);

        });
        settings.addActionListener(e -> {
            this.settingsGui.startSettingGui();

        });
        quit.addActionListener(e -> {
            System.exit(0);
        });



    }
    public void beginStartGui(){
        frame.setVisible(true);

    }
}
