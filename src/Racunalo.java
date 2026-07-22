public class Racunalo {
    private String nazivProcesora;
    private int ramMemorija;   // u MB
    private int tvrdiDisk;     // u GB
    private boolean upaljeno;

    public Racunalo(String nazivProcesora, int ramMemorija, int tvrdiDisk) {
        this.nazivProcesora = nazivProcesora;
        this.ramMemorija = ramMemorija;
        this.tvrdiDisk = tvrdiDisk;
        this.upaljeno = false;          // koje je razumno POČETNO stanje?
    }

    public void upali() {
        if (upaljeno) {
            System.out.println("Računalo je već upaljeno!");
        } else {
            System.out.println("Računalo se pali");
            upaljeno = true;
        }
    }

    public void ugasi() {
        if (upaljeno) {
            System.out.println("Računalo se gasi");
            upaljeno = false;
        } else {
            System.out.println("Računalo je već ugašeno!");
        }
    }

    public void instalacijaPrograma(String nazivPrograma) {
        if (upaljeno) {
            System.out.println("Instaliram program: " + nazivPrograma);
        } else {
            System.out.println("Ne mogu instalirati, računalo je ugašeno!");
        }
    }
}