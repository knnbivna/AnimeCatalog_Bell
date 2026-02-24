package com.example.animecatalog.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.animecatalog.AnimeDetailFragment;
import com.example.animecatalog.R;
import com.example.animecatalog.GenreSectionAdapter;
import com.example.animecatalog.model.GenreSection;
import com.example.animecatalog.model.Anime;
import com.example.animecatalog.network.RetrofitClient;
import com.google.android.material.chip.Chip;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeFragment extends Fragment {

    private RecyclerView recyclerView;
    private GenreSectionAdapter adapter;
    private EditText searchEditText;
    private Chip chipPopular, chipNew, chipTopRated;
    private ExtendedFloatingActionButton fabRandom;

    private List<Anime> allAnimeList = new ArrayList<>();
    private List<GenreSection> allSections = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        recyclerView = view.findViewById(R.id.rvTopAnime);
        searchEditText = view.findViewById(R.id.searchEditText);
        chipPopular = view.findViewById(R.id.chipPopular);
        chipNew = view.findViewById(R.id.chipNew);
        chipTopRated = view.findViewById(R.id.chipTopRated);
        fabRandom = view.findViewById(R.id.fabRandom);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));

        setupSearchListener();
        setupChipListeners();
        setupFabListener();

        fetchDataAndGroup();

        return view;
    }

    private void setupSearchListener() {
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterAnime(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void setupChipListeners() {
        chipPopular.setOnCheckedChangeListener((buttonView, isChecked) -> applyFilters());
        chipNew.setOnCheckedChangeListener((buttonView, isChecked) -> applyFilters());
        chipTopRated.setOnCheckedChangeListener((buttonView, isChecked) -> applyFilters());
    }

    private void setupFabListener() {
        fabRandom.setOnClickListener(v -> {
            if (!allAnimeList.isEmpty()) {
                Random random = new Random();
                Anime randomAnime = allAnimeList.get(random.nextInt(allAnimeList.size()));
                openAnimeDetail(randomAnime);
            } else {
                Toast.makeText(getContext(), "Загрузка данных...", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void openAnimeDetail(Anime anime) {
        AnimeDetailFragment fragment = new AnimeDetailFragment();
        Bundle args = new Bundle();
        args.putSerializable("anime", anime);
        fragment.setArguments(args);

        ((AppCompatActivity) requireContext()).getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }

    private void filterAnime(String query) {
        if (query.isEmpty()) {
            applyFilters();
            return;
        }

        List<Anime> filteredList = new ArrayList<>();
        for (Anime anime : allAnimeList) {
            if (anime.getTitle().toLowerCase().contains(query.toLowerCase())) {
                filteredList.add(anime);
            }
        }

        List<GenreSection> filteredSections = groupAnimeByGenre(filteredList);
        adapter = new GenreSectionAdapter(filteredSections);
        recyclerView.setAdapter(adapter);
    }

    private void applyFilters() {
        List<Anime> filteredList = new ArrayList<>(allAnimeList);

        // Фильтр: Популярные (score >= 8.0)
        if (chipPopular.isChecked()) {
            filteredList = filteredList.stream()
                    .filter(anime -> anime.getScore() >= 8.0)
                    .collect(Collectors.toList());
        }

        // Фильтр: Новинки (year >= 2020)
        if (chipNew.isChecked()) {
            filteredList = filteredList.stream()
                    .filter(anime -> anime.getYear() >= 2020)
                    .collect(Collectors.toList());
        }

        // Фильтр: Высокий рейтинг (score >= 8.5)
        if (chipTopRated.isChecked()) {
            filteredList = filteredList.stream()
                    .filter(anime -> anime.getScore() >= 8.5)
                    .collect(Collectors.toList());
        }

        List<GenreSection> filteredSections = groupAnimeByGenre(filteredList);
        adapter = new GenreSectionAdapter(filteredSections);
        recyclerView.setAdapter(adapter);
    }

    private void fetchDataAndGroup() {
        RetrofitClient.getApiService().getAnimeList().enqueue(new Callback<List<Anime>>() {
            @Override
            public void onResponse(Call<List<Anime>> call, Response<List<Anime>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    allAnimeList = response.body();
                    allSections = groupAnimeByGenre(allAnimeList);

                    adapter = new GenreSectionAdapter(allSections);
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

    private List<GenreSection> groupAnimeByGenre(List<Anime> animeList) {
        Map<String, List<Anime>> genreMap = new HashMap<>();

        for (Anime anime : animeList) {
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