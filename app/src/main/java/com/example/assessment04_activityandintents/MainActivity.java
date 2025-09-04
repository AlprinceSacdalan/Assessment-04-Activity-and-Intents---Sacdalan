package com.example.assessment04_activityandintents;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

         String [] sex = new String[] {"Male", "Female"};
         ArrayAdapter<String> adapter = new ArrayAdapter<>(
                 this,
                 R.layout.dropdownbox,
                 sex
         );

         AutoCompleteTextView autoCompleteTextView = findViewById(R.id.autoCompleteTextView);
         autoCompleteTextView.setAdapter(adapter);
         autoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
             @Override
             public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                 Toast.makeText(MainActivity.this, autoCompleteTextView.getText().toString(), Toast.LENGTH_SHORT).show();
             }
         });

        final Button btnOnclick = findViewById(R.id.button);
        final TextInputEditText name  = findViewById(R.id.tFName);
        final AutoCompleteTextView gender = findViewById(R.id.autoCompleteTextView);
        final TextInputEditText birthdate = findViewById(R.id.datetF);

         btnOnclick.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {
               Intent intent = new Intent(MainActivity.this, SecondActivity.class);
               String getName;
               String getSex;
               String getAge;
                getName = name.getText().toString();
                getSex = gender.getText().toString();
                getAge = birthdate.getText().toString();
               intent.putExtra("Your_Name", getName);
               intent.putExtra("Your_Sex", getSex);
               intent.putExtra("Your_Age", getAge );
               startActivity(intent);
             }
         });





    }
}