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
import com.bumptech.glide.Glide;
import com.example.animecatalog.AppDatabase;
import com.example.animecatalog.R;
import com.example.animecatalog.model.FavoriteAnime;
import java.util.List;

public class FavoriteAdapter extends RecyclerView.Adapter<FavoriteAdapter.ViewHolder> {

    private List<FavoriteAnime> favoriteAnimeList;
    private final AppDatabase db; // Экземпляр базы данных

    // !!! ИСПРАВЛЕНО: Конструктор теперь принимает БД
    public FavoriteAdapter(List<FavoriteAnime> favoriteAnimeList, AppDatabase db) {
        this.favoriteAnimeList = favoriteAnimeList;
        this.db = db;
    }

    public void setAnimeList(List<FavoriteAnime> animeList) {
        this.favoriteAnimeList = animeList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_top_anime, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FavoriteAnime anime = favoriteAnimeList.get(position);

        holder.tvTitle.setText(anime.getTitle());
        // Убедитесь, что это поле есть в модели FavoriteAnime
        // holder.tvRating.setText("Рейтинг: " + anime.getRating());

        Glide.with(holder.itemView.getContext())
                .load(anime.getImageUrl())
                .into(holder.ivPoster);

        // Устанавливаем иконку "Избранное"
        holder.btnFavorite.setImageResource(android.R.drawable.btn_star_big_on);

        // Логика удаления при нажатии
        holder.btnFavorite.setOnClickListener(v -> {
            new Thread(() -> {
                // Удаляем аниме из базы данных, используя переданный экземпляр db
                db.animeDao().delete(anime);

                ((Activity) holder.itemView.getContext()).runOnUiThread(() -> {
                    Toast.makeText(holder.itemView.getContext(), "Удалено из избранного!", Toast.LENGTH_SHORT).show();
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