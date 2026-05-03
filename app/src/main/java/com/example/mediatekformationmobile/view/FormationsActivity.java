package com.example.mediatekformationmobile.view;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mediatekformationmobile.R;
import com.example.mediatekformationmobile.contract.IFormationsView;
import com.example.mediatekformationmobile.model.Formation;
import com.example.mediatekformationmobile.presenter.FormationsPresenter;

import java.util.List;

/**
 * Activity pour afficher la liste des formations
 */
public class FormationsActivity extends AppCompatActivity implements IFormationsView {

    public static final String EXTRA_AFFICHER_FAVORIS = "afficherFavoris";

    private FormationsPresenter presenter;
    private EditText txtFiltre;
    private Button btnFiltrer;
    private RecyclerView lstFormations;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_formations);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();
    }

    /**
     * Traitements nécessaires dès la création de l'activity
     */
    private void init(){
        chargeObjetsGraphiques();
        presenter = new FormationsPresenter(this, getApplicationContext());
        btnFiltrer.setOnClickListener(v -> presenter.filtrerFormations(txtFiltre.getText().toString()));
        boolean afficherFavoris = getIntent().getBooleanExtra(EXTRA_AFFICHER_FAVORIS, false);
        presenter.chargerFormations(afficherFavoris);
    }

    /**
     * Récupération des objets graphiques.
     */
    private void chargeObjetsGraphiques() {
        txtFiltre = findViewById(R.id.txtFiltre);
        btnFiltrer = findViewById(R.id.btnFiltrer);
        lstFormations = findViewById(R.id.lstFormations);
        lstFormations.setLayoutManager(new LinearLayoutManager(FormationsActivity.this));
    }

    /**
     * Méthode permettant le transfert de la liste des formations pour affichage
     *
     * @param formations
     */
    @Override
    public void afficherListe(List<Formation> formations) {
        if (formations != null){
            FormationListAdapter adapter = new FormationListAdapter(
                    formations,
                    FormationsActivity.this,
                    presenter::basculerFavori
            );
            lstFormations.setAdapter(adapter);
        }
    }

    /**
     * Méthode permettant le transfert d'une formation vers une activity
     *
     * @param formation
     */
    @Override
    public void transfertFormation(Formation formation) {
        Intent intent = new Intent(FormationsActivity.this, UneFormationActivity.class);
        intent.putExtra("formation", formation);
        startActivity(intent);
    }

    /**
     * Méthode permettant d'afficher un message de type Toast
     *
     * @param message
     */
    @Override
    public void afficherMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
