    package com.example.dictionarjaponez;

    import androidx.appcompat.app.AppCompatActivity;
    import android.content.Intent;
    import android.os.Bundle;
    import android.os.Handler;
    import android.view.View;
    import android.widget.Button;
    import com.airbnb.lottie.LottieAnimationView;

    public class MainActivity extends AppCompatActivity {

        private LottieAnimationView animationView;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);

            animationView = findViewById(R.id.animation_view);

            // Ascultători pentru butoane
            Button btnAlfabet = findViewById(R.id.btnAlfabet);
            Button btnCuvinte = findViewById(R.id.btnCuvinte);
            Button btnNumere = findViewById(R.id.btnNumere);
            Button btnAjutor = findViewById(R.id.btnAjutor);

            btnAlfabet.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity.this, AlfabetActivity.class));
            });

            btnCuvinte.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity.this, CuvinteActivity.class));
            });

            btnNumere.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity.this, NumereActivity.class));
            });

            btnAjutor.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity.this, AjutorActivity.class));
            });

            // Ascunde butoanele inițial
            btnAlfabet.setVisibility(View.INVISIBLE);
            btnCuvinte.setVisibility(View.INVISIBLE);
            btnNumere.setVisibility(View.INVISIBLE);
            btnAjutor.setVisibility(View.INVISIBLE);

            // După ce animația se termină, afișează butoanele
            new Handler().postDelayed(() -> {
                animationView.setVisibility(View.GONE);
                btnAlfabet.setVisibility(View.VISIBLE);
                btnCuvinte.setVisibility(View.VISIBLE);
                btnNumere.setVisibility(View.VISIBLE);
                btnAjutor.setVisibility(View.VISIBLE);
            }, 3000); // 3 secunde



        }
    }