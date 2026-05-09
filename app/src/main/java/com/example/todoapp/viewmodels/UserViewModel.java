package com.example.todoapp.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import com.example.todoapp.models.User;
import com.example.todoapp.repositories.UserRepository;
import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class UserViewModel extends ViewModel {
    private final UserRepository repository;
    private final MutableLiveData<String> searchQuery = new MutableLiveData<>("");
    public final LiveData<List<User>> users;

    @Inject
    public UserViewModel(UserRepository repository) {
        this.repository = repository;
        
        users = Transformations.switchMap(searchQuery, query -> {
            if (query == null || query.isEmpty()) {
                return repository.getAllUsers();
            } else {
                return repository.searchUsers(query);
            }
        });
    }

    public void setSearchQuery(String query) {
        searchQuery.setValue(query);
    }

    public void refreshUsers() {
        repository.refreshUsers();
    }
}
