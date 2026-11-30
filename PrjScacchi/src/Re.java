public class Re extends PedinaScacchi {
    public Re(Posizione p, Colore colore) {
        super('♔', p, colore);
    }
    @Override
    public boolean posizioneRaggiungibile(int x, int y){
        int sX, sY;
        boolean res = false;
        sX = Math.abs(posizione.getX() - x);
        sY = Math.abs(posizione.getY() - y);
        if(x >= 0 && x <= 7 && y >= 0 && y <= 7) {
            if (sX != 0 || sY != 0) {
                if (sX <= 1 && sY <= 1) {
                    res = true;
                }
            }
        }
        return res;
    }
    
}
