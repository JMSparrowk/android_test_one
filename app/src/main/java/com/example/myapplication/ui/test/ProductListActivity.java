package com.example.myapplication.ui.test;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import com.example.myapplication.R;
import com.example.myapplication.common.ProductAdapter;
import com.example.myapplication.data.AppDatabase;
import com.example.myapplication.data.entity.ProductEntity;

import java.util.List;

public class ProductListActivity extends AppCompatActivity {

    private AppDatabase db;
    private ProductAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_list);

        db = Room.databaseBuilder(
                getApplicationContext(),
                AppDatabase.class,
                "market-db"
        ).allowMainThreadQueries().build();

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        Button btnAdd = findViewById(R.id.btnAdd);

        adapter = new ProductAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            startActivity(new Intent(this, ProductCreateActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<ProductEntity> list = db.productDao().getAll();
        adapter.setItems(list);
    }
}
