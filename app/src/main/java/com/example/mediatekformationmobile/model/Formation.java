package com.example.mediatekformationmobile.model;

import java.io.Serializable;
import java.util.Date;
import java.util.Locale;

public class Formation implements Serializable {

    private static final String CHEMINIMAGE = "https://i.ytimg.com/vi/";
    private int id;
    private int playlist_id;
    private Date published_at;
    private String title;
    private String description;
    private String video_id;
    private boolean favori;

    /**
     * Constructeur : valorise les propriétés privées.
     *
     * @param id identifiant de la formation
     * @param playlist_id identifiant de la playlist
     * @param published_at date de publication
     * @param title titre de la formation
     * @param description description de la formation
     * @param video_id identifiant YouTube de la vidéo
     */
    public Formation(int id, int playlist_id, Date published_at, String title, String description, String video_id) {
        this.id = id;
        this.playlist_id = playlist_id;
        this.published_at = published_at;
        this.title = title;
        this.description = description;
        this.video_id = video_id;
    }

    public int getId() {
        return id;
    }

    public int getPlaylistId() {
        return playlist_id;
    }

    public Date getPublishedAt() {
        return published_at;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getMiniature() {
        return CHEMINIMAGE + video_id +"/default.jpg";
    }

    public String getPicture() {
        return CHEMINIMAGE + video_id +"/mqdefault.jpg";
    }

    public String getVideoId() {
        return video_id;
    }

    public boolean isFavori() {
        return favori;
    }

    public void setFavori(boolean favori) {
        this.favori = favori;
    }

    /**
     * Indique si le titre contient le texte recherché, sans tenir compte de la casse.
     *
     * @param recherche texte saisi par l'utilisateur
     * @return vrai si le titre correspond au filtre
     */
    public boolean contientTitre(String recherche) {
        if (recherche == null || recherche.trim().isEmpty()) {
            return true;
        }
        if (title == null) {
            return false;
        }
        return title.toLowerCase(Locale.ROOT).contains(recherche.trim().toLowerCase(Locale.ROOT));
    }
}
