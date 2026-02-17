package com.example.animecatalog.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;
import com.example.animecatalog.AppDatabase;
import com.example.animecatalog.R;
import com.example.animecatalog.adapter.FavoriteAdapter;
import com.example.animecatalog.db.WatchedAnime;
import com.example.animecatalog.model.FavoriteAnime;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

public class ProfileFragment extends Fragment {

    private AppDatabase db;
    private TextView tvWatchedCount;
    private TextView tvUserRank;
    private RecyclerView rvWatched;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        db = Room.databaseBuilder(requireContext(), AppDatabase.class, "anime-db")
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();

        tvWatchedCount = view.findViewById(R.id.tvWatchedCount);
        tvUserRank = view.findViewById(R.id.tvUserRank);
        rvWatched = view.findViewById(R.id.rvWatched);

        MaterialButton btnTheme = view.findViewById(R.id.btnTheme);
        MaterialButton btnAbout = view.findViewById(R.id.btnAbout);

        updateStats();

        btnTheme.setOnClickListener(v -> {
            int currentMode = AppCompatDelegate.getDefaultNightMode();
            if (currentMode == AppCompatDelegate.MODE_NIGHT_YES) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            }
        });

        btnAbout.setOnClickListener(v -> {
            new AlertDialog.Builder(requireContext())
                    .setTitle("AnimeCatalog")
                    .setMessage("Твой личный список аниме в нежном дизайне.\nВерсия 1.7")
                    .setPositiveButton("Понятно", null)
                    .show();
        });

        return view;
    }

    private void updateStats() {
        if (db != null) {
            List<WatchedAnime> watchedList = db.watchedAnimeDao().getAllWatched();
            int count = watchedList.size();
            tvWatchedCount.setText(String.valueOf(count));

            if (count == 0) tvUserRank.setText("Новичок");
            else if (count < 5) tvUserRank.setText("Любитель аниме");
            else if (count < 15) tvUserRank.setText("Настоящий отаку");
            else tvUserRank.setText("Сенсей");

            if (rvWatched != null) {
                rvWatched.setLayoutManager(new LinearLayoutManager(getContext()));
                FavoriteAdapter adapter = new FavoriteAdapter(convertToFavoriteList(watchedList), db);
                rvWatched.setAdapter(adapter);
            }
        }
    }

    private List<FavoriteAnime> convertToFavoriteList(List<WatchedAnime> watchedAnimes) {
        List<FavoriteAnime> favoriteList = new ArrayList<>();
        for (WatchedAnime w : watchedAnimes) {
            // ИСПРАВЛЕНО: создаем пустой List<String> вместо строки ""
            List<String> emptyGenres = new ArrayList<>();
            favoriteList.add(new FavoriteAnime(
                    w.animeId,
                    w.title != null ? w.title : "Аниме #" + w.animeId,
                    w.imageUrl,
                    0.0,
                    emptyGenres, // Теперь типы совпадают
                    0.0f
            ));
        }
        return favoriteList;
    }

    @Override
    public void onResume() {
        super.onResume();
        updateStats();
    }
}