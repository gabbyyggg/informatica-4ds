public class Regina extends Elemento{
    public Regina(Posizione p) {
        super('♕', p);
    }
    @Override
    public boolean posizioneRaggiungibile(int x, int y) {
        boolean res = false;
        int sX = Math.abs(p.getX() - x);
        int sY = Math.abs(p.getY() - y);

        if (x >= 0 && x <= 7 && y >= 0 && y <= 7) {
            if (sX != 0 || sY != 0) {
                if (sX == sY || x == p.getX() || y == p.getY()) {
                    res = true;
                }
            }
        }
        return res;
    }
}
