package com.example.bookshelf;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.VH> {

    public interface OnDeleteListener {
        void onDelete(Book book);
    }

    private List<Book> books = new ArrayList<>();
    private final OnDeleteListener listener;

    public BookAdapter(OnDeleteListener listener) {
        this.listener = listener;
    }

    public void setBooks(List<Book> list) {
        this.books = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_book, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Book b = books.get(position);
        h.tvTitle.setText(b.title);
        h.tvAuthor.setText(b.author);
        if (b.imagePath != null) {
            Glide.with(h.img.getContext()).load(new File(b.imagePath)).centerCrop().into(h.img);
        } else {
            h.img.setImageResource(android.R.drawable.ic_menu_gallery);
        }
        h.btnDelete.setOnClickListener(v -> listener.onDelete(b));
    }

    @Override
    public int getItemCount() {
        return books.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        ImageView img;
        TextView tvTitle, tvAuthor;
        ImageButton btnDelete;

        VH(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.imgBook);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvAuthor = itemView.findViewById(R.id.tvAuthor);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
