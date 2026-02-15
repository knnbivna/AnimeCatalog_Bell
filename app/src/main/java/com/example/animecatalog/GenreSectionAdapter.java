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

    private List<GenreSection> genreSectionList;

    public GenreSectionAdapter(List<GenreSection> genreSectionList) {
        this.genreSectionList = genreSectionList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_genre_section, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        GenreSection section = genreSectionList.get(position);
        holder.tvGenreTitle.setText(section.getGenreName());

        // Инициализация горизонтального адаптера для списка аниме внутри раздела
        HorizontalAnimeAdapter horizontalAdapter = new HorizontalAnimeAdapter(section.getAnimeList());
        holder.rvHorizontalAnime.setLayoutManager(new LinearLayoutManager(holder.itemView.getContext(), LinearLayoutManager.HORIZONTAL, false));
        holder.rvHorizontalAnime.setAdapter(horizontalAdapter);
    }

    @Override
    public int getItemCount() {
        return genreSectionList.size();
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