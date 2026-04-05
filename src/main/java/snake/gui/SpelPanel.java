package snake.gui;

import snake.personen.Eten;
import snake.personen.Slang;
import snake.personen.Vakje;

import javax.swing.*;
import java.awt.*;

public class SpelPanel extends JPanel {
    private Slang slang;
    private Eten eten;
    private int cellGroote = 50;

    public SpelPanel(Slang slang, Eten eten) {
        this.slang = slang;
        this.eten = eten;
        setBackground(Color.WHITE);
    }

    public void update(Slang slang, Eten eten) {
        this.slang = slang;
        this.eten = eten;
        repaint();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);


        g.setColor(Color.DARK_GRAY);
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 5; y++) {
                g.drawRect(x * cellGroote, y * cellGroote, cellGroote, cellGroote);
            }
        }


        g.setColor(Color.RED);
        g.fillRect(eten.getPosX() * cellGroote, eten.getPosY() * cellGroote, cellGroote, cellGroote);


        g.setColor(Color.GREEN);
        for (Vakje vakje : slang.getLichaam()) {
            g.fillRect(vakje.getPosx() * cellGroote, vakje.getPosy() * cellGroote, cellGroote, cellGroote);
        }
    }
}

