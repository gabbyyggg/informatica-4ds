public class Alfiere extends Elemento{
    public Alfiere(Posizione p) {
        super('♗', p);
    }
    @Override
    public boolean posizioneRaggiungibile(int x, int y){
        boolean res = false;
        if(x >= 0 && x <= 7 && y >= 0 && y <= 7) {
            if (Math.abs(p.getX() - x) == Math.abs(p.getY() - y) && x != p.getX()) {
                res = true;
            }
        }
        return res;
    }
}
