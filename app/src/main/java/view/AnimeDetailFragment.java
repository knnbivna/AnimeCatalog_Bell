package com.example.animecatalog.view;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RatingBar;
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
import com.example.animecatalog.model.FavoriteAnime;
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
        // Инициализация базы данных
        db = Room.databaseBuilder(requireContext(), AppDatabase.class, "anime-db")
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_anime_detail, container, false);

        if (anime == null) return view;

        // Инициализация элементов интерфейса
        TextView title = view.findViewById(R.id.tvDetailTitle);
        TextView desc = view.findViewById(R.id.tvDetailDescription);
        RatingBar ratingBar = view.findViewById(R.id.ratingBar);
        MaterialButton btnFav = view.findViewById(R.id.btnAddToFavorites);
        MaterialButton btnMarkAsWatched = view.findViewById(R.id.btnMarkAsWatched);

        title.setText(anime.getTitle());
        desc.setText(anime.getDescription());

        // 1. ЗАГРУЗКА ОЦЕНКИ ПОЛЬЗОВАТЕЛЯ
        FavoriteAnime existing = db.animeDao().getFavoriteById(anime.getId());
        if (existing != null) {
            ratingBar.setRating(existing.getUserRating());
        }

        // 2. ЛОГИКА ОЦЕНКИ (ЗВЕЗДЫ)
        ratingBar.setOnRatingBarChangeListener((bar, rating, fromUser) -> {
            if (fromUser) {
                FavoriteAnime fav = db.animeDao().getFavoriteById(anime.getId());
                if (fav != null) {
                    fav.setUserRating(rating);
                    db.animeDao().insert(fav);
                    Toast.makeText(getContext(), "Оценка сохранена!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getContext(), "Сначала добавьте в избранное!", Toast.LENGTH_SHORT).show();
                    bar.setRating(0);
                }
            }
        });

        // 3. КНОПКА "ХОЧУ ПОСМОТРЕТЬ" (ИЗБРАННОЕ)
        updateFavUI(btnFav);
        btnFav.setOnClickListener(v -> {
            FavoriteAnime current = db.animeDao().getFavoriteById(anime.getId());
            if (current == null) {
                db.animeDao().insert(new FavoriteAnime(
                        anime.getId(), anime.getTitle(), anime.getImageUrl(),
                        anime.getScore(), anime.getGenres(), 0.0f
                ));
            } else {
                db.animeDao().delete(current);
                ratingBar.setRating(0);
            }
            updateFavUI(btnFav);
        });

        // 4. КНОПКА "ОТМЕТИТЬ КАК ПРОСМОТРЕННОЕ"
        // ИСПРАВЛЕНО: Теперь передаем все нужные аргументы в конструктор
        btnMarkAsWatched.setOnClickListener(v -> {
            new Thread(() -> {
                // Создаем объект со всеми данными (ID, Название, Картинка)
                WatchedAnime watched = new WatchedAnime(
                        anime.getId(),
                        anime.getTitle(),
                        anime.getImageUrl()
                );

                // Сохраняем в базу данных
                db.watchedAnimeDao().insert(watched);

                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        Toast.makeText(getContext(), "Добавлено в просмотренные!", Toast.LENGTH_SHORT).show();
                        // Меняем стиль кнопки на "выполнено"
                        btnMarkAsWatched.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#4CAF50")));
                        btnMarkAsWatched.setText("Просмотрено");
                    });
                }
            }).start();
        });

        setupOtherButtons(view);
        return view;
    }

    private void updateFavUI(MaterialButton btn) {
        FavoriteAnime fav = db.animeDao().getFavoriteById(anime.getId());
        btn.setText(fav != null ? "В избранном" : "Хочу посмотреть");
        btn.setIconResource(fav != null ? android.R.drawable.btn_star_big_on : android.R.drawable.btn_star_big_off);
    }

    private void setupOtherButtons(View view) {
        // Кнопка трейлера
        view.findViewById(R.id.btnTrailer).setOnClickListener(v ->
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/results?search_query=Трейлер " + anime.getTitle()))));

        // Кнопка назад
        view.findViewById(R.id.btnBack).setOnClickListener(v -> getParentFragmentManager().popBackStack());

        // Загрузка постера аниме
        Glide.with(this)
                .load(anime.getImageUrl())
                .centerCrop()
                .into((android.widget.ImageView) view.findViewById(R.id.ivDetailPoster));
    }
}