package com.example.colorvalue.data.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.colorvalue.data.db.ColorDao;
import com.example.colorvalue.data.db.ColorDatabase;
import com.example.colorvalue.data.model.ColorEntity;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ColorRepository {

    private final ColorDao colorDao;
    private final LiveData<List<ColorEntity>> allColors;
    private final ExecutorService executor;

    public ColorRepository(Application application) {
        ColorDatabase db = ColorDatabase.getInstance(application);
        colorDao = db.colorDao();
        allColors = colorDao.getAllColors();
        executor = Executors.newSingleThreadExecutor();
    }

    public LiveData<List<ColorEntity>> getAllColors() {
        return allColors;
    }

    public LiveData<ColorEntity> getColorById(int id) {
        return colorDao.getColorById(id);
    }

    public void insert(ColorEntity color) {
        executor.execute(() -> colorDao.insert(color));
    }

    public void delete(ColorEntity color) {
        executor.execute(() -> colorDao.delete(color));
    }
}
