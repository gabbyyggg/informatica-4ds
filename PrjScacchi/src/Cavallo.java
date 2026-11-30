public class Cavallo extends PedinaScacchi {
    public Cavallo(Posizione p, Colore colore) {
        super('♘', p, colore);
    }


    @Override
    public boolean posizioneRaggiungibile(int x, int y){
        boolean res = false;
        if(x >= 0 && x <= 7 && y >= 0 && y <= 7){
            if(Math.abs(x - posizione.getX()) == 1 && Math.abs(y - posizione.getY()) == 2){
                res = true;
            }
            if(Math.abs(y - posizione.getY()) == 1 && Math.abs(x - posizione.getX()) == 2){
                res = true;
            }
        }
        return res;
    }
}
