package com.example.studyflow.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.studyflow.R;
import com.example.studyflow.database.DatabaseHelper;
import com.example.studyflow.models.Course;

import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    private List<Course> courseList;
    private DatabaseHelper db;

    public CourseAdapter(List<Course> courseList, DatabaseHelper db) {
        this.courseList = courseList;
        this.db = db;
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Course course = courseList.get(position);

        holder.tvName.setText(course.getName());
        holder.tvDay.setText(course.getDay());
        holder.tvTime.setText(course.getTime());

        // Ders silme butonu
        holder.btnDelete.setOnClickListener(v -> {
            db.deleteCourse(course.getId());   // Veritabanından sil
            courseList.remove(position);       // Listeyi güncelle
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, courseList.size());
        });
    }

    @Override
    public int getItemCount() {
        return courseList.size();
    }

    public static class CourseViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDay, tvTime;
        ImageButton btnDelete;

        public CourseViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvDay = itemView.findViewById(R.id.tvDay);
            tvTime = itemView.findViewById(R.id.tvTime);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
