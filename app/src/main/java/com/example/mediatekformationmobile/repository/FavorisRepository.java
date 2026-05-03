package com.example.mediatekformationmobile.repository;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.mediatekformationmobile.model.Formation;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Accès à la base locale qui mémorise les identifiants des formations favorites.
 */
public class FavorisRepository extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "mediatekformationmobile.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_FAVORIS = "favoris";
    private static final String COLONNE_ID_FORMATION = "id_formation";

    public FavorisRepository(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_FAVORIS + " ("
                + COLONNE_ID_FORMATION + " INTEGER PRIMARY KEY)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FAVORIS);
        onCreate(db);
    }

    /**
     * Ajoute ou supprime une formation des favoris.
     *
     * @param formation formation modifiée
     */
    public void basculerFavori(Formation formation) {
        if (formation == null) {
            return;
        }
        if (formation.isFavori()) {
            supprimerFavori(formation.getId());
            formation.setFavori(false);
        } else {
            ajouterFavori(formation.getId());
            formation.setFavori(true);
        }
    }

    /**
     * Synchronise les favoris locaux avec les formations reçues de l'API.
     * Les favoris qui ne correspondent plus à aucune formation distante sont supprimés.
     *
     * @param formations formations disponibles dans la base distante
     */
    public void synchroniserFavoris(List<Formation> formations) {
        if (formations == null) {
            return;
        }
        Set<Integer> idsDisponibles = new HashSet<>();
        for (Formation formation : formations) {
            idsDisponibles.add(formation.getId());
        }

        Set<Integer> idsFavoris = getIdsFavoris();
        SQLiteDatabase db = getWritableDatabase();
        for (Integer idFavori : idsFavoris) {
            if (!idsDisponibles.contains(idFavori)) {
                db.delete(TABLE_FAVORIS, COLONNE_ID_FORMATION + " = ?", new String[]{String.valueOf(idFavori)});
            }
        }

        idsFavoris = getIdsFavoris();
        for (Formation formation : formations) {
            formation.setFavori(idsFavoris.contains(formation.getId()));
        }
    }

    private void ajouterFavori(int idFormation) {
        ContentValues values = new ContentValues();
        values.put(COLONNE_ID_FORMATION, idFormation);
        getWritableDatabase().insertWithOnConflict(TABLE_FAVORIS, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    private void supprimerFavori(int idFormation) {
        getWritableDatabase().delete(
                TABLE_FAVORIS,
                COLONNE_ID_FORMATION + " = ?",
                new String[]{String.valueOf(idFormation)}
        );
    }

    private Set<Integer> getIdsFavoris() {
        Set<Integer> ids = new HashSet<>();
        try (Cursor cursor = getReadableDatabase().query(
                TABLE_FAVORIS,
                new String[]{COLONNE_ID_FORMATION},
                null,
                null,
                null,
                null,
                null
        )) {
            while (cursor.moveToNext()) {
                ids.add(cursor.getInt(cursor.getColumnIndexOrThrow(COLONNE_ID_FORMATION)));
            }
        }
        return ids;
    }
}
