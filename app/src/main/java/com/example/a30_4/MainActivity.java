package com.example.a30_4;



import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText editCustomer, editProduct, editAmount;
    Button btnInsert, btnDisplay;
    ListView listPurchases;

    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editCustomer = findViewById(R.id.editCustomer);
        editProduct = findViewById(R.id.editProduct);
        editAmount = findViewById(R.id.editAmount);

        btnInsert = findViewById(R.id.btnInsert);
        btnDisplay = findViewById(R.id.btnDisplay);
        listPurchases = findViewById(R.id.listPurchases);

        db = new DBHelper(this);

        btnInsert.setOnClickListener(v -> {
            db.insertPurchase(
                    editCustomer.getText().toString(),
                    editProduct.getText().toString(),
                    editAmount.getText().toString()
            );

            editCustomer.setText("");
            editProduct.setText("");
            editAmount.setText("");
        });

        btnDisplay.setOnClickListener(v -> loadPurchases());
    }

    private void loadPurchases() {
        Cursor c = db.getAllPurchases();
        ArrayList<String> list = new ArrayList<>();

        while (c.moveToNext()) {
            String id = c.getString(0);
            String customer = c.getString(1);
            String product = c.getString(2);
            String amount = c.getString(3);

            list.add(id + ". " + customer + " | " + product + " | " + amount);
        }

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, list);

        listPurchases.setAdapter(adapter);
    }
}
