public class Cavallo extends Elemento{
    public Cavallo(Posizione p) {
        super('♘', p);
    }


    @Override
    public boolean posizioneRaggiungibile(int x, int y){
        boolean res = false;
        if(x >= 0 && x <= 7 && y >= 0 && y <= 7){
            if(Math.abs(x - p.getX()) == 1 && Math.abs(y - p.getY()) == 2){
                res = true;
            }
            if(Math.abs(y - p.getY()) == 1 && Math.abs(x - p.getX()) == 2){
                res = true;
            }
        }
        return res;
    }
}
