package com.example.animecatalog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.animecatalog.model.Anime;
import com.example.animecatalog.view.AnimeDetailFragment;
import java.util.List;

public class HorizontalAnimeAdapter extends RecyclerView.Adapter<HorizontalAnimeAdapter.ViewHolder> {

    private List<Anime> animeList;

    public HorizontalAnimeAdapter(List<Anime> animeList) {
        this.animeList = animeList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_anime_horizontal, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Anime anime = animeList.get(position);

        holder.tvTitle.setText(anime.getTitle());
        holder.tvRating.setText(String.format("⭐ %.1f", anime.getScore()));
        holder.tvEpisodes.setText(String.format("📺 %d эп", anime.getEpisodes()));

        // --- ИСПРАВЛЕНИЕ КАРТИНКИ ДЛЯ ТОКИЙСКОГО ГУЛЯ ---
        String imageUrl = anime.getImageUrl();
        if (anime.getTitle() != null && anime.getTitle().equalsIgnoreCase("Токийский гуль")) {
            imageUrl = "https://shiki.one/system/user_images_h/original/ee20eaeb22accf04c0e74af5/7a0753f297ae503abaabc1ab392fcd735118739cc2c7324f4e8c180e0639b319.jpg";
        }

        // Загрузка изображения
        Glide.with(holder.itemView.getContext())
                .load(imageUrl)
                .centerCrop()
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.stat_notify_error)
                .into(holder.ivPoster);
        // -----------------------------------------------

        // Клик по карточке
        holder.itemView.setOnClickListener(v -> {
            AnimeDetailFragment fragment = new AnimeDetailFragment();
            Bundle args = new Bundle();
            args.putSerializable("anime", anime);
            fragment.setArguments(args);

            ((AppCompatActivity) holder.itemView.getContext()).getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit();
        });
    }

    @Override
    public int getItemCount() {
        return animeList != null ? animeList.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPoster;
        TextView tvTitle, tvRating, tvEpisodes;

        public ViewHolder(View itemView) {
            super(itemView);
            ivPoster = itemView.findViewById(R.id.ivHorizontalPoster);
            tvTitle = itemView.findViewById(R.id.tvHorizontalTitle);
            tvRating = itemView.findViewById(R.id.tvHorizontalRating);
            tvEpisodes = itemView.findViewById(R.id.tvHorizontalEpisodes);
        }
    }
}