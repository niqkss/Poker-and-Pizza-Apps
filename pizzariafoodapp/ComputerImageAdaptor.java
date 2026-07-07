package com.example.pizzariafoodapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ComputerImageAdaptor extends RecyclerView.Adapter<ComputerImageAdaptor.ViewHolder> {

    private Context context;
    private List<Card> cards;

    public ComputerImageAdaptor(Context context, Hand hand) {
        this.context = context;
        this.cards = hand.getCardsHeld();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.card_image, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Card card = cards.get(position);
        int drawableResourceId = context.getResources().getIdentifier(card.getCardPicture(), "drawable", context.getPackageName());
        holder.imageView.setImageResource(drawableResourceId);
    }

    @Override
    public int getItemCount() {
        return cards.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.card_view);
        }
    }
}