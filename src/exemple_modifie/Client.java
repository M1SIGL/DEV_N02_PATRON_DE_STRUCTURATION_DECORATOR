package exemple_modifie;
import  exemple_de_reference.*;

public class Client {
    public static void main(String[] args) {
        Fenetre fenetreComplete = new DecorateurOmbre(
            new DecorateurBordure(
                new DecorateurTitre(
                    new DecorateurAugLuminosite(
                        new DecorateurCurseurHorizontal(
                            new DecorateurCurseurVertical(
                                new FenetreSimple()
                            )
                        )
                    ),
                    "Éditeur principal"
                ),
                "bleue"
            )
        );

        fenetreComplete.decrire();
        System.out.println("---");
        fenetreComplete.dessiner();
    }
}
