public class Main {
    public static void main(String[] args) {
        PedinaScacchi[][] griglia = new PedinaScacchi[8][8];

        griglia[0][0] = new Torre(new Posizione(0, 0), Colore.BIANCO);
        griglia[0][1] = new Cavallo(new Posizione(1, 0), Colore.BIANCO);
        griglia[0][2] = new Alfiere(new Posizione(2, 0), Colore.BIANCO);
        griglia[0][3] = new Regina(new Posizione(3, 0), Colore.BIANCO);
        griglia[0][4] = new Re(new Posizione(4, 0), Colore.BIANCO);
        griglia[0][5] = new Alfiere(new Posizione(5, 0), Colore.BIANCO);
        griglia[0][6] = new Cavallo(new Posizione(6, 0), Colore.BIANCO);
        griglia[0][7] = new Torre(new Posizione(7, 0), Colore.BIANCO);

        for (int i = 0; i < 8; i++) {
            griglia[1][i] = new Pedone(new Posizione(i, 1), Colore.BIANCO);
        }

        Scacchiera s = new Scacchiera(griglia);
        System.out.println(s.mostraScacchiera());

        System.out.println("Pedone (0,1) -> (0,2): " + griglia[1][0].posizioneRaggiungibile(0, 2));
        System.out.println("Pedone (0,1) -> (1,2): " + griglia[1][0].posizioneRaggiungibile(1, 2));

        System.out.println("Torre (0,0) -> (0,5): " + griglia[0][0].posizioneRaggiungibile(0, 5));
        System.out.println("Torre (0,0) -> (0,0): " + griglia[0][0].posizioneRaggiungibile(0, 0));
        System.out.println("Torre (0,0) -> (2,2): " + griglia[0][0].posizioneRaggiungibile(2, 2));

        System.out.println("Cavallo (1,0) -> (2,2): " + griglia[0][1].posizioneRaggiungibile(2, 2));
        System.out.println("Cavallo (1,0) -> (3,1): " + griglia[0][1].posizioneRaggiungibile(3, 1));
        System.out.println("Cavallo (1,0) -> (1,2): " + griglia[0][1].posizioneRaggiungibile(1, 2));

        System.out.println("Alfiere (2,0) -> (5,3): " + griglia[0][2].posizioneRaggiungibile(5, 3));
        System.out.println("Alfiere (2,0) -> (2,0): " + griglia[0][2].posizioneRaggiungibile(2, 0));
        System.out.println("Alfiere (2,0) -> (2,4): " + griglia[0][2].posizioneRaggiungibile(2, 4));

        System.out.println("Regina (3,0) -> (7,0): " + griglia[0][3].posizioneRaggiungibile(7, 0));
        System.out.println("Regina (3,0) -> (6,3): " + griglia[0][3].posizioneRaggiungibile(6, 3));
        System.out.println("Regina (3,0) -> (4,2): " + griglia[0][3].posizioneRaggiungibile(4, 2));

        System.out.println("Re (4,0) -> (4,1): " + griglia[0][4].posizioneRaggiungibile(4, 1));
        System.out.println("Re (4,0) -> (5,1): " + griglia[0][4].posizioneRaggiungibile(5, 1));
        System.out.println("Re (4,0) -> (4,0): " + griglia[0][4].posizioneRaggiungibile(4, 0));
        System.out.println("Re (4,0) -> (4,3): " + griglia[0][4].posizioneRaggiungibile(4, 3));
    }
}