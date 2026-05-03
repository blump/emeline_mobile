package com.example.mediatekformationmobile.presenter;

import android.content.Context;

import com.example.mediatekformationmobile.api.HelperApi;
import com.example.mediatekformationmobile.api.ICallbackApi;
import com.example.mediatekformationmobile.contract.IFormationsView;
import com.example.mediatekformationmobile.model.Formation;
import com.example.mediatekformationmobile.repository.FavorisRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * 'presenter dédié' à la vue qui affiche la liste des formations (FormationsActivity)
 */
public class FormationsPresenter {
    private IFormationsView vue;
    private FavorisRepository favorisRepository;
    private List<Formation> formations = new ArrayList<>();
    private String filtre = "";
    private boolean afficherUniquementFavoris;

    /**
     * Constructeur : valorise la propriété qui permet d'accéder à la vue
     * @param vue vue qui affiche la liste
     * @param context contexte Android utilisé pour la base locale
     */
    public FormationsPresenter(IFormationsView vue, Context context){
        this.vue = vue;
        this.favorisRepository = new FavorisRepository(context);
    }

    /**
     * Récupère les formations de la BDD distante et les envoie à la vue
     *
     * @param afficherUniquementFavoris vrai pour afficher seulement les favoris
     */
    public void chargerFormations(boolean afficherUniquementFavoris) {
        this.afficherUniquementFavoris = afficherUniquementFavoris;
        // sollicite l'api et récupère la réponse
        HelperApi.call(HelperApi.getApi().getFormations(), new ICallbackApi<List<Formation>>(){
            @Override
            public void onSuccess(List<Formation> result) {
                if(result != null && !result.isEmpty()){
                    formations = result;
                    Collections.sort(formations, (p1, p2) -> comparerDatesDesc(p1.getPublishedAt(), p2.getPublishedAt()));
                    favorisRepository.synchroniserFavoris(formations);
                    afficherListeFiltree();
                }else{
                    vue.afficherMessage("échec chargement formations");
                }
            }
            @Override
            public void onError() {
                vue.afficherMessage("échec chargement formations");
            }
        });
    }

    /**
     * Applique le filtre saisi dans la vue.
     *
     * @param filtre texte recherché dans le titre
     */
    public void filtrerFormations(String filtre) {
        this.filtre = filtre == null ? "" : filtre;
        afficherListeFiltree();
    }

    /**
     * Ajoute ou retire une formation des favoris, puis actualise la liste affichée.
     *
     * @param formation formation concernée
     */
    public void basculerFavori(Formation formation) {
        favorisRepository.basculerFavori(formation);
        afficherListeFiltree();
    }

    /**
     * Demnde de transfert de la formation vers une autre activity
     * @param formation
     */
    public void transfertFormation(Formation formation){
        vue.transfertFormation(formation);
    }

    private void afficherListeFiltree() {
        List<Formation> formationsFiltrees = new ArrayList<>();
        for (Formation formation : formations) {
            if ((!afficherUniquementFavoris || formation.isFavori()) && formation.contientTitre(filtre)) {
                formationsFiltrees.add(formation);
            }
        }
        vue.afficherListe(formationsFiltrees);
    }

    private int comparerDatesDesc(Date date1, Date date2) {
        if (date1 == null && date2 == null) {
            return 0;
        }
        if (date1 == null) {
            return 1;
        }
        if (date2 == null) {
            return -1;
        }
        return date2.compareTo(date1);
    }
}
