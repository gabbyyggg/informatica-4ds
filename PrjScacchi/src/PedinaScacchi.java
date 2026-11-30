public abstract class PedinaScacchi implements isPedina {
    private final char simbolo;
    protected Posizione posizione;
    private final Colore colore;

    public PedinaScacchi(char simbolo, Posizione p, Colore colore){
        if (colore == null)
            throw new IllegalArgumentException("Colore null");

        this.simbolo = simbolo;
        this.posizione = new Posizione(p);
        this.colore = colore;
    }

    public char getSimbolo() {
        return simbolo;
    }

    public Posizione getPosizione() {
        return new Posizione(posizione);
    }

    public Colore getColore() {
        return colore;
    }

    @Override
    abstract public boolean posizioneRaggiungibile(int x, int y);

    @Override
    public void spostaX(int x) {
        posizione.setX(posizione.getX() + x);
    }

    @Override
    public void spostaY(int y) {
        posizione.setY(posizione.getY() + y);
    }

    @Override
    public void sposta(Posizione posizione) {
        posizione.setX(posizione.getX() + posizione.getX());
        posizione.setY(posizione.getY() + posizione.getY());
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " (" + posizione.getX() + ", " + posizione.getY() + ")";
    }
}
