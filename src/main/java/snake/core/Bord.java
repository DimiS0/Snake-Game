package snake.core;

import snake.personen.Eten;
import snake.personen.Slang;
import snake.personen.Vakje;

public class Bord {
   private int hoogte = 5;
    private int breedte = 10;
    private String [][] speelBord = new String[hoogte][breedte];
    private Slang slang;
    private Eten eten;
    private Vakje vakje;

    public Bord(Slang slang, Eten eten) {
        this.slang = slang;
        this.eten = eten;

    }
    public int getHoogte() {
        return hoogte;
    }
    public int getBreedte() {
        return breedte;
    }
    public void MaakSpeelBord(){
      for (int i = 0; i<hoogte; i++) {
          for (int j = 0; j < breedte; j++) {
              speelBord[i][j] = ".";
          }
      }
        speelBord[eten.getPosY()][eten.getPosX()] = "E";

              for (Vakje v : slang.getLichaam()){
                  speelBord[v.getPosy()][v.getPosx()] = "S";
              }


        for (int i = 0; i < hoogte; i++) {
            for (int j = 0; j < breedte; j++) {
                System.out.print(speelBord[i][j] + " ");
            }
            System.out.println();
        }
    }
}


