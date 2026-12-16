package exemple_de_reference;

public class DecorateurDimLuminosite extends DecorateurFenetre {
    public DecorateurDimLuminosite(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        diminuerLuminosite();
    }

    @Override
    public void decrire() {
        super.decrire();
        System.out.println("+ luminosité diminuée");
    }

    public void diminuerLuminosite() {
        System.out.println("Diminution de la luminosité de la fenêtre.");
    }
}
