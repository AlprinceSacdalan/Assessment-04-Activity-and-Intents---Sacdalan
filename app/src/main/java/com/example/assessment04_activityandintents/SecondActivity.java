package com.example.assessment04_activityandintents;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        final Button backBtn = findViewById(R.id.button2);
        final TextView greetName = findViewById(R.id.greetName);
        final TextView ageText = findViewById(R.id.ageMsg2);
        Intent intent = getIntent();
        String getName;
        String getSex;
        String Prefix;
        String getAge;

        getName = intent.getStringExtra("Your_Name");
        getSex = intent.getStringExtra("Your_Sex");
        getAge = intent.getStringExtra("Your_Age");

        Prefix = "";

        if (getSex != null) {
            if (getSex.equalsIgnoreCase("Female")) {
                Prefix = "Hello, Ms. ";

            } else if (getSex.equalsIgnoreCase("Male")) {
                Prefix = "Hello, Mr. ";
            }

        }

        greetName.setText(Prefix + getName);


        if (getAge != null && !getAge.isEmpty()) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");
            try {
                Date birthDate = dateFormat.parse(getAge);
                int age = calculateAge(birthDate);
                ageText.setText("Your age is: " + age + "!!");
            } catch (ParseException e) {
                ageText.setText("Invalid date format");
                e.printStackTrace();
            }
        }


            backBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(SecondActivity.this, MainActivity.class);
                    startActivity(intent);
                }
            });

    }

    private int calculateAge (Date birthDate){
        Calendar dateofbirth = Calendar.getInstance();
        dateofbirth.setTime(birthDate);
        Calendar today = Calendar.getInstance();
        int age = today.get(Calendar.YEAR) - dateofbirth.get(Calendar.YEAR);
        if (today.get(Calendar.DAY_OF_YEAR) < dateofbirth.get(Calendar.DAY_OF_YEAR)) {
            age--;
        }
        return age;

    }

}