package com.example.todoapp.di;

import android.content.Context;

import com.example.todoapp.database.TaskDb;
import com.example.todoapp.database.UserDao;
import com.example.todoapp.database.services.TaskService;
import com.example.todoapp.database.services.UserService;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

@Module
@InstallIn(SingletonComponent.class)
public class AppModule {

    @Provides
    @Singleton
    public static TaskDb provideDatabase(@ApplicationContext Context context) {
        return TaskDb.getINSTANCE(context);
    }

    @Provides
    public static UserDao provideUserDao(TaskDb db) {
        return db.userDao();
    }

    @Provides
    @Singleton
    public static Retrofit provideRetrofit() {
        return new Retrofit.Builder()
                .baseUrl("https://raw.githubusercontent.com/toladev0/TodoApp/refs/heads/main/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }

    @Provides
    public static UserService provideUserService(Retrofit retrofit) {
        return retrofit.create(UserService.class);
    }

    @Provides
    public static TaskService provideTaskService(Retrofit retrofit) {
        return retrofit.create(TaskService.class);
    }
}
