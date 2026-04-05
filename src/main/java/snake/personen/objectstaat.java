package snake.personen;

abstract class objectstaat {
    private Vakje vakje;
    private int posX;
    private int posY;


    public objectstaat(Vakje vakje, int posx, int posy) {
        this.vakje = vakje;
        this.posX = posX;
        this.posY = posY;
    }
    public void setPosX(int posX){ this.posX = posX; }
    public void setPosY(int posY){ this.posY = posY; }
    public int getPosX(){ return posX; }
    public int getPosY(){ return posY; }
}
