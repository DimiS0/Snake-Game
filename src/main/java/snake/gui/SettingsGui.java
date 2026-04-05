package snake.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

public class SettingsGui {
    private JFrame settingsFrame;
    private JPanel settingspaneel;
    private JSlider klokSnelheid;
    private JLabel snelheidLabel;
    private JLabel control;
    private JLabel omhoogText;
    private JLabel omlaagText;
    private JLabel linksText;
    private JLabel rechtsText;
    private Map<String, Integer> controlMap = new HashMap<>();
    private JButton omhoog;
    private JButton omlaag;
    private JButton links;
    private JButton rechts;

    public int getKlokSnelheid(){
        return klokSnelheid.getValue();
    }

    public SettingsGui(Startergui startergui){
        settingsFrame = new JFrame("Settings");
        settingspaneel = new JPanel(new GridBagLayout());
        klokSnelheid = new JSlider(JSlider.HORIZONTAL,1,3,1);
        snelheidLabel = new JLabel("Snelheid");
        omhoogText = new JLabel("Omhoog");
        omlaagText = new JLabel("Omlaag");
        linksText = new JLabel("Links");
        rechtsText = new JLabel("Rechts");
        omhoog = new JButton("w");
        omlaag = new JButton("S");
        links = new JButton("a");
        rechts = new JButton("d");
        control = new JLabel("Controls");


        settingsFrame.setSize(400,325);
        settingsFrame.setDefaultCloseOperation(WindowConstants.HIDE_ON_CLOSE);
        settingsFrame.setResizable(false);
        settingsFrame.setVisible(false);
        settingsFrame.add(settingspaneel);

        Dimension knopGroote = new Dimension(200,30);
        GridBagConstraints gbc1 = new GridBagConstraints();
        gbc1.gridy = 0;
        gbc1.gridx = 0;
        snelheidLabel.setFont(new Font("Arial", Font.BOLD,20));
        gbc1.insets = new Insets(0, 10, 10, 10);
        gbc1.weighty = 1;
        gbc1.anchor = GridBagConstraints.NORTHWEST;
        gbc1.weightx = 0;
        settingspaneel.add (snelheidLabel,gbc1);



        GridBagConstraints gbc3 = new GridBagConstraints();
        gbc3.gridy = 0;
        gbc3.gridx = 1;
        gbc3.insets= new Insets(10,10,5,10);
        gbc3.weighty = 1;
        gbc3.anchor = GridBagConstraints.NORTHEAST;
        gbc3.weightx = 3;
        settingspaneel.add(klokSnelheid,gbc3);

        GridBagConstraints gbc4 = new GridBagConstraints();
        gbc4.gridy = 1;
        gbc4.gridx = 0;
        control.setFont(new Font("Arial", Font.BOLD,20));
        gbc4.insets = new Insets(10, 10, 5, 10);
        gbc4.weighty = 1;
        gbc4.anchor = GridBagConstraints.NORTHWEST;
        gbc4.weightx = 0;
        settingspaneel.add (control,gbc4);

        GridBagConstraints gbc5 = new GridBagConstraints();
        gbc5.gridy = 2;
        gbc5.gridx = 0;
        omhoogText.setFont(new Font("Arial", Font.PLAIN,15));
        gbc5.insets = new Insets(10, 10, 5, 10);
        gbc5.weighty = 1;
        gbc5.anchor = GridBagConstraints.NORTHWEST;
        gbc5.weightx = 0;
        settingspaneel.add (omhoogText,gbc5);

        GridBagConstraints gbc6 = new GridBagConstraints();
        gbc6.gridy = 2;
        gbc6.gridx = 1;
        gbc6.insets= new Insets(10,10,5,10);
        gbc6.weighty = 1;
        gbc6.anchor = GridBagConstraints.NORTHEAST;
        gbc6.weightx = 3;
        omhoog.setPreferredSize(knopGroote);
        settingspaneel.add(omhoog,gbc6);

        GridBagConstraints gbc7 = new GridBagConstraints();
        gbc7.gridy = 3;
        gbc7.gridx = 0;
        omlaagText.setFont(new Font("Arial", Font.PLAIN,15));
        gbc7.insets = new Insets(10, 10, 5, 10);
        gbc7.weighty = 1;
        gbc7.anchor = GridBagConstraints.NORTHWEST;
        gbc7.weightx = 0;
        settingspaneel.add (omlaagText,gbc7);

        GridBagConstraints gbc8 = new GridBagConstraints();
        gbc8.gridy = 3;
        gbc8.gridx = 1;
        gbc8.insets= new Insets(10,10,5,10);
        gbc8.weighty = 1;
        gbc8.anchor = GridBagConstraints.NORTHEAST;
        gbc8.weightx = 3;
        omlaag.setPreferredSize(knopGroote);
        settingspaneel.add(omlaag,gbc8);

        GridBagConstraints gbc9 = new GridBagConstraints();
        gbc9.gridy = 4;
        gbc9.gridx = 0;
        linksText.setFont(new Font("Arial", Font.PLAIN,15));
        gbc9.insets = new Insets(10, 10, 5, 10);
        gbc9.weighty = 1;
        gbc9.anchor = GridBagConstraints.NORTHWEST;
        gbc9.weightx = 0;
        settingspaneel.add (linksText,gbc9);

        GridBagConstraints gbc10 = new GridBagConstraints();
        gbc10.gridy = 4;
        gbc10.gridx = 1;
        gbc10.insets= new Insets(10,10,5,10);
        gbc10.weighty = 1;
        gbc10.anchor = GridBagConstraints.NORTHEAST;
        gbc10.weightx = 3;
        links.setPreferredSize(knopGroote);
        settingspaneel.add(links,gbc10);

        GridBagConstraints gbc11 = new GridBagConstraints();
        gbc11.gridy = 5;
        gbc11.gridx = 0;
        rechtsText.setFont(new Font("Arial", Font.PLAIN,15));
        gbc11.insets = new Insets(10, 10, 5, 10);
        gbc11.weighty = 1;
        gbc11.anchor = GridBagConstraints.NORTHWEST;
        gbc11.weightx = 0;
        settingspaneel.add (rechtsText,gbc11);

        GridBagConstraints gbc12 = new GridBagConstraints();
        gbc12.gridy = 5;
        gbc12.gridx = 1;
        gbc12.insets= new Insets(10,10,5,10);
        gbc12.weighty = 1;
        gbc12.anchor = GridBagConstraints.NORTHEAST;
        gbc12.weightx = 3;
        rechts.setPreferredSize(knopGroote);
        settingspaneel.add(rechts,gbc12);



        Hashtable<Integer, JLabel> labels = new Hashtable<>();
        labels.put(1, new JLabel("1x"));
        labels.put(2, new JLabel("2x"));
        labels.put(3, new JLabel("3x"));

        klokSnelheid.setLabelTable(labels);
        klokSnelheid.setPaintLabels(true);
        klokSnelheid.setPaintTicks(true);
        klokSnelheid.setMajorTickSpacing(1);

        klokSnelheid.addChangeListener(e -> {

        });

        controlMap.put("omhoog", KeyEvent.VK_W);
        controlMap.put("omlaag", KeyEvent.VK_S);
        controlMap.put("links", KeyEvent.VK_A);
        controlMap.put("rechts", KeyEvent.VK_D);

        omhoog.addActionListener(e -> {
            omhoog.setText("...");
            omhoog.addKeyListener(new KeyAdapter() {
                public void keyPressed(KeyEvent e) {
                    if(controlMap.containsValue(e.getKeyCode())){
                        JOptionPane.showMessageDialog(null, "de Key wordt al gebruikt!!, Foutmelding");
                    } else
                        controlMap.put("omhoog",e.getKeyCode());
                    omhoog.setText(KeyEvent.getKeyText(e.getKeyCode()));
                    omhoog.removeKeyListener(this);

                }
            });
        });
        omlaag.addActionListener(e -> {
            omlaag.setText("...");
            omlaag.addKeyListener(new KeyAdapter() {
                public void keyPressed(KeyEvent e) {
                    if(controlMap.containsValue(e.getKeyCode())){
                        JOptionPane.showMessageDialog(null, "de Key wordt al gebruikt!!, Foutmelding");
                    } else
                        controlMap.put("omlaag",e.getKeyCode());
                        omlaag.setText(KeyEvent.getKeyText(e.getKeyCode()));
                    omlaag.removeKeyListener(this);
                }
            });
        });

        links.addActionListener(e -> {
            links.setText("...");
            links.addKeyListener(new KeyAdapter() {
                public void keyPressed(KeyEvent e) {
                    if(controlMap.containsValue(e.getKeyCode())){
                        JOptionPane.showMessageDialog(null, "de Key wordt al gebruikt!!, Foutmelding");
                    } else
                        controlMap.put("links",e.getKeyCode());
                        links.setText(KeyEvent.getKeyText(e.getKeyCode()));
                    links.removeKeyListener(this);
                }
            });
        });

        rechts.addActionListener(e -> {
            rechts.setText("...");
            rechts.addKeyListener(new KeyAdapter() {
                public void keyPressed(KeyEvent e) {
                    if(controlMap.containsValue(e.getKeyCode())){
                        JOptionPane.showMessageDialog(null, "de Key wordt al gebruikt!!, Foutmelding");
                    } else
                        controlMap.put("rechts",e.getKeyCode());
                        rechts.setText(KeyEvent.getKeyText(e.getKeyCode()));
                    rechts.removeKeyListener(this);
                }
            });
        });
    }
    public void startSettingGui(){
        settingsFrame.setVisible(true);
    }
    public Map<String,Integer> getControlMap(){
        return controlMap;
    }
}
