package snake.personen;

public class Vakje {
 private String typeVakje;
 private String eersteVakje;

 private int posx = 0;
 private int posy= 0;

 private objectstaat objectstaat;

    public Vakje (int posx, int posy){
        this.posx = posx;
        this.posy = posy;
    }
    public void setEersteVakje(){
        this.eersteVakje = eersteVakje;
    }
    public String getEersteVakje(){
        return eersteVakje;
    }
    public int getPosx(){
        return posx;
    }
    public int getPosy(){
        return posy;
    }
    public void setPosX(int posx){
        this.posx = posx;
    }
    public void setPosY(int posy){
        this.posy = posy;
    }
}
