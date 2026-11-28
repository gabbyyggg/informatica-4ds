public class Re extends Elemento{
    public Re(Posizione p) {
        super('♔', p);
    }
    @Override
    public boolean posizioneRaggiungibile(int x, int y){
        int sX, sY;
        boolean res = false;
        sX = Math.abs(p.getX() - x);
        sY = Math.abs(p.getY() - y);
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
