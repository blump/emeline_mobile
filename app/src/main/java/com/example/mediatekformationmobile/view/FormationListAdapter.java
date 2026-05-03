package com.example.mediatekformationmobile.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mediatekformationmobile.R;
import com.example.mediatekformationmobile.contract.IFormationsView;
import com.example.mediatekformationmobile.model.Formation;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class FormationListAdapter extends RecyclerView.Adapter<FormationListAdapter.ViewHolder> {

    private List<Formation> formations;
    private IFormationsView vue;
    private OnFavoriClickListener favoriClickListener;

    public interface OnFavoriClickListener {
        void onFavoriClick(Formation formation);
    }

    /**
     * Constructeur : valorise les propriétés privées
     * @param formations formations à afficher
     * @param vue vue qui reçoit les demandes de navigation
     * @param favoriClickListener gestionnaire des clics sur les favoris
     */
    public FormationListAdapter(
            List<Formation> formations,
            IFormationsView vue,
            OnFavoriClickListener favoriClickListener
    ){
        this.formations = formations;
        this.vue = vue;
        this.favoriClickListener = favoriClickListener;
    }

    /**
     * Construction de la ligne
     *
     * @param parent   The ViewGroup into which the new View will be added after it is bound to
     *                 an adapter position.
     * @param viewType The view type of the new View.
     * @return A new ViewHolder that holds a View of the given view type.
     */
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context parentContext = parent.getContext();
        LayoutInflater layout = LayoutInflater.from(parentContext);
        View view = layout.inflate(R.layout.layout_liste_formation, parent, false);
        return new FormationListAdapter.ViewHolder(view);
    }

    /**
     * Remplissage de la ligne
     *
     * @param holder   The ViewHolder which should be updated to represent the contents of the
     *                 item at the given position in the data set.
     * @param position The position of the item within the adapter's data set.
     */
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Formation formation = formations.get(position);
        // récupération du titre pour l'affichage
        String title = formation.getTitle();
        holder.txtListeTitle.setText(title);
        // récupération de la date pour l'affichage
        Date publishedAt = formation.getPublishedAt();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        String dateFormatee = publishedAt == null ? "" : sdf.format(publishedAt);
        holder.txtListPublishedAt.setText(dateFormatee);
        int imageFavori = formation.isFavori() ? R.drawable.coeur_rouge : R.drawable.coeur_gris;
        holder.btnListFavori.setImageResource(imageFavori);
        holder.btnListFavori.setContentDescription(formation.isFavori() ? "Retirer des favoris" : "Ajouter aux favoris");
    }

    /**
     * Returns the total number of items in the data set held by the adapter.
     *
     * @return nombre de lignes dans la liste
     */
    @Override
    public int getItemCount() {
        return formations.size();
    }

    /**
     * Classe interne pour gérer une ligne (affichage, événements)
     */
    public class ViewHolder extends RecyclerView.ViewHolder {
        public final ImageButton btnListFavori;
        public final TextView txtListPublishedAt;
        public final TextView txtListeTitle;

        /**
         * Constructeur : crée un lien avec les objets graphiques de la ligne
         * @param itemView
         */
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtListeTitle = (TextView)itemView.findViewById(R.id.txtListTitle);
            txtListPublishedAt = (TextView)itemView.findViewById(R.id.txtListPublishedAt);
            btnListFavori = (ImageButton)itemView.findViewById(R.id.btnListFavori);
            init();
        }

        /**
         * initialisations
         */
        private void init(){
            itemView.setOnClickListener(v -> ligne_clic());
            btnListFavori.setOnClickListener(v -> btnListFavori_clic());
        }

        /**
         * Clic sur la ligne :
         * transfert de la formation vers l'activity UneFormationActivity
         */
        private void ligne_clic(){
            int position = getBindingAdapterPosition();
            if (position != RecyclerView.NO_POSITION) {
                vue.transfertFormation(formations.get(position));
            }
        }

        /**
         * Clic sur le coeur : ajout ou retrait des favoris.
         */
        private void btnListFavori_clic() {
            int position = getBindingAdapterPosition();
            if (position != RecyclerView.NO_POSITION) {
                favoriClickListener.onFavoriClick(formations.get(position));
            }
        }

    }
}
