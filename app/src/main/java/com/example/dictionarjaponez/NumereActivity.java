package com.example.dictionarjaponez;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;

public class NumereActivity extends AppCompatActivity {

    private FrameLayout frameTutorial;
    private ScrollView frameSimboluri;
    private VideoView videoView;
    private LinearLayout simboluriContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_numere);

        // Inițializare componente
        Button btnTutorial = findViewById(R.id.btnTutorial);
        Button btnSimboluri = findViewById(R.id.btnSimboluri);
        frameTutorial = findViewById(R.id.frameTutorial);
        frameSimboluri = findViewById(R.id.frameSimboluri);
        videoView = findViewById(R.id.videoView);
        simboluriContainer = findViewById(R.id.simboluriContainer);

        // Ascultători pentru butoane
        btnTutorial.setOnClickListener(v -> showTutorialFrame());
        btnSimboluri.setOnClickListener(v -> showSimboluriFrame());

        // Inițializare lista simboluri
        initSimboluri();

        Button btnReguli = findViewById(R.id.btnReguli);
        ScrollView frameReguli = findViewById(R.id.frameReguli);

        btnReguli.setOnClickListener(v -> {
            frameTutorial.setVisibility(View.GONE);
            frameSimboluri.setVisibility(View.GONE);
            frameReguli.setVisibility(View.VISIBLE);
        });
    }

    private void showTutorialFrame() {
        frameTutorial.setVisibility(View.VISIBLE);
        frameSimboluri.setVisibility(View.GONE);

        try {
            // Exemplu cu un video din res/raw (crează folderul raw dacă nu există)
            Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.numbers_tutorial);
            videoView.setVideoURI(videoUri);
            videoView.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showSimboluriFrame() {
        frameTutorial.setVisibility(View.GONE);
        frameSimboluri.setVisibility(View.VISIBLE);
    }

    private void initSimboluri() {
        // Lista numerelor (1-10) în japoneză
        String[][] numere = {
                {"一", "いち (ichi)", "1 - Unu"},
                {"二", "に (ni)", "2 - Doi"},
                {"三", "さん (san)", "3 - Trei"},
                {"四", "し/よん (shi/yon)", "4 - Patru"},
                {"五", "ご (go)", "5 - Cinci"},
                {"六", "ろく (roku)", "6 - Șase"},
                {"七", "しち/なな (shichi/nana)", "7 - Șapte"},
                {"八", "はち (hachi)", "8 - Opt"},
                {"九", "く/きゅう (ku/kyuu)", "9 - Nouă"},
                {"十", "じゅう (juu)", "10 - Zece"}
        };

        simboluriContainer.removeAllViews();

        for (String[] numar : numere) {
            addSimbolView(numar[0], numar[1], numar[2]);
        }
    }

    private void addSimbolView(String simbol, String pronuntie, String traducere) {
        View itemView = getLayoutInflater().inflate(R.layout.item_simbol, null);

        TextView tvSimbol = itemView.findViewById(R.id.tvSimbol);
        TextView tvPronuntie = itemView.findViewById(R.id.tvPronuntie);
        TextView tvTraducere = itemView.findViewById(R.id.tvTraducere);

        tvSimbol.setText(simbol);
        tvPronuntie.setText(pronuntie);
        tvTraducere.setText(traducere);

        simboluriContainer.addView(itemView);
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (videoView.isPlaying()) {
            videoView.pause();
        }
    }
}