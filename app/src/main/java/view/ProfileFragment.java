package com.example.animecatalog.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.room.Room;
import com.example.animecatalog.AppDatabase;
import com.example.animecatalog.R;

public class ProfileFragment extends Fragment {

    private TextView tvWatchedCount;
    private AppDatabase db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        tvWatchedCount = view.findViewById(R.id.tvWatchedCount); // Убедитесь, что ID такой в XML

        // Инициализация базы данных
        db = Room.databaseBuilder(requireContext(), AppDatabase.class, "anime_database")
                .allowMainThreadQueries() // Для примера
                .build();

        loadStats();

        return view;
    }

    private void loadStats() {
        // Получаем количество просмотренных
        int count = db.watchedAnimeDao().getWatchedCount();
        tvWatchedCount.setText("Просмотрено: " + count);
    }
}