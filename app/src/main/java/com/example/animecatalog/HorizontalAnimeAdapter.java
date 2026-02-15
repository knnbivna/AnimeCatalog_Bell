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

        Glide.with(holder.itemView.getContext())
                .load(anime.getImageUrl())
                .into(holder.ivPoster);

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
        return animeList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPoster;
        TextView tvTitle;

        public ViewHolder(View itemView) {
            super(itemView);
            ivPoster = itemView.findViewById(R.id.ivHorizontalPoster);
            tvTitle = itemView.findViewById(R.id.tvHorizontalTitle);
        }
    }
}