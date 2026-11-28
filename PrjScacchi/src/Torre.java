public class Torre extends Elemento{
    public Torre(Posizione p) {
        super('♖', p);
    }
    @Override
    public boolean posizioneRaggiungibile(int x, int y){
        boolean res = false;
        if(x >= 0 && x <= 7 && y >= 0 && y <= 7) {
            if ((x == p.getX() || y == p.getY()) && !(x == p.getX() && y == p.getY())){
                res = true;
            }
        }
        return res;
    }

}
