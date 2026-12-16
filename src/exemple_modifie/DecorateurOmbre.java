package exemple_modifie;
import  exemple_de_reference.*;
public class DecorateurOmbre extends DecorateurFenetre {
    public DecorateurOmbre(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        ajouterOmbre();
    }

    @Override
    public void decrire() {
        super.decrire();
        System.out.println("+ ombre portée");
    }

    public void ajouterOmbre() {
        System.out.println("Ajout d'une ombre portée sous la fenêtre.");
    }
}
