package com.example.assig_1;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.ViewHolder> {

    Context context;
    List<Booking> list;
    SharedPrefManager pref;

    public BookingAdapter(Context ctx, List<Booking> list) {
        this.context = ctx;
        this.list = list;
        this.pref = new SharedPrefManager(ctx);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_booking, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {

        Booking b = list.get(position);

        h.tvTripName.setText("Trip: " + b.tripName);
        h.tvDates.setText("Dates: " + b.startDate + " → " + b.endDate);
        h.tvPersons.setText("Persons: " + b.persons);
        h.tvExtras.setText("Extras: " + b.extras);

        int index = position + 1;

        h.btnEdit.setOnClickListener(v -> {
            Intent i = new Intent(context, TripDetailsActivity.class);
            i.putExtra("editIndex", index);
            context.startActivity(i);
        });

        h.btnDelete.setOnClickListener(v -> {
            pref.deleteBooking(index);
            list.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, list.size());
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvTripName, tvDates, tvPersons, tvExtras;
        Button btnEdit, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTripName = itemView.findViewById(R.id.tvTripName);
            tvDates = itemView.findViewById(R.id.tvDates);
            tvPersons = itemView.findViewById(R.id.tvPersons);
            tvExtras = itemView.findViewById(R.id.tvExtras);

            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
