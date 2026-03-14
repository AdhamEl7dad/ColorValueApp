package com.example.colorvalue.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.colorvalue.data.model.ColorEntity;
import com.example.colorvalue.data.repository.ColorRepository;

import java.util.List;

public class ColorViewModel extends AndroidViewModel {

    private final ColorRepository repository;
    private final LiveData<List<ColorEntity>> allColors;

    public ColorViewModel(@NonNull Application application) {
        super(application);
        repository = new ColorRepository(application);
        allColors = repository.getAllColors();
    }

    public LiveData<List<ColorEntity>> getAllColors() {
        return allColors;
    }

    public LiveData<ColorEntity> getColorById(int id) {
        return repository.getColorById(id);
    }

    public void insert(ColorEntity color) {
        repository.insert(color);
    }

    public void delete(ColorEntity color) {
        repository.delete(color);
    }
}
