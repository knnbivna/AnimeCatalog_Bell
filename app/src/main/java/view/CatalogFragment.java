package com.example.animecatalog.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView; // --- ДОБАВИТЬ ---
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.animecatalog.R;
import com.example.animecatalog.TopAnimeAdapter; // --- ВАШ АДАПТЕР ---
import com.example.animecatalog.model.Anime;
import com.example.animecatalog.network.RetrofitClient;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CatalogFragment extends Fragment {

    private RecyclerView recyclerView;
    private TopAnimeAdapter adapter;
    private SearchView searchView; // --- ДОБАВИТЬ ---

    // ВАЖНО: Храним полный список данных здесь
    private List<Anime> allAnimeList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_catalog, container, false);

        searchView = view.findViewById(R.id.searchView); // --- ID ИЗ ВАШЕГО XML ---
        recyclerView = view.findViewById(R.id.rvCatalog);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        fetchData();
        setupSearch(); // --- ИНИЦИАЛИЗАЦИЯ ПОИСКА ---

        return view;
    }

    private void fetchData() {
        RetrofitClient.getApiService().getAnimeList().enqueue(new Callback<List<Anime>>() {
            @Override
            public void onResponse(Call<List<Anime>> call, Response<List<Anime>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    allAnimeList = response.body(); // Сохраняем все данные
                    adapter = new TopAnimeAdapter(allAnimeList);
                    recyclerView.setAdapter(adapter);
                }
            }
            @Override
            public void onFailure(Call<List<Anime>> call, Throwable t) {}
        });
    }

    // --- ЛОГИКА ПОИСКА ---
    private void setupSearch() {
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filter(newText); // Вызываем фильтрацию при каждом изменении текста
                return true;
            }
        });
    }

    private void filter(String text) {
        List<Anime> filteredList = new ArrayList<>();
        for (Anime anime : allAnimeList) {
            // Проверяем, содержит ли название введенный текст (без учета регистра)
            if (anime.getTitle().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(anime);
            }
        }
        // Обновляем адаптер новым отфильтрованным списком
        adapter = new TopAnimeAdapter(filteredList);
        recyclerView.setAdapter(adapter);
    }
}