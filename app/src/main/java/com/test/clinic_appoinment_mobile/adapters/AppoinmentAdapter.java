package com.test.clinic_appoinment_mobile.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.test.clinic_appoinment_mobile.R;
import com.test.clinic_appoinment_mobile.models.Appointment;

import java.util.List;

public class AppoinmentAdapter extends RecyclerView.Adapter<AppoinmentAdapter.ViewHolder> {

    private final List<Appointment> list;

    public AppoinmentAdapter(List<Appointment> list) {
        this.list = list;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView specialization, appointment_number, date;

        public ViewHolder(View itemView) {
            super(itemView);

            specialization = itemView.findViewById(R.id.tv_specialty_2);
            appointment_number = itemView.findViewById(R.id.tv_apt_id_2);
            date = itemView.findViewById(R.id.tv_datetime_2);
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
        Appointment item = list.get(position);

        holder.specialization.setText(item.getDoctor().getSpecialization());
        holder.appointment_number.setText(item.getAppointmentNumber());
        holder.date.setText(item.getAppointmentDate() + "  " + item.getAppointmentTime());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
