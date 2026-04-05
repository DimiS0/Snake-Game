package snake.core;

import snake.config.SpelSound;
import snake.config.SpelTimer;
import snake.gui.BeginGui;
import snake.gui.EindGui;
import snake.gui.SettingsGui;
import snake.gui.Startergui;
import snake.personen.Eten;
import snake.personen.Slang;
import snake.personen.Vakje;

public class SlangHoofdProgramma {
    private boolean levend = true;
    private int score = 0;
    private String richting = "rechts";
    private Bord bord;
    private Slang slang;
    private Eten eten;
    private SpelTimer spelTimer;
    private SpelSound spelSound;
    private Vakje vakje;
    private BeginGui beginGui;
    private Startergui startergui;
    private SettingsGui settingsGui;
    private EindGui eindGui;

    public SlangHoofdProgramma() {
        this.vakje = new Vakje(0, 0);
        this.slang = new Slang(vakje, vakje.getPosx(), vakje.getPosy());
        this.eten = new Eten(10, 5, vakje, vakje.getPosx(), vakje.getPosy(),slang);
        this.bord = new Bord(slang, eten);
        this.settingsGui = new SettingsGui(startergui);
        this.startergui = new Startergui(this, slang, eten,settingsGui);
        this.spelTimer = new SpelTimer();
        this.spelSound = new SpelSound(this, bord, slang, richting, eten,startergui,spelTimer,settingsGui,eindGui);
        this.eindGui = new EindGui(this, bord, slang, richting, eten,startergui,spelTimer,settingsGui,eindGui);
        this.beginGui = new BeginGui(this, bord, slang, richting, eten,startergui,spelTimer,settingsGui,eindGui,spelSound);

    }

    public void setLevend(boolean levend) {
        this.levend = levend;
    }
    public boolean getLevend() {
        return this.levend;
    }
    public String getRichting() {
        return this.richting;
    }
    public void setRichting(String richting) {
        this.richting = richting;
    }
    public int getScore() {
        return this.score;
    }
    public void setScore(int score) {
        this.score = score;
    }

    public void start() {
        beginGui.beginStartGui();
    }

    public void reset() {
            this.score = 0;
            this.richting = "rechts";
            this.slang = new Slang(vakje, vakje.getPosx(), vakje.getPosy());
            this.eten = new Eten(10, 5, vakje, vakje.getPosx(), vakje.getPosy(), slang);
            this.bord = new Bord(slang, eten);
            startergui.updateBord(bord,slang,eten);
            spelTimer.timerStart(this,bord,slang,richting, eten, startergui,settingsGui,eindGui,spelSound);
        }
    }
