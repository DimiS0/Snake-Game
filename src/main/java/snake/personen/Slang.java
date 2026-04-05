package snake.personen;

import java.util.ArrayList;

public class Slang extends objectstaat {
    private ArrayList<Vakje> lichaam = new ArrayList<>();


    public Slang(Vakje vakje, int posx, int posy){
        super(vakje, posx, posy);
        lichaam.add(new Vakje(0, 0));
    }

    public ArrayList<Vakje> getLichaam (){
            return lichaam;
    }

    public void slangBewegen(String richting){
        Vakje hoofd = lichaam.get(0);

        if (richting.equalsIgnoreCase("links")){
            lichaam.add(0,new Vakje(hoofd.getPosx()-1,hoofd.getPosy()));
            lichaam.remove(lichaam.size()-1);
        }

        if (richting.equalsIgnoreCase("Rechts")){
            lichaam.add(0,new Vakje(hoofd.getPosx()+1,hoofd.getPosy()));
            lichaam.remove(lichaam.size()-1);
        }
        if (richting.equalsIgnoreCase("Onder")){
            lichaam.add(0,new Vakje(hoofd.getPosx(), hoofd.getPosy()+1));
            lichaam.remove(lichaam.size()-1);
        }

        if (richting.equalsIgnoreCase("Boven")){
            lichaam.add(0,new Vakje(hoofd.getPosx(),hoofd.getPosy()-1));
            lichaam.remove(lichaam.size()-1);
        }


    }
}
