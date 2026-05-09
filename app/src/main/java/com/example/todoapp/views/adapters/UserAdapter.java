package com.example.todoapp.views.adapters;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.todoapp.R;
import com.example.todoapp.models.User;

import java.util.ArrayList;
import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    private List<User> users = new ArrayList<>();

    @SuppressLint("NotifyDataSetChanged")
    public void setUsers(List<User> users) {
        this.users.clear();
        this.users.addAll(users);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.user_item, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        holder.bind(users.get(position));
    }

    @Override
    public int getItemCount() {
        return users.size();
    }

    static class UserViewHolder extends RecyclerView.ViewHolder {
        TextView avatarText, userName, userEmail, userStatus;

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);
            avatarText = itemView.findViewById(R.id.avatarText);
            userName = itemView.findViewById(R.id.userName);
            userEmail = itemView.findViewById(R.id.userEmail);
            userStatus = itemView.findViewById(R.id.userStatus);
        }

        public void bind(User user) {
            userName.setText(user.getName());
            userEmail.setText(user.getEmail());
            userStatus.setText(user.getStatus());

            // Set avatar initial
            if (user.getName() != null && !user.getName().isEmpty()) {
                String[] parts = user.getName().split(" ");
                StringBuilder initials = new StringBuilder();
                for (int i = 0; i < Math.min(parts.length, 2); i++) {
                    if (!parts[i].isEmpty()) {
                        initials.append(parts[i].charAt(0));
                    }
                }
                avatarText.setText(initials.toString().toUpperCase());
            }

            // Set status background and text color based on status
            if ("Active".equalsIgnoreCase(user.getStatus())) {
                userStatus.setBackgroundResource(R.drawable.status_bg_active);
                userStatus.setTextColor(Color.parseColor("#2E7D32"));
            } else if ("Away".equalsIgnoreCase(user.getStatus())) {
                userStatus.setBackgroundResource(R.drawable.status_bg_away);
                userStatus.setTextColor(Color.parseColor("#C62828")); // Darker red for text
            } else {
                // Default or Inactive
                userStatus.setBackgroundResource(R.drawable.status_bg_away);
                userStatus.setTextColor(Color.GRAY);
            }
        }
    }
}
