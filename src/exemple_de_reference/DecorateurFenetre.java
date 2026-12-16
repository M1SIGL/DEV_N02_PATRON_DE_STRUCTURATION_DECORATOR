package exemple_de_reference;

public abstract class DecorateurFenetre implements Fenetre {
    protected Fenetre fenetreDecoree;

    public DecorateurFenetre(Fenetre fenetre) {
        this.fenetreDecoree = fenetre;
    }

    @Override
    public void dessiner() {
        if (fenetreDecoree != null) {
            fenetreDecoree.dessiner();
        }
    }

    @Override
    public void decrire() {
        if (fenetreDecoree != null) {
            fenetreDecoree.decrire();
        }
    }
}
