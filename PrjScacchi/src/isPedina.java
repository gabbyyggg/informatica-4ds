public interface isPedina {
    boolean posizioneRaggiungibile(int x, int y);
    void spostaX(int x);
    void spostaY(int y);
    void sposta(Posizione posizione);
    Colore getColore();
    Posizione getPosizione();
}
