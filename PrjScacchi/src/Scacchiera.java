public class Scacchiera {
    private Elemento[][] scacchiera;
    private int dX;
    private int dY;

    public Scacchiera(Elemento[][] scacchiera, int dX, int dY) {
        this.scacchiera = scacchiera;
        this.dX = dX;
        this.dY = dY;
    }

    public String mostraScacchiera(){
        String res = "";
        for (int i = 0; i < dX; i++) {
            for (int j = 0; j < dY; j++) {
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
