package com.example.animecatalog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.animecatalog.model.GenreSection;
import java.util.List;

public class GenreSectionAdapter extends RecyclerView.Adapter<GenreSectionAdapter.ViewHolder> {

    private List<GenreSection> sections;

    public GenreSectionAdapter(List<GenreSection> sections) {
        this.sections = sections;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_genre_section, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        GenreSection section = sections.get(position);

        // Отображаем название жанра с количеством
        holder.tvGenreTitle.setText(section.getGenreName() + " (" + section.getAnimeList().size() + ")");

        // Устанавливаем горизонтальный адаптер
        HorizontalAnimeAdapter animeAdapter = new HorizontalAnimeAdapter(section.getAnimeList());
        holder.rvHorizontalAnime.setAdapter(animeAdapter);
        holder.rvHorizontalAnime.setLayoutManager(
                new LinearLayoutManager(holder.itemView.getContext(), LinearLayoutManager.HORIZONTAL, false)
        );
    }

    @Override
    public int getItemCount() {
        return sections != null ? sections.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvGenreTitle;
        RecyclerView rvHorizontalAnime;

        public ViewHolder(View itemView) {
            super(itemView);
            tvGenreTitle = itemView.findViewById(R.id.tvGenreTitle);
            rvHorizontalAnime = itemView.findViewById(R.id.rvHorizontalAnime);
        }
    }
}