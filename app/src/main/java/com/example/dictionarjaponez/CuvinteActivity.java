package com.example.dictionarjaponez;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class CuvinteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cuvinte);

        ViewPager2 viewPager = findViewById(R.id.viewPager);
        TabLayout tabLayout = findViewById(R.id.tabLayout);

        // Creăm adapterul pentru ViewPager2
        CuvintePagerAdapter adapter = new CuvintePagerAdapter(this);
        viewPager.setAdapter(adapter);

        // Conectăm TabLayout cu ViewPager2
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0: tab.setText("Salutări"); break;
                case 1: tab.setText("Mâncare"); break;
                case 2: tab.setText("Casa"); break;
                case 3: tab.setText("Urgențe"); break;
                case 4: tab.setText("Verbe"); break;
            }
        }).attach();
    }

}