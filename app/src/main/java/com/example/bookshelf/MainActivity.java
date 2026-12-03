package com.example.bookshelf;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private BookAdapter adapter;
    private TextView emptyText;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        emptyText = findViewById(R.id.emptyText);
        RecyclerView rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new BookAdapter(book -> executor.execute(() -> {
            AppDatabase.getInstance(this).bookDao().delete(book);
            loadBooks();
        }));
        rv.setAdapter(adapter);

        findViewById(R.id.fabAdd).setOnClickListener(v ->
                startActivity(new Intent(this, AddBookActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        executor.execute(this::loadBooks);
    }

    private void loadBooks() {
        List<Book> list = AppDatabase.getInstance(this).bookDao().getAll();
        runOnUiThread(() -> {
            adapter.setBooks(list);
            emptyText.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
        });
    }
}
