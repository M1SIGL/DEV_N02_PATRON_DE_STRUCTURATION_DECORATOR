package exemple_de_reference;

public class DecorateurCurseurHorizontal extends DecorateurFenetre {
    public DecorateurCurseurHorizontal(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        dessinerCurseurHorizontal();
    }

    @Override
    public void decrire() {
        super.decrire();
        System.out.println("+ curseur horizontal");
    }

    public void dessinerCurseurHorizontal() {
        System.out.println("Dessin du curseur horizontal.");
    }
}
