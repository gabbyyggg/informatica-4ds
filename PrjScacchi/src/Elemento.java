public class Elemento {
    private char simbolo;
    protected Posizione p;

    public Elemento(char simbolo, Posizione p){
        this.simbolo = simbolo;
        this.p = new Posizione(p);
    }

    public char getSimbolo() {
        return simbolo;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " (" + p.getX() + ", " + p.getY() + ")";
    }

    public boolean posizioneRaggiungibile(int x, int y){
        return false;
    }




}
