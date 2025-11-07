package com.example.task_manager;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddTaskActivity extends AppCompatActivity {

    public static final String NEW_ITEM_TAG = "new_item";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        EditText editTextItem = findViewById(R.id.adding_text);
        Button buttonSave = findViewById(R.id.button_save);
        Button buttonCancel = findViewById(R.id.button_cancel);
        buttonSave.setOnClickListener(view ->{
                String newItem = editTextItem.getText().toString();
                Intent resultIntent = new Intent();
                resultIntent.putExtra(NEW_ITEM_TAG, newItem);
                setResult(Activity.RESULT_OK, resultIntent);
                finish();
        });

        buttonCancel.setOnClickListener(view -> {
                finish();
        });

    }
}