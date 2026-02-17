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
    private final AppDatabase db;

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
        // Убедись, что layout называется именно item_top_anime
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_top_anime, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        if (favoriteAnimeList == null || position >= favoriteAnimeList.size()) return;

        FavoriteAnime anime = favoriteAnimeList.get(position);

        // Устанавливаем заголовок
        holder.tvTitle.setText(anime.getTitle());

        // ИСПРАВЛЕНО: Убираем getScore(), если он вызывает ошибку,
        // и заменяем на пустую строку или проверку
        if (holder.tvRating != null) {
            holder.tvRating.setText(""); // Или anime.getRating(), если такое поле есть
        }

        // Загрузка изображения
        Glide.with(holder.itemView.getContext())
                .load(anime.getImageUrl())
                .placeholder(android.R.drawable.progress_horizontal)
                .error(android.R.drawable.ic_menu_report_image)
                .into(holder.ivPoster);

        holder.btnFavorite.setImageResource(android.R.drawable.btn_star_big_on);

        // Логика удаления
        holder.btnFavorite.setOnClickListener(v -> {
            // Получаем текущую позицию еще раз для безопасности
            int currentPos = holder.getAdapterPosition();
            if (currentPos == RecyclerView.NO_POSITION) return;

            new Thread(() -> {
                db.animeDao().delete(anime);

                ((Activity) holder.itemView.getContext()).runOnUiThread(() -> {
                    if (currentPos < favoriteAnimeList.size()) {
                        favoriteAnimeList.remove(currentPos);
                        notifyItemRemoved(currentPos);
                        notifyItemRangeChanged(currentPos, favoriteAnimeList.size());
                        Toast.makeText(holder.itemView.getContext(), "Удалено", Toast.LENGTH_SHORT).show();
                    }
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