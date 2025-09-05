package com.example.shoppinglistapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ShoppingAdapter adapter;
    private final List<ShoppingItem> data = new ArrayList<>();

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etName = findViewById(R.id.etItemName);
        EditText etQty = findViewById(R.id.etQty);
        Button btnAdd = findViewById(R.id.btnAddItem);
        RecyclerView rv = findViewById(R.id.rvShopping);

        adapter = new ShoppingAdapter();
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

        data.add(new ShoppingItem("Leche", 2));
        data.add(new ShoppingItem("Pan", 1));
        adapter.setData(data);

        btnAdd.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String qstr = etQty.getText().toString().trim();
            if (name.isEmpty() || qstr.isEmpty()) return;
            int q = 1;
            try { q = Integer.parseInt(qstr); } catch (NumberFormatException ignored) {}
            ShoppingItem it = new ShoppingItem(name, q);
            data.add(it);
            adapter.add(it);
            etName.setText(""); etQty.setText("");
        });

        ItemTouchHelper.SimpleCallback swipe = new ItemTouchHelper.SimpleCallback(0,
                ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
            @Override public boolean onMove(RecyclerView r, RecyclerView.ViewHolder vH, RecyclerView.ViewHolder t) { return false; }
            @Override public void onSwiped(RecyclerView.ViewHolder vH, int dir) {
                int pos = vH.getAdapterPosition();
                data.remove(pos);
                adapter.removeAt(pos);
            }
        };
        new ItemTouchHelper(swipe).attachToRecyclerView(rv);
    }
}
