public class Torre extends PedinaScacchi {
    public Torre(Posizione p, Colore colore) {
        super('♖', p, colore);
    }
    @Override
    public boolean posizioneRaggiungibile(int x, int y){
        boolean res = false;
        if(x >= 0 && x <= 7 && y >= 0 && y <= 7) {
            if ((x == posizione.getX() || y == posizione.getY()) && !(x == posizione.getX() && y == posizione.getY())){
                res = true;
            }
        }
        return res;
    }

}
