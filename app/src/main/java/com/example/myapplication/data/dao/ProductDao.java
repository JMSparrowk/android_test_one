package com.example.myapplication.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.myapplication.data.entity.ProductEntity;

import java.util.List;

@Dao
public interface ProductDao {

    @Insert
    void insert(ProductEntity productEntity);

    @Query("SELECT * FROM products")
    List<ProductEntity> getAll();

}
