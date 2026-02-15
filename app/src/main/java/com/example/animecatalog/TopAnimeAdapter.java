package com.example.animecatalog;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;
import com.bumptech.glide.Glide;
import com.example.animecatalog.model.Anime;
import com.example.animecatalog.model.FavoriteAnime;
import com.example.animecatalog.view.AnimeDetailFragment;
import java.util.List;

public class TopAnimeAdapter extends RecyclerView.Adapter<TopAnimeAdapter.ViewHolder> {

    private List<Anime> animeList;

    public TopAnimeAdapter(List<Anime> animeList) {
        this.animeList = animeList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_top_anime, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Anime anime = animeList.get(position);

        holder.tvTitle.setText(anime.getTitle());
        holder.tvRating.setText("Рейтинг: " + anime.getRating());

        if (anime.getDescription() != null) {
            holder.tvDescription.setText(anime.getDescription());
        } else {
            holder.tvDescription.setText("Нет описания");
        }

        Glide.with(holder.itemView.getContext())
                .load(anime.getImageUrl())
                .into(holder.ivPoster);

        // --- 1. ПРОВЕРКА СОСТОЯНИЯ ЗВЕЗДОЧКИ ПРИ ЗАГРУЗКЕ ---
        new Thread(() -> {
            AppDatabase db = Room.databaseBuilder(holder.itemView.getContext(),
                    AppDatabase.class, "anime-db").fallbackToDestructiveMigration().build();

            FavoriteAnime fav = db.animeDao().getFavoriteById(anime.getId());

            holder.itemView.post(() -> {
                if (fav != null) {
                    holder.btnFavorite.setImageResource(android.R.drawable.btn_star_big_on);
                } else {
                    holder.btnFavorite.setImageResource(android.R.drawable.btn_star_big_off);
                }
            });
        }).start();
        // ----------------------------------------------------

        // --- 2. ЛОГИКА НАЖАТИЯ НА ЗВЕЗДОЧКУ (ПЕРЕКЛЮЧЕНИЕ) ---
        holder.btnFavorite.setOnClickListener(v -> {
            new Thread(() -> {
                AppDatabase db = Room.databaseBuilder(holder.itemView.getContext(),
                        AppDatabase.class, "anime-db").fallbackToDestructiveMigration().build();

                FavoriteAnime existingFav = db.animeDao().getFavoriteById(anime.getId());

                if (existingFav == null) {
                    FavoriteAnime fav = new FavoriteAnime(
                            anime.getId(),
                            anime.getTitle(),
                            anime.getImageUrl(),
                            anime.getRating(),
                            anime.getGenres()
                    );
                    db.animeDao().insert(fav);

                    ((Activity) holder.itemView.getContext()).runOnUiThread(() -> {
                        holder.btnFavorite.setImageResource(android.R.drawable.btn_star_big_on);
                        Toast.makeText(holder.itemView.getContext(), "Добавлено!", Toast.LENGTH_SHORT).show();
                    });
                } else {
                    db.animeDao().delete(existingFav);

                    ((Activity) holder.itemView.getContext()).runOnUiThread(() -> {
                        holder.btnFavorite.setImageResource(android.R.drawable.btn_star_big_off);
                        Toast.makeText(holder.itemView.getContext(), "Удалено!", Toast.LENGTH_SHORT).show();
                    });
                }
            }).start();
        });
        // ----------------------------------------------------

        // --- 3. ЛОГИКА НАЖАТИЯ НА ЭЛЕМЕНТ (ОТКРЫТИЕ ДЕТАЛЕЙ) ---
        holder.itemView.setOnClickListener(v -> {
            AnimeDetailFragment fragment = new AnimeDetailFragment();
            Bundle args = new Bundle();
            args.putSerializable("anime", anime); // ВАЖНО: Anime должен реализовывать Serializable
            fragment.setArguments(args);

            // Убедитесь, что ID контейнера (R.id.fragment_container) совпадает с вашим в MainActivity
            ((AppCompatActivity) holder.itemView.getContext()).getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit();
        });
        // ----------------------------------------------------
    }

    @Override
    public int getItemCount() {
        return animeList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPoster;
        TextView tvTitle, tvRating, tvDescription;
        ImageButton btnFavorite;

        public ViewHolder(View itemView) {
            super(itemView);
            ivPoster = itemView.findViewById(R.id.ivAnimePoster);
            tvTitle = itemView.findViewById(R.id.tvAnimeTitle);
            tvRating = itemView.findViewById(R.id.tvAnimeRating);
            tvDescription = itemView.findViewById(R.id.tvAnimeDescription);
            btnFavorite = itemView.findViewById(R.id.btnFavorite);
        }
    }
}