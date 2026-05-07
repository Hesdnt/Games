public class Naga extends Musuh {

    public Naga() {
        super("Shenlong JMK 48", 500);
    }

    @Override
    public void serangPemain() {
        System.out.println(this.namaMusuh + " Menghembuskan Cipratan Becek Yang Menghanyutkan! Player -50 HP");
    }

    @Override
    public void suara(){
        System.out.println("Kuuks" );
    }
}