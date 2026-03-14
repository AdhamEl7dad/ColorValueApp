package com.example.colorvalue.data.db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.colorvalue.data.model.ColorEntity;

import java.util.List;

@Dao
public interface ColorDao {

    @Insert
    void insert(ColorEntity color);

    @Delete
    void delete(ColorEntity color);

    @Query("SELECT * FROM colors ORDER BY id DESC")
    LiveData<List<ColorEntity>> getAllColors();

    @Query("SELECT * FROM colors WHERE id = :id")
    LiveData<ColorEntity> getColorById(int id);
}
