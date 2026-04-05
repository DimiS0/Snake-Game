package snake.config;

import snake.core.Bord;
import snake.core.SlangHoofdProgramma;
import snake.gui.EindGui;
import snake.gui.SettingsGui;
import snake.gui.Startergui;
import snake.personen.Eten;
import snake.personen.Slang;

import javax.sound.sampled.*;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class SpelSound implements LineListener{
    private Clip clip;

    public SpelSound(SlangHoofdProgramma slangHoofdProgramma, Bord bord, Slang slang, String richting, Eten eten, Startergui startergui, SpelTimer spelTimer, SettingsGui settingsGui, EindGui eindGui){


    }
    public void speelSound2(){
        try {

            if ((clip == null) || (!clip.isActive())) {
                InputStream geluidIS = getClass().getResourceAsStream("/Sound/eatingSound.wav");
                AudioInputStream soundIn = AudioSystem.getAudioInputStream(new BufferedInputStream(geluidIS));

                AudioFormat format = soundIn.getFormat();
                DataLine.Info info = new DataLine.Info(Clip.class, format);

                clip = (Clip) AudioSystem.getLine(info);
                clip.open(soundIn);
                clip.start();
                clip.addLineListener(this);
            }

        }  catch (UnsupportedAudioFileException e) {
            throw new RuntimeException(e);

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (LineUnavailableException e) {
            throw new RuntimeException(e);
        }
    }
    public void speelSound(){
        try {

            if ((clip == null) || (!clip.isActive())) {
                InputStream geluidIS = getClass().getResourceAsStream("/Sound/wallSmash.wav");
                AudioInputStream soundIn = AudioSystem.getAudioInputStream(new BufferedInputStream(geluidIS));

                AudioFormat format = soundIn.getFormat();
                DataLine.Info info = new DataLine.Info(Clip.class, format);

                clip = (Clip) AudioSystem.getLine(info);
                clip.open(soundIn);
                clip.start();
                clip.addLineListener(this);
            }

        }  catch (UnsupportedAudioFileException e) {
            throw new RuntimeException(e);

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (LineUnavailableException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(LineEvent event) {
    if (event.getType().equals(LineEvent.Type.STOP)) {
        clip.removeLineListener(this);
        clip.close();
         }
    }
}
