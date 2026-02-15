package com.example.animecatalog;

import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

// Импортируйте ваши фрагменты (убедитесь, что имена классов совпадают)
import com.example.animecatalog.view.CatalogFragment;
import com.example.animecatalog.view.FavoritesFragment;
import com.example.animecatalog.view.HomeFragment;
import com.example.animecatalog.view.ProfileFragment;

// --- ИМПОРТЫ ДЛЯ RETROFIT ---
import com.example.animecatalog.model.Anime;
import com.example.animecatalog.network.RetrofitClient;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
// ----------------------------

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity"; // Для логов

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnNavigationItemSelectedListener(navListener);

        // Устанавливаем главный экран по умолчанию при запуске
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container,
                    new HomeFragment()).commit();
        }

        // --- ТЕСТОВЫЙ ЗАПРОС К СЕРВЕРУ ---
        fetchData();
        // ---------------------------------
    }

    // Метод для скачивания данных
    private void fetchData() {
        RetrofitClient.getApiService().getAnimeList().enqueue(new Callback<List<Anime>>() {
            @Override
            public void onResponse(Call<List<Anime>> call, Response<List<Anime>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Anime> animeList = response.body();
                    Log.d(TAG, "Данные успешно получены! Количество: " + animeList.size());
                    for (Anime anime : animeList) {
                        Log.d(TAG, "Аниме: " + anime.getTitle());
                    }
                } else {
                    Log.e(TAG, "Ошибка сервера: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<Anime>> call, Throwable t) {
                Log.e(TAG, "Ошибка подключения: " + t.getMessage());
            }
        });
    }

    private BottomNavigationView.OnNavigationItemSelectedListener navListener =
            new BottomNavigationView.OnNavigationItemSelectedListener() {
                @Override
                public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                    Fragment selectedFragment = null;

                    int itemId = item.getItemId();

                    // Проверяем, на какой пункт нажали
                    if (itemId == R.id.nav_home) {
                        selectedFragment = new HomeFragment();
                    } else if (itemId == R.id.nav_catalog) {
                        selectedFragment = new CatalogFragment();
                    } else if (itemId == R.id.nav_favorites) {
                        selectedFragment = new FavoritesFragment();
                    } else if (itemId == R.id.nav_profile) {
                        selectedFragment = new ProfileFragment();
                    }

                    // Переключаем фрагмент
                    if (selectedFragment != null) {
                        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container,
                                selectedFragment).commit();
                    }
                    return true;
                }
            };
}