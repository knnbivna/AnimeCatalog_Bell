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
import com.example.animecatalog.adapter.FavoriteAdapter;
import com.example.animecatalog.model.FavoriteAnime;
import java.util.ArrayList;

public class FavoritesFragment extends Fragment {

    private RecyclerView recyclerView;
    private FavoriteAdapter adapter;
    private AppDatabase db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_favorites, container, false);

        // Инициализация UI
        recyclerView = view.findViewById(R.id.rvFavorites);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Инициализация базы данных (лучше вынести в Singleton, но так тоже работает)
        db = Room.databaseBuilder(requireContext(), AppDatabase.class, "anime-db").build();

        // !!! ИСПРАВЛЕНО: Передаем базу данных в конструктор адаптера
        adapter = new FavoriteAdapter(new ArrayList<>(), db);
        recyclerView.setAdapter(adapter);

        // Подписка на данные (LiveData)
        db.animeDao().getAllFavorites().observe(getViewLifecycleOwner(), favoriteAnimes -> {
            adapter.setAnimeList(favoriteAnimes);
        });

        return view;
    }
}