package com.example.myapplication.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "products")
public class ProductEntity {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;
    public int price;

    public ProductEntity(String name, int price) {
        this.name = name;
        this.price = price;
    }
}
