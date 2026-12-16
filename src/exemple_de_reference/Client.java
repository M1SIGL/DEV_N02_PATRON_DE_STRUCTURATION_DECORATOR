package exemple_de_reference;
public class Client {
    public static void main(String[] args) {
        Fenetre fenetre = new DecorateurAugLuminosite(
            new DecorateurCurseurHorizontal(
                new DecorateurCurseurVertical(
                    new FenetreSimple()
                )
            )
        );

        fenetre.decrire();
        System.out.println("---");
        fenetre.dessiner();

        System.out.println("---");
        Fenetre fenetreSombre = new DecorateurDimLuminosite(new FenetreSimple());
        fenetreSombre.decrire();
        fenetreSombre.dessiner();
    }
}
