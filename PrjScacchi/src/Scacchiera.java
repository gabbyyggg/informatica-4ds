public class Scacchiera {
    private Elemento[][] scacchiera;
    private final int DIM = 8;
    public Scacchiera(Elemento[][] scacchiera) {
        this.scacchiera = scacchiera;

    }

    public String mostraScacchiera(){
        String res = "";
        for (int i = 0; i < DIM; i++) {
            for (int j = 0; j < DIM; j++) {
                if (scacchiera[i][j] != null) {
                    res += scacchiera[i][j].getSimbolo() + " ";
                } else {
                    res += "- ";
                }
            }
            res += "\n";
        }
        return res;
    }



}
