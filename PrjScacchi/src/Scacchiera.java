public class Scacchiera {
    private PedinaScacchi[][] scacchiera;
    private final int DIM = 8;
    public Scacchiera(PedinaScacchi[][] scacchiera) {
        this.scacchiera = scacchiera;

    }

    public String mostraScacchiera(){
        String res = "";
        for (int i = 0; i < DIM; i++) {
            for (int j = 0; j < DIM; j++) {
                if (scacchiera[i][j] != null) {
                    res+= scacchiera[i][j].getSimbolo() + "\t";
                } else {
                    res += "-\t";
                }
            }
            res += "\n";
        }
        return res;
    }



}
