package exemple_de_reference;

public class DecorateurAugLuminosite extends DecorateurFenetre {
    public DecorateurAugLuminosite(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        AugmenterLumosite();
    }

    @Override
    public void decrire() {
        super.decrire();
        System.out.println("+ luminosité augmentée");
    }

    public void AugmenterLumosite() {
        System.out.println("Augmentation de la luminosité de la fenêtre.");
    }
}
