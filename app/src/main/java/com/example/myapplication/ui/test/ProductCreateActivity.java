package com.example.myapplication.ui.test;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import com.example.myapplication.R;
import com.example.myapplication.data.AppDatabase;
import com.example.myapplication.data.entity.ProductEntity;

public class ProductCreateActivity extends AppCompatActivity {


    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_create);

        db = Room.databaseBuilder(
                getApplicationContext(),
                AppDatabase.class,
                "market-db"
        ).allowMainThreadQueries().build();

        EditText etName = findViewById(R.id.etName);
        EditText etPrice = findViewById(R.id.etPrice);
        Button btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString();
            int price = Integer.parseInt(etPrice.getText().toString());

            db.productDao().insert(new ProductEntity(name, price));

            finish(); // 돌아가기
        });
    }
}