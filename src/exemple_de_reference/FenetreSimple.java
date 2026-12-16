package exemple_de_reference;

public class FenetreSimple implements Fenetre {
    @Override
    public void dessiner() {
        System.out.println("Dessin d'une fenêtre simple.");
    }

    @Override
    public void decrire() {
        System.out.println("Fenêtre simple");
    }
}
