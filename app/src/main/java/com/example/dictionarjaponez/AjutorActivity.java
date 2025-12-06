package com.example.dictionarjaponez;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class AjutorActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ajutor);

        // Opțional: Activează butonul de back în ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish(); // Închide activitatea când se apasă back
        return true;
    }
}