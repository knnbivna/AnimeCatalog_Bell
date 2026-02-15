package com.example.animecatalog.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;
import com.example.animecatalog.AppDatabase;
import com.example.animecatalog.R;
import com.example.animecatalog.adapter.FavoriteAdapter; // --- Создайте этот адаптер ---
import com.example.animecatalog.model.FavoriteAnime;
import java.util.ArrayList;
import java.util.List;

public class FavoritesFragment extends Fragment {

    private RecyclerView recyclerView;
    private FavoriteAdapter adapter;
    private AppDatabase db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_favorites, container, false);

        // Инициализация UI
        recyclerView = view.findViewById(R.id.rvFavorites); // --- Убедитесь, что ID есть в fragment_favorites.xml ---
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Инициализация адаптера (создайте класс FavoriteAdapter)
        adapter = new FavoriteAdapter(new ArrayList<>());
        recyclerView.setAdapter(adapter);

        // Инициализация базы данных
        db = Room.databaseBuilder(getContext(), AppDatabase.class, "anime-db").build();

        // --- ВАЖНО: Подписка на данные (LiveData) ---
        db.animeDao().getAllFavorites().observe(getViewLifecycleOwner(), favoriteAnimes -> {
            // Этот код выполнится автоматически, когда база данных изменится!
            adapter.setAnimeList(favoriteAnimes);
        });

        return view;
    }
}