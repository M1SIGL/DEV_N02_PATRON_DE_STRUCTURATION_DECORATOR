package exemple_modifie;
import exemple_de_reference.*;

public class DecorateurTitre extends DecorateurFenetre {
    private String titre;

    public DecorateurTitre(Fenetre fenetre, String titre) {
        super(fenetre);
        this.titre = titre;
    }

    @Override
    public void dessiner() {
        super.dessiner();
        dessinerBarreTitre();
    }

    @Override
    public void decrire() {
        super.decrire();
        System.out.println("+ barre de titre : \"" + titre + "\"");
    }

    public void dessinerBarreTitre() {
        System.out.println("Affichage de la barre de titre : " + titre + ".");
    }
}
