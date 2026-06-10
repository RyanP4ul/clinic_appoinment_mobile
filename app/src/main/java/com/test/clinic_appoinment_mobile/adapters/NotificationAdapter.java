package com.test.clinic_appoinment_mobile.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.test.clinic_appoinment_mobile.R;
import com.test.clinic_appoinment_mobile.models.Notification;

import java.util.List;

public class NotificationAdapter extends RecyclerView.Adapter<NotificationAdapter.ViewHolder> {

    private final List<Notification> list;

    public NotificationAdapter(List<Notification> list) {
        this.list = list;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView title, time;

        public ViewHolder(View itemView) {
            super(itemView);

            title = itemView.findViewById(R.id.tv_title_1);
            time = itemView.findViewById(R.id.tv_time_1);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.layout_item_notif, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Notification item = list.get(position);

        holder.title.setText(item.getType());
        holder.time.setText(item.getCreatedAt().toString());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}