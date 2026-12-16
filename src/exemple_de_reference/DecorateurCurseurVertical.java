package exemple_de_reference;

public class DecorateurCurseurVertical extends DecorateurFenetre {
    public DecorateurCurseurVertical(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        dessinerCurseurVertical();
    }

    @Override
    public void decrire() {
        super.decrire();
        System.out.println("+ curseur vertical");
    }

    public void dessinerCurseurVertical() {
        System.out.println("Dessin du curseur vertical.");
    }
}
