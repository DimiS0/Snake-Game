package snake.personen;

import java.util.Random;

public class Eten extends objectstaat {
    private Slang slang;

    public Eten(int breedte, int hoogte, Vakje vakje, int posx, int posy, Slang slang) {
        this.slang = slang;
        super(vakje, posx, posy);
        RandomEtenSpawn( breedte,hoogte);
    }
    public void RandomEtenSpawn(int breedte, int hoogte){
        boolean overlap = true;
        Random rand = new Random();

        while (overlap) {
            this.setPosX(rand.nextInt(breedte));
            this.setPosY(rand.nextInt(hoogte));
            overlap = false;
            for (Vakje v : slang.getLichaam()){
                if(v.getPosx()== this.getPosX() && v.getPosy() == this.getPosY()){
                    overlap = true;
                    break;
                }
            }
        }
    }
}
