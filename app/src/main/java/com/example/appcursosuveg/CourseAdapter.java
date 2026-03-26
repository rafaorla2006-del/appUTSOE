package com.example.appcursosuveg;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.view.LayoutInflater;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(CourseDomain item);
    }

    ArrayList<CourseDomain> items;
    DecimalFormat formatter;
    Context context;
    private OnItemClickListener listener;

    public CourseAdapter(ArrayList<CourseDomain> items, OnItemClickListener listener) {
        this.items = items;
        this.listener = listener;
        formatter = new DecimalFormat("###,###,###,###.##");
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.viewholder_course, parent, false);
        context = parent.getContext();
        return new ViewHolder(inflate);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseAdapter.ViewHolder holder, int position) {
        final CourseDomain currentItem = items.get(position);

        holder.titleTxt.setText(currentItem.getTitle());
        holder.ownerTxt.setText(currentItem.getOwner());
        holder.priceTxt.setText("$" + formatter.format(currentItem.getPrice()));

        String picPath = currentItem.getPicPath();
        int drawableResourceId = holder.itemView.getResources().getIdentifier(
                picPath,
                "drawable",
                holder.itemView.getContext().getPackageName()
        );

        Glide.with(holder.itemView.getContext())
                .load(drawableResourceId)
                .into(holder.pic1);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(currentItem);
            }
        });
    }

    @Override
    public int getItemCount() { return items.size();}

    public class ViewHolder extends  RecyclerView.ViewHolder {
        TextView titleTxt, ownerTxt, priceTxt;
        ImageView pic1;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTxt = itemView.findViewById(R.id.titletxt);
            ownerTxt = itemView.findViewById(R.id.ownerTxt);
            priceTxt = itemView.findViewById(R.id.priceTxt);
            pic1 = itemView.findViewById(R.id.pic);
        }
    }

}
