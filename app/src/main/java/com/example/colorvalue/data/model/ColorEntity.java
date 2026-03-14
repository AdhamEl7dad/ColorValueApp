package com.example.colorvalue.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "colors")
public class ColorEntity {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private int red;
    private int green;
    private int blue;
    private String hexCode;
    private String colorName;

    public ColorEntity(int red, int green, int blue, String hexCode, String colorName) {
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.hexCode = hexCode;
        this.colorName = colorName;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getRed() { return red; }
    public void setRed(int red) { this.red = red; }

    public int getGreen() { return green; }
    public void setGreen(int green) { this.green = green; }

    public int getBlue() { return blue; }
    public void setBlue(int blue) { this.blue = blue; }

    public String getHexCode() { return hexCode; }
    public void setHexCode(String hexCode) { this.hexCode = hexCode; }

    public String getColorName() { return colorName; }
    public void setColorName(String colorName) { this.colorName = colorName; }
}
