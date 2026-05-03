package com.example.mediatekformationmobile.model;

import org.junit.Test;

import java.util.Date;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class FormationTest {

    private final Date datePublication = new Date(1717243200000L);
    private final Formation formation = new Formation(
            12,
            4,
            datePublication,
            "TP Android n°5 : code du controleur et JavaDoc",
            "Description de test",
            "abc123"
    );

    @Test
    public void gettersRetournentLesValeursDuConstructeur() {
        assertEquals(12, formation.getId());
        assertEquals(4, formation.getPlaylistId());
        assertEquals(datePublication, formation.getPublishedAt());
        assertEquals("TP Android n°5 : code du controleur et JavaDoc", formation.getTitle());
        assertEquals("Description de test", formation.getDescription());
        assertEquals("abc123", formation.getVideoId());
    }

    @Test
    public void urlsImagesSontConstruitesAvecIdentifiantVideo() {
        assertEquals("https://i.ytimg.com/vi/abc123/default.jpg", formation.getMiniature());
        assertEquals("https://i.ytimg.com/vi/abc123/mqdefault.jpg", formation.getPicture());
    }

    @Test
    public void favoriEstModifiable() {
        assertFalse(formation.isFavori());

        formation.setFavori(true);

        assertTrue(formation.isFavori());
    }

    @Test
    public void contientTitreIgnoreLaCasseEtAccepteUnePartieDeMot() {
        assertTrue(formation.contientTitre("doc"));
        assertTrue(formation.contientTitre("ANDROID"));
    }

    @Test
    public void contientTitreVideRetourneVrai() {
        assertTrue(formation.contientTitre(""));
        assertTrue(formation.contientTitre("   "));
        assertTrue(formation.contientTitre(null));
    }

    @Test
    public void contientTitreRetourneFauxSiLeMotEstAbsent() {
        assertFalse(formation.contientTitre("eclipse"));
    }
}
