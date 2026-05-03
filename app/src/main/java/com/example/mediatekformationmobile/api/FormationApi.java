package com.example.mediatekformationmobile.api;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import okhttp3.Credentials;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Classe d'accès à l'API
 */
public class FormationApi {
    // 10.0.2.2 = localhost de la machine hôte quand on est dans l'émulateur Android
    private static final String API_URL = "http://10.0.2.2:7888/rest_mediatekformationmobile/";
    private static final String AUTH_USER = "admin";
    private static final String AUTH_PASSWORD = "adminpwd";

    private static Retrofit retrofit = null;

    /**
     * objet gson pour la conversion en json et le configure pour le format de dates
     */
    private static Gson gson = new GsonBuilder()
            .setDateFormat("yyyy-MM-dd HH:mm:ss")
            .create();

    /**
     * Construit l'objet unique qui permet d'accéder à l'api
     * @return retrofit
     */
    public static Retrofit getRetrofit() {
        if (retrofit == null) {
            // crée l'objet d'accès à l'api
            retrofit = new Retrofit.Builder()
                    .baseUrl(API_URL) // renseigne l'url de l'api
                    .client(getClient())
                    .addConverterFactory(GsonConverterFactory.create(gson)) // ajoute le convertisseur json
                    .build();
        }
        return retrofit;
    }

    /**
     * Construit le client HTTP avec l'authentification Basic attendue par l'API REST.
     *
     * @return client HTTP configuré
     */
    private static OkHttpClient getClient() {
        return new OkHttpClient.Builder()
                .addInterceptor(chain -> chain.proceed(
                        chain.request().newBuilder()
                                .header("Authorization", Credentials.basic(AUTH_USER, AUTH_PASSWORD))
                                .build()
                ))
                .build();
    }

    public static Gson getGson() {
        return gson;
    }
}
