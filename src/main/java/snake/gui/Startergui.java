package snake.gui;

import snake.core.Bord;
import snake.core.SlangHoofdProgramma;
import snake.personen.Eten;
import snake.personen.Slang;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Startergui {

    private JFrame frame;
    private JPanel panel;
    private String richting = "";
    private SpelPanel spelPanel;


    public Startergui(SlangHoofdProgramma programma, Slang slang, Eten eten, SettingsGui settingsGui) {
        frame = new JFrame("Slangen spel");
        spelPanel = new SpelPanel(slang, eten);

        panel = new JPanel();

        frame.add(spelPanel, BorderLayout.CENTER);

        frame.addKeyListener(new KeyAdapter() {
            public void keyPressed (KeyEvent e){
                if(e.getKeyCode() == settingsGui.getControlMap().get("omhoog")){
                    programma.setRichting("boven");
                }
              else if(e.getKeyCode() == settingsGui.getControlMap().get("omlaag")){
                    programma.setRichting("onder");
                }
               else if(e.getKeyCode() == settingsGui.getControlMap().get("links")){
                    programma.setRichting("links");
                }
               else if(e.getKeyCode() == settingsGui.getControlMap().get("rechts")){
                    programma.setRichting("rechts");
                }

            }
        });


        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(517, 290);
        frame.setResizable(false);
        frame.setVisible(false);
    }

    public SpelPanel getSpelPanel() {
        return spelPanel;
    }
    public JFrame getFrame(){
        return frame;
    }

    public void StartGui() {
        frame.setVisible(true);
        frame.requestFocusInWindow();
    }

    public void updateBord(Bord bord, Slang slang, Eten eten) {
        spelPanel.update(slang, eten);
        frame.remove(spelPanel);
        frame.add(spelPanel, BorderLayout.CENTER);
        frame.revalidate();
        frame.repaint();
    }
}
