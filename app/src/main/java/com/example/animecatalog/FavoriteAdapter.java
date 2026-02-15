package com.example.animecatalog.adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;
import com.bumptech.glide.Glide;
import com.example.animecatalog.AppDatabase;
import com.example.animecatalog.R;
import com.example.animecatalog.model.FavoriteAnime;
import java.util.List;

public class FavoriteAdapter extends RecyclerView.Adapter<FavoriteAdapter.ViewHolder> {

    private List<FavoriteAnime> favoriteAnimeList;

    public FavoriteAdapter(List<FavoriteAnime> favoriteAnimeList) {
        this.favoriteAnimeList = favoriteAnimeList;
    }

    public void setAnimeList(List<FavoriteAnime> animeList) {
        this.favoriteAnimeList = animeList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Используем тот же макет элемента
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_top_anime, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FavoriteAnime anime = favoriteAnimeList.get(position);

        holder.tvTitle.setText(anime.getTitle());
        holder.tvRating.setText("Рейтинг: " + anime.getRating());

        Glide.with(holder.itemView.getContext())
                .load(anime.getImageUrl())
                .into(holder.ivPoster);

        // --- 1. УСТАНАВЛИВАЕМ ЖЁЛТУЮ ЗВЕЗДУ ---
        holder.btnFavorite.setImageResource(android.R.drawable.btn_star_big_on);

        // --- 2. ЛОГИКА УДАЛЕНИЯ ПРИ НАЖАТИИ ---
        holder.btnFavorite.setOnClickListener(v -> {
            new Thread(() -> {
                AppDatabase db = Room.databaseBuilder(holder.itemView.getContext(),
                        AppDatabase.class, "anime-db").build();

                // Удаляем аниме из базы данных
                db.animeDao().delete(anime);

                ((Activity) holder.itemView.getContext()).runOnUiThread(() -> {
                    Toast.makeText(holder.itemView.getContext(), "Удалено из избранного!", Toast.LENGTH_SHORT).show();
                    // RecyclerView обновится автоматически благодаря LiveData во фрагменте
                });
            }).start();
        });
    }

    @Override
    public int getItemCount() {
        return favoriteAnimeList == null ? 0 : favoriteAnimeList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPoster;
        TextView tvTitle, tvRating;
        ImageButton btnFavorite;

        public ViewHolder(View itemView) {
            super(itemView);
            ivPoster = itemView.findViewById(R.id.ivAnimePoster);
            tvTitle = itemView.findViewById(R.id.tvAnimeTitle);
            tvRating = itemView.findViewById(R.id.tvAnimeRating);
            btnFavorite = itemView.findViewById(R.id.btnFavorite);
        }
    }
}