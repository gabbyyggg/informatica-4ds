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
                res += scacchiera[i][j] + " ";
            }
            res += "\n";
        }
        return res;
    }

    private int[] cercaElemento(){
        int i = 0;
        int j = 0;
        int res = -1;
        while(i < dX && res == -1){
            while()
        }

    }


}
