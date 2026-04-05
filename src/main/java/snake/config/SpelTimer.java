package snake.config;

import snake.core.Bord;
import snake.core.SlangHoofdProgramma;
import snake.gui.EindGui;
import snake.gui.SettingsGui;
import snake.gui.Startergui;
import snake.personen.Eten;
import snake.personen.Slang;

import javax.swing.Timer;
public class SpelTimer {
    private Timer timer;
    private int seconden = 0;
    private int minuten = 0;
    private int uren = 0;
    private int score = 0;

    public SpelTimer() {

    }

    public String getTijd() {
        return String.format("%02d:%02d:%02d", uren, minuten, seconden);
    }


    public void timerStart(SlangHoofdProgramma slangHoofdProgramma, Bord bord, Slang slang, String richting, Eten eten, Startergui startergui, SettingsGui settingsGui, EindGui eindGui, SpelSound spelSound) {

        timer = new Timer(500 / settingsGui.getKlokSnelheid(), d -> {
            String huidigeRichting = slangHoofdProgramma.getRichting();
            slang.slangBewegen(huidigeRichting);


            if (slang.getLichaam().get(0).getPosx() < 0 || slang.getLichaam().get(0).getPosx() >= 10 ||
                    slang.getLichaam().get(0).getPosy() < 0 || slang.getLichaam().get(0).getPosy() >= 5) {
                     spelSound.speelSound();
                      timer.stop();

                Timer vertraging = new Timer(1000, e -> {
                    slangHoofdProgramma.setLevend(false);
                    startergui.getFrame().setVisible(false);
                    eindGui.startEndGui(startergui, slangHoofdProgramma);
                });

                vertraging.setRepeats(false);
                vertraging.start();
                return;
            }


            for (int i = 1; i < slang.getLichaam().size(); i++) {
                if (slang.getLichaam().get(0).getPosx() == slang.getLichaam().get(i).getPosx() &&
                        slang.getLichaam().get(0).getPosy() == slang.getLichaam().get(i).getPosy()) {

                    spelSound.speelSound();
                    timer.stop();

                    Timer vertraging = new Timer(1000, f -> {
                        slangHoofdProgramma.setLevend(false);
                        startergui.getFrame().setVisible(false);
                        eindGui.startEndGui(startergui, slangHoofdProgramma);
                    });
                    vertraging.setRepeats(false);
                    vertraging.start();
                    return;
                    }
                }


            if (slang.getLichaam().get(0).getPosx() == eten.getPosX() &&
                    slang.getLichaam().get(0).getPosy() == eten.getPosY()) {
                spelSound.speelSound2();
                    score++;
                slangHoofdProgramma.setScore(score);
                slang.getLichaam().add(slang.getLichaam().get(slang.getLichaam().size() - 1));
                eten.RandomEtenSpawn(10, 5);
            }

            startergui.getSpelPanel().repaint();
            System.out.println();
            seconden++;

            if (seconden >= 60) {
                seconden = 0;
                minuten++;
                if (minuten >= 60) {
                    minuten = 0;
                    uren++;
                }
            }
        });
        timer.start();
    }
}

