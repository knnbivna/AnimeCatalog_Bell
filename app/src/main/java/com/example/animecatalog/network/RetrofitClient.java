package com.example.animecatalog.network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    // ВСТАВЬТЕ СЮДА ВАШУ ССЫЛКУ ИЗ POSTMAN
    private static final String BASE_URL = "https://0f53b810-a35d-4327-a7b2-1a97125bd16b.mock.pstmn.io/";
    private static Retrofit retrofit = null;

    public static ApiService getApiService() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit.create(ApiService.class);
    }
}