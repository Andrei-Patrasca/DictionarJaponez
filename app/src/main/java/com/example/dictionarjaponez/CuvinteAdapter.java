package com.example.dictionarjaponez;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

public class CuvinteAdapter extends RecyclerView.Adapter<CuvinteAdapter.ViewHolder> {

    private String[][] words;

    public CuvinteAdapter(String[][] words) {
        this.words = words;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cuvant, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.japaneseText.setText(words[position][0]);
        holder.pronunciationText.setText(words[position][1]);
        holder.translationText.setText(words[position][2]);
    }

    @Override
    public int getItemCount() {
        return words.length;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView japaneseText;
        TextView pronunciationText;
        TextView translationText;

        public ViewHolder(View itemView) {
            super(itemView);
            japaneseText = itemView.findViewById(R.id.japaneseText);
            pronunciationText = itemView.findViewById(R.id.pronunciationText);
            translationText = itemView.findViewById(R.id.translationText);
        }
    }
}