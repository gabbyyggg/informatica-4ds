public class Alfiere extends PedinaScacchi {
    public Alfiere(Posizione p, Colore colore) {
        super('♗', p, colore);
    }
    @Override
    public boolean posizioneRaggiungibile(int x, int y){
        boolean res = false;
        if(x >= 0 && x <= 7 && y >= 0 && y <= 7) {
            if (Math.abs(posizione.getX() - x) == Math.abs(posizione.getY() - y) && x != posizione.getX()) {
                res = true;
            }
        }
        return res;
    }
}
