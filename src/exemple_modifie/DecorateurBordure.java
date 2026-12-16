package exemple_modifie;
import  exemple_de_reference.*;

public class DecorateurBordure extends DecorateurFenetre {
    private String couleur;

    public DecorateurBordure(Fenetre fenetre, String couleur) {
        super(fenetre);
        this.couleur = couleur;
    }

    @Override
    public void dessiner() {
        super.dessiner();
        dessinerBordure();
    }

    @Override
    public void decrire() {
        super.decrire();
        System.out.println("+ bordure (" + couleur + ")");
    }

    public void dessinerBordure() {
        System.out.println("Dessin d'une bordure de couleur " + couleur + ".");
    }
}
