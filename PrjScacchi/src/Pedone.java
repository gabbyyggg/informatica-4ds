public class Pedone extends Elemento {

    public Pedone(Posizione p) {
        super('♙', p);
    }

    @Override
    public boolean posizioneRaggiungibile(int x, int y) {
        boolean res = false;
        if(x >= 0 && x <= 7 && y >= 0 && y <= 7) {
            if (x == p.getX() && y == (p.getY() + 1)) {
                res = true;
            }
        }
        return res;
    }
}

