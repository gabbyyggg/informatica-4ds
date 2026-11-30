public class Regina extends PedinaScacchi {
    public Regina(Posizione p, Colore colore) {
        super('♕', p, colore);
    }
    @Override
    public boolean posizioneRaggiungibile(int x, int y) {
        boolean res = false;
        int sX = Math.abs(posizione.getX() - x);
        int sY = Math.abs(posizione.getY() - y);

        if (x >= 0 && x <= 7 && y >= 0 && y <= 7) {
            if (sX != 0 || sY != 0) {
                if (sX == sY || x == posizione.getX() || y == posizione.getY()) {
                    res = true;
                }
            }
        }
        return res;
    }
}
