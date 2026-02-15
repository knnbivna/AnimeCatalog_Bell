package com.example.animecatalog.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.animecatalog.R;
import com.example.animecatalog.GenreSectionAdapter;
import com.example.animecatalog.model.GenreSection;
import com.example.animecatalog.model.Anime;
import com.example.animecatalog.network.RetrofitClient;

// --- ВСЕ ЭТИ ИМПОРТЫ ОБЯЗАТЕЛЬНЫ ---
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
// -----------------------------------

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeFragment extends Fragment {

    private RecyclerView recyclerView;
    private GenreSectionAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        recyclerView = view.findViewById(R.id.rvTopAnime);
        // Вертикальный список разделов
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));

        fetchDataAndGroup();

        return view;
    }

    private void fetchDataAndGroup() {
        RetrofitClient.getApiService().getAnimeList().enqueue(new Callback<List<Anime>>() {
            @Override
            public void onResponse(Call<List<Anime>> call, Response<List<Anime>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Anime> allAnime = response.body();

                    // Группируем данные
                    List<GenreSection> sections = groupAnimeByGenre(allAnime);

                    // Устанавливаем адаптер
                    adapter = new GenreSectionAdapter(sections);
                    recyclerView.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<Anime>> call, Throwable t) {
                if (getContext() != null) {
                    Toast.makeText(getContext(), "Ошибка сети: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private List<GenreSection> groupAnimeByGenre(List<Anime> allAnime) {
        Map<String, List<Anime>> genreMap = new HashMap<>();

        for (Anime anime : allAnime) {
            if (anime.getGenres() != null) {
                for (String genre : anime.getGenres()) {
                    if (!genreMap.containsKey(genre)) {
                        genreMap.put(genre, new ArrayList<>());
                    }
                    genreMap.get(genre).add(anime);
                }
            }
        }

        List<GenreSection> sections = new ArrayList<>();
        for (Map.Entry<String, List<Anime>> entry : genreMap.entrySet()) {
            sections.add(new GenreSection(entry.getKey(), entry.getValue()));
        }

        return sections;
    }
}