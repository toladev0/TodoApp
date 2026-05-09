package com.example.todoapp.repositories;

import android.annotation.SuppressLint;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.example.todoapp.database.UserDao;
import com.example.todoapp.database.services.UserService;
import com.example.todoapp.models.User;
import java.util.List;

import javax.inject.Inject;
import javax.inject.Singleton;

import io.reactivex.rxjava3.schedulers.Schedulers;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@Singleton
public class UserRepository {
    private static final String TAG = "UserRepository";
    private final UserDao userDao;
    private final UserService userService;

    @Inject
    public UserRepository(UserDao userDao, UserService userService) {
        this.userDao = userDao;
        this.userService = userService;
    }

    public LiveData<List<User>> getAllUsers() {
        return userDao.getAllUsers();
    }

    public LiveData<List<User>> searchUsers(String query) {
        return userDao.searchUsers(query);
    }

    public void refreshUsers() {
        Log.i(TAG, "refreshUsers: Fetching from API...");
        userService.getUser().enqueue(new Callback<List<User>>() {
            @SuppressLint("CheckResult")
            @Override
            public void onResponse(@NonNull Call<List<User>> call, @NonNull Response<List<User>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<User> users = response.body();
                    Log.i(TAG, "onResponse: Success! Received " + users.size() + " users");
                    userDao.insertUsers(users)
                            .subscribeOn(Schedulers.io())
                            .subscribe(() -> Log.i(TAG, "onResponse: Data inserted into DB"),
                                    throwable -> Log.e(TAG, "onResponse: Error inserting into DB", throwable));
                } else {
                    Log.e(TAG, "onResponse: API Error " + response.code() + " " + response.message());
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<User>> call, @NonNull Throwable t) {
                Log.e(TAG, "onFailure: Network error", t);
            }
        });
    }
}
