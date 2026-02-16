package com.example.animecatalog.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.room.Room;
import com.bumptech.glide.Glide;
import com.example.animecatalog.AppDatabase;
import com.example.animecatalog.R;
import com.example.animecatalog.db.WatchedAnime;
import com.example.animecatalog.model.Anime;
import com.google.android.material.button.MaterialButton;

public class AnimeDetailFragment extends Fragment {

    private Anime anime;
    private AppDatabase db;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            anime = (Anime) getArguments().getSerializable("anime");
        }

        // Инициализация БД
        db = Room.databaseBuilder(requireContext(), AppDatabase.class, "anime-db")
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_anime_detail, container, false);

        // Кнопка назад
        ImageButton btnBack = view.findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> {
                if (getActivity() != null) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            });
        }

        // Кнопка "Отметить как просмотренное"
        MaterialButton btnMarkAsWatched = view.findViewById(R.id.btnMarkAsWatched);
        if (btnMarkAsWatched != null) {
            btnMarkAsWatched.setOnClickListener(v -> markAsWatched());
        }

        if (anime != null) {
            // Инициализация View
            ImageView ivPoster = view.findViewById(R.id.ivDetailPoster);
            TextView tvTitle = view.findViewById(R.id.tvDetailTitle);
            TextView tvDescription = view.findViewById(R.id.tvDetailDescription);
            TextView tvGenres = view.findViewById(R.id.tvDetailGenres);
            TextView tvEpisodes = view.findViewById(R.id.tvDetailEpisodes);
            TextView tvRating = view.findViewById(R.id.tvDetailRating);
            TextView tvStatus = view.findViewById(R.id.tvDetailStatus);
            TextView tvType = view.findViewById(R.id.tvDetailType);

            // --- VIEW ---
            TextView tvYear = view.findViewById(R.id.tvDetailYear);
            TextView tvStudio = view.findViewById(R.id.tvDetailStudio);
            TextView tvAgeRating = view.findViewById(R.id.tvDetailAgeRating);

            // Заполнение данных
            Glide.with(this).load(anime.getImageUrl()).into(ivPoster);
            tvTitle.setText(anime.getTitle());
            tvDescription.setText(anime.getDescription());

            if (anime.getGenres() != null) {
                tvGenres.setText("Жанры: " + android.text.TextUtils.join(", ", anime.getGenres()));
            }

            tvEpisodes.setText("Серий: " + anime.getEpisodes());
            tvRating.setText("Оценка: " + anime.getScore());
            tvStatus.setText("Статус: " + anime.getStatus());
            tvType.setText("Тип: " + anime.getType());

            // --- ЗАПОЛНЕНИЕ ПОЛЕЙ ---
            if (tvYear != null) tvYear.setText("Год: " + anime.getYear());
            if (tvStudio != null) tvStudio.setText("Студия: " + anime.getStudio());

            // ИСПРАВЛЕНИЕ: Используем getRating() вместо getAgeRating()
            if (tvAgeRating != null) tvAgeRating.setText("Рейтинг: " + anime.getRating());
        }

        return view;
    }

    private void markAsWatched() {
        if (anime != null) {
            WatchedAnime watchedAnime = new WatchedAnime(anime.getId());
            db.watchedAnimeDao().insert(watchedAnime);
            Toast.makeText(getContext(), "Добавлено в просмотренное", Toast.LENGTH_SHORT).show();
        }
    }
}