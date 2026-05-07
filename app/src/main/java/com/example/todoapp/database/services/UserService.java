package com.example.todoapp.database.services;

import com.example.todoapp.models.User;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface UserService {

    @GET("toladev0/TodoApp/refs/heads/main/app/sampledata/data.json")
    Call<List<User>> getUser();
}
