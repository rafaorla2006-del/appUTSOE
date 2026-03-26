package com.example.appcursosuveg;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class UserTypeAdapter extends RecyclerView.Adapter<UserTypeAdapter.ViewHolder> {

    private ArrayList<UserTypeDomain> userList;
    private Context context;
    private OnUserTypeItemClickListener listener;

    public interface OnUserTypeItemClickListener {
        void onUserTypeItemClick(UserTypeDomain item);
    }

    public UserTypeAdapter(ArrayList<UserTypeDomain> userList, OnUserTypeItemClickListener listener) {
        this.userList = userList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View view = LayoutInflater.from(context).inflate(R.layout.viewholder_user_type, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        UserTypeDomain item = userList.get(position);

        holder.titleTxt.setText(item.getTitle());
        holder.descTxt.setText(item.getDescription());

        int drawableId = context.getResources().getIdentifier(item.getImage(), "drawable", context.getPackageName());
        holder.pic.setImageResource(drawableId);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onUserTypeItemClick(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView titleTxt, descTxt;
        ImageView pic;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTxt = itemView.findViewById(R.id.user_title);
            descTxt = itemView.findViewById(R.id.user_desc);
            pic = itemView.findViewById(R.id.user_pic);
        }
    }
}
