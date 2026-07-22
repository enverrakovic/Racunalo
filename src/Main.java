public class Main {
    public static void main(String[] args) {
        Racunalo racunalo = new Racunalo("Intel i7", 2, 3);

        racunalo.upali();
        racunalo.upali();                          // namjerno pozovi DRUGI put — testira "guard"
        racunalo.instalacijaPrograma("Run");
        racunalo.ugasi();
        racunalo.instalacijaPrograma("Install");         // namjerno na ugašenom — treba odbiti
    }
}