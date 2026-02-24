package com.example.animecatalog.view;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton; // Важно: используем ImageButton как в XML
import android.widget.SearchView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.animecatalog.R;
import com.example.animecatalog.TopAnimeAdapter;
import com.example.animecatalog.model.Anime;
import com.example.animecatalog.network.RetrofitClient;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CatalogFragment extends Fragment {

    private RecyclerView recyclerView;
    private TopAnimeAdapter adapter;
    private SearchView searchView;
    private List<Anime> allAnimeList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_catalog, container, false);

        // КНОПКА НАЗАД
        ImageButton backBtn = view.findViewById(R.id.btnBack);
        if (backBtn != null) {
            backBtn.setOnClickListener(v -> {
                if (getActivity() != null) {
                    getActivity().getOnBackPressedDispatcher().onBackPressed();
                }
            });
        }

        searchView = view.findViewById(R.id.searchView);
        recyclerView = view.findViewById(R.id.rvCatalog);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new TopAnimeAdapter(allAnimeList);
        recyclerView.setAdapter(adapter);

        fetchData();
        setupSearch();

        return view;
    }

    // ... методы fetchData, setupSearch и filter остаются без изменений
    private void fetchData() {
        RetrofitClient.getApiService().getAnimeList().enqueue(new Callback<List<Anime>>() {
            @Override
            public void onResponse(Call<List<Anime>> call, Response<List<Anime>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    allAnimeList = response.body();
                    adapter.updateList(allAnimeList);
                }
            }
            @Override
            public void onFailure(Call<List<Anime>> call, Throwable t) {
                Log.e("CatalogFragment", "Error: " + t.getMessage());
            }
        });
    }

    private void setupSearch() {
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override public boolean onQueryTextSubmit(String query) { return false; }
            @Override public boolean onQueryTextChange(String newText) { filter(newText); return true; }
        });
    }

    private void filter(String text) {
        List<Anime> filteredList = new ArrayList<>();
        for (Anime anime : allAnimeList) {
            if (anime.getTitle().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(anime);
            }
        }
        adapter.updateList(filteredList);
    }
}