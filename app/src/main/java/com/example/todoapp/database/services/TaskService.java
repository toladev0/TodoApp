package com.example.todoapp.database.services;

import java.util.List;

import com.example.todoapp.models.Task;
import retrofit2.Call;
import retrofit2.http.GET;

public interface TaskService {

    @GET("app/sampledata/data.json")
    Call<List<Task>> getTasks();
}
