package com.example.dictionarjaponez;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class AlfabetActivity extends AppCompatActivity {

    private ScrollView frameHiragana, frameKatakana, frameKanji;
    private LinearLayout hiraganaContainer, katakanaContainer, kanjiContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alfabet);

        // Inițializare componente
        Button btnHiragana = findViewById(R.id.btnHiragana);
        Button btnKatakana = findViewById(R.id.btnKatakana);
        Button btnKanji = findViewById(R.id.btnKanji);

        frameHiragana = findViewById(R.id.frameHiragana);
        frameKatakana = findViewById(R.id.frameKatakana);
        frameKanji = findViewById(R.id.frameKanji);

        hiraganaContainer = findViewById(R.id.hiraganaContainer);
        katakanaContainer = findViewById(R.id.katakanaContainer);
        kanjiContainer = findViewById(R.id.kanjiContainer);

        // Ascultători butoane
        btnHiragana.setOnClickListener(v -> showFrame(frameHiragana, frameKatakana, frameKanji));
        btnKatakana.setOnClickListener(v -> showFrame(frameKatakana, frameHiragana, frameKanji));
        btnKanji.setOnClickListener(v -> showFrame(frameKanji, frameHiragana, frameKatakana));

        // Încărcare date
        loadHiraganaData();
        loadKatakanaData();
        loadKanjiData();
    }

    private void showFrame(ScrollView frameToShow, ScrollView... framesToHide) {
        frameToShow.setVisibility(View.VISIBLE);
        for (ScrollView frame : framesToHide) {
            frame.setVisibility(View.GONE);
        }
    }

    private void loadHiraganaData() {
        String[][][] hiraganaGroups = {
                // Vocale de bază
                {
                        {"あ", "a"}, {"い", "i"}, {"う", "u"}, {"え", "e"}, {"お", "o"}
                },
                // K-line
                {
                        {"か", "ka"}, {"き", "ki"}, {"く", "ku"}, {"け", "ke"}, {"こ", "ko"},
                        {"が", "ga"}, {"ぎ", "gi"}, {"ぐ", "gu"}, {"げ", "ge"}, {"ご", "go"}
                },
                // S-line
                {
                        {"さ", "sa"}, {"し", "shi"}, {"す", "su"}, {"せ", "se"}, {"そ", "so"},
                        {"ざ", "za"}, {"じ", "ji"}, {"ず", "zu"}, {"ぜ", "ze"}, {"ぞ", "zo"}
                },
                // T-line
                {
                        {"た", "ta"}, {"ち", "chi"}, {"つ", "tsu"}, {"て", "te"}, {"と", "to"},
                        {"だ", "da"}, {"ぢ", "ji"}, {"づ", "zu"}, {"で", "de"}, {"ど", "do"}
                },
                // N-line
                {
                        {"な", "na"}, {"に", "ni"}, {"ぬ", "nu"}, {"ね", "ne"}, {"の", "no"}
                },
                // H-line
                {
                        {"は", "ha"}, {"ひ", "hi"}, {"ふ", "fu"}, {"へ", "he"}, {"ほ", "ho"},
                        {"ば", "ba"}, {"び", "bi"}, {"ぶ", "bu"}, {"べ", "be"}, {"ぼ", "bo"},
                        {"ぱ", "pa"}, {"ぴ", "pi"}, {"ぷ", "pu"}, {"ぺ", "pe"}, {"ぽ", "po"}
                },
                // M-line
                {
                        {"ま", "ma"}, {"み", "mi"}, {"む", "mu"}, {"め", "me"}, {"も", "mo"}
                },
                // Y-line
                {
                        {"や", "ya"}, {"ゆ", "yu"}, {"よ", "yo"}
                },
                // R-line
                {
                        {"ら", "ra"}, {"り", "ri"}, {"る", "ru"}, {"れ", "re"}, {"ろ", "ro"}
                },
                // W-line și caractere speciale
                {
                        {"わ", "wa"}, {"を", "wo"}, {"ん", "n"}
                },
//                // Caractere mici (youon)
//                {
//                        {"きゃ", "kya"}, {"きゅ", "kyu"}, {"きょ", "kyo"},
//                        {"しゃ", "sha"}, {"しゅ", "shu"}, {"しょ", "sho"},
//                        {"ちゃ", "cha"}, {"ちゅ", "chu"}, {"ちょ", "cho"},
//                        {"にゃ", "nya"}, {"にゅ", "nyu"}, {"にょ", "nyo"},
//                        {"ひゃ", "hya"}, {"ひゅ", "hyu"}, {"ひょ", "hyo"},
//                        {"みゃ", "mya"}, {"みゅ", "myu"}, {"みょ", "myo"},
//                        {"りゃ", "rya"}, {"りゅ", "ryu"}, {"りょ", "ryo"},
//                        {"ぎゃ", "gya"}, {"ぎゅ", "gyu"}, {"ぎょ", "gyo"},
//                        {"じゃ", "ja"}, {"じゅ", "ju"}, {"じょ", "jo"},
//                        {"びゃ", "bya"}, {"びゅ", "byu"}, {"びょ", "byo"},
//                        {"ぴゃ", "pya"}, {"ぴゅ", "pyu"}, {"ぴょ", "pyo"}
//                }
        };

        // Adăugăm titluri pentru fiecare grup
        String[] groupTitles = {
                "Vocale de bază",
                "K-line (k/g)",
                "S-line (s/z)",
                "T-line (t/d)",
                "N-line",
                "H-line (h/b/p)",
                "M-line",
                "Y-line",
                "R-line",
                "W-line și speciale"
//                "Combinații (youon)"
        };

        for (int i = 0; i < hiraganaGroups.length; i++) {
            // Adăugăm titlul grupului
            addGroupTitle(hiraganaContainer, groupTitles[i]);

            // Adăugăm caracterele
            for (String[] character : hiraganaGroups[i]) {
                addCharacterCard(hiraganaContainer, character[0], character[1]);
            }
        }
    }

    // Metodă auxiliară pentru adăugare titlu grup
    private void addGroupTitle(LinearLayout container, String title) {
        TextView titleView = new TextView(this);
        titleView.setText(title);
        titleView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18);
        titleView.setTypeface(null, Typeface.BOLD);
        titleView.setTextColor(0xFF6A1B9A); // Purple 700 în hex ARGB
        titleView.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));
        titleView.setPadding(0, 24, 0, 8);

        container.addView(titleView);

    }

    private void loadKatakanaData() {
        String[][][] katakanaGroups = {
                // Vocale de bază
                {
                        {"ア", "a"}, {"イ", "i"}, {"ウ", "u"}, {"エ", "e"}, {"オ", "o"}
                },
                // K-line
                {
                        {"カ", "ka"}, {"キ", "ki"}, {"ク", "ku"}, {"ケ", "ke"}, {"コ", "ko"},
                        {"ガ", "ga"}, {"ギ", "gi"}, {"グ", "gu"}, {"ゲ", "ge"}, {"ゴ", "go"}
                },
                // S-line
                {
                        {"サ", "sa"}, {"シ", "shi"}, {"ス", "su"}, {"セ", "se"}, {"ソ", "so"},
                        {"ザ", "za"}, {"ジ", "ji"}, {"ズ", "zu"}, {"ゼ", "ze"}, {"ゾ", "zo"}
                },
                // T-line
                {
                        {"タ", "ta"}, {"チ", "chi"}, {"ツ", "tsu"}, {"テ", "te"}, {"ト", "to"},
                        {"ダ", "da"}, {"ヂ", "ji"}, {"ヅ", "zu"}, {"デ", "de"}, {"ド", "do"}
                },
                // N-line
                {
                        {"ナ", "na"}, {"ニ", "ni"}, {"ヌ", "nu"}, {"ネ", "ne"}, {"ノ", "no"}
                },
                // H-line
                {
                        {"ハ", "ha"}, {"ヒ", "hi"}, {"フ", "fu"}, {"ヘ", "he"}, {"ホ", "ho"},
                        {"バ", "ba"}, {"ビ", "bi"}, {"ブ", "bu"}, {"ベ", "be"}, {"ボ", "bo"},
                        {"パ", "pa"}, {"ピ", "pi"}, {"プ", "pu"}, {"ペ", "pe"}, {"ポ", "po"}
                },
                // M-line
                {
                        {"マ", "ma"}, {"ミ", "mi"}, {"ム", "mu"}, {"メ", "me"}, {"モ", "mo"}
                },
                // Y-line
                {
                        {"ヤ", "ya"}, {"ユ", "yu"}, {"ヨ", "yo"}
                },
                // R-line
                {
                        {"ラ", "ra"}, {"リ", "ri"}, {"ル", "ru"}, {"レ", "re"}, {"ロ", "ro"}
                },
                // W-line și caractere speciale
                {
                        {"ワ", "wa"}, {"ヲ", "wo"}, {"ン", "n"},
                        {"・", "/"}, {"ー", "-"} // Linie de lungime și separator
                },
                // Caractere mici (youon)
                {
                        {"キャ", "kya"}, {"キュ", "kyu"}, {"キョ", "kyo"},
                        {"シャ", "sha"}, {"シュ", "shu"}, {"ショ", "sho"},
                        {"チャ", "cha"}, {"チュ", "chu"}, {"チョ", "cho"},
                        {"ニャ", "nya"}, {"ニュ", "nyu"}, {"ニョ", "nyo"},
                        {"ヒャ", "hya"}, {"ヒュ", "hyu"}, {"ヒョ", "hyo"},
                        {"ミャ", "mya"}, {"ミュ", "myu"}, {"ミョ", "myo"},
                        {"リャ", "rya"}, {"リュ", "ryu"}, {"リョ", "ryo"},
                        {"ギャ", "gya"}, {"ギュ", "gyu"}, {"ギョ", "gyo"},
                        {"ジャ", "ja"}, {"ジュ", "ju"}, {"ジョ", "jo"},
                        {"ビャ", "bya"}, {"ビュ", "byu"}, {"ビョ", "byo"},
                        {"ピャ", "pya"}, {"ピュ", "pyu"}, {"ピョ", "pyo"}
                },
                // Caractere suplimentare
                {
                        {"ヴァ", "va"}, {"ヴィ", "vi"}, {"ヴ", "vu"}, {"ヴェ", "ve"}, {"ヴォ", "vo"},
                        {"ファ", "fa"}, {"フィ", "fi"}, {"フェ", "fe"}, {"フォ", "fo"},
                        {"ティ", "ti"}, {"ディ", "di"}, {"トゥ", "tu"}, {"ドゥ", "du"}
                }
        };

        // Titluri pentru grupe
        String[] groupTitles = {
                "Vocale de bază",
                "K-line (k/g)",
                "S-line (s/z)",
                "T-line (t/d)",
                "N-line",
                "H-line (h/b/p)",
                "M-line",
                "Y-line",
                "R-line",
                "W-line și speciale",
                "Combinații (youon)",
                "Caractere moderne"
        };

        for (int i = 0; i < katakanaGroups.length; i++) {
            addGroupTitle(katakanaContainer, groupTitles[i]);

            // Creăm un GridLayout cu 2 coloane
            GridLayout gridLayout = new GridLayout(this);
            gridLayout.setColumnCount(2); // Doar 2 coloane
            gridLayout.setPadding(8, 8, 8, 16);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 8, 0, 16);
            gridLayout.setLayoutParams(params);

            for (String[] character : katakanaGroups[i]) {
                // Creăm un card individual pentru fiecare caracter
                LinearLayout card = new LinearLayout(this);
                card.setOrientation(LinearLayout.VERTICAL);
                card.setGravity(Gravity.CENTER);
                card.setBackgroundResource(R.drawable.character_bg);
                card.setPadding(16, 16, 16, 16);

                GridLayout.LayoutParams cardParams = new GridLayout.LayoutParams();
                cardParams.width = 0;
                cardParams.height = GridLayout.LayoutParams.WRAP_CONTENT;
                cardParams.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
                cardParams.setMargins(8, 8, 8, 8);
                card.setLayoutParams(cardParams);

                // Adăugăm caracterul
                TextView charView = new TextView(this);
                charView.setText(character[0]);
                charView.setTextSize(36);
                charView.setTypeface(Typeface.DEFAULT_BOLD);
                charView.setGravity(Gravity.CENTER);
                charView.setPadding(0, 0, 0, 8);

                // Adăugăm pronunția
                TextView pronView = new TextView(this);
                pronView.setText(character[1]);
                pronView.setTextSize(18);
                pronView.setGravity(Gravity.CENTER);

                card.addView(charView);
                card.addView(pronView);
                gridLayout.addView(card);
            }

            katakanaContainer.addView(gridLayout);
        }
    }

    private void loadKanjiData() {
        String[][][] kanjiGroups = {
                // Numere
                {
                        {"一", "いち (ichi)", "unu"},
                        {"二", "に (ni)", "doi"},
                        {"三", "さん (san)", "trei"},
                        {"四", "し/よん (shi/yon)", "patru"},
                        {"五", "ご (go)", "cinci"},
                        {"六", "ろく (roku)", "șase"},
                        {"七", "しち/なな (shichi/nana)", "șapte"},
                        {"八", "はち (hachi)", "opt"},
                        {"九", "く/きゅう (ku/kyuu)", "nouă"},
                        {"十", "じゅう (juu)", "zece"},
                        {"百", "ひゃく (hyaku)", "100"},
                        {"千", "せん (sen)", "1000"},
                        {"万", "まん (man)", "10.000"}
                },
                // Zile ale săptămânii
                {
                        {"日", "にち (nichi)", "zi/soare (duminică)"},
                        {"月", "げつ (getsu)", "lună (luni)"},
                        {"火", "か (ka)", "foc (marți)"},
                        {"水", "すい (sui)", "apă (miercuri)"},
                        {"木", "もく (moku)", "lemn (joi)"},
                        {"金", "きん (kin)", "aur (vineri)"},
                        {"土", "ど (do)", "pământ (sâmbătă)"}
                },
                // Elemente de bază
                {
                        {"人", "ひと (hito)", "persoană"},
                        {"大", "だい (dai)", "mare"},
                        {"小", "しょう (shou)", "mic"},
                        {"山", "やま (yama)", "munte"},
                        {"川", "かわ (kawa)", "râu"},
                        {"口", "くち (kuchi)", "gură"},
                        {"手", "て (te)", "mână"},
                        {"目", "め (me)", "ochi"}
                },
                // Familie
                {
                        {"父", "ちち (chichi)", "tată"},
                        {"母", "はは (haha)", "mamă"},
                        {"子", "こ (ko)", "copil"},
                        {"兄", "あに (ani)", "frate mai mare"},
                        {"弟", "おとうと (otouto)", "frate mai mic"},
                        {"姉", "あね (ane)", "soră mai mare"},
                        {"妹", "いもうと (imouto)", "soră mai mică"}
                },
                // Timp
                {
                        {"年", "ねん (nen)", "an"},
                        {"月", "つき (tsuki)", "lună (luna calendaristică)"},
                        {"日", "ひ (hi)", "zi"},
                        {"時", "じ (ji)", "oră/timp"},
                        {"分", "ふん/ぷん (fun/pun)", "minut"},
                        {"今", "いま (ima)", "acum"},
                        {"先", "さき (saki)", "viitor/trecut (depinde de context)"}
                },
                // Locuri și direcții
                {
                        {"上", "うえ (ue)", "sus"},
                        {"下", "した (shita)", "jos"},
                        {"中", "なか (naka)", "mijloc/înăuntru"},
                        {"右", "みぎ (migi)", "dreapta"},
                        {"左", "ひだり (hidari)", "stânga"},
                        {"出", "で (de)", "a ieși"},
                        {"入", "はい (hai)", "a intra"}
                },
                // Verbe comune
                {
                        {"行", "い (i)", "a merge"},
                        {"来", "く (ku)", "a veni"},
                        {"見", "み (mi)", "a vedea"},
                        {"聞", "き (ki)", "a auzi"},
                        {"食", "た (ta)", "a mânca"},
                        {"飲", "の (no)", "a bea"},
                        {"言", "い (i)", "a spune"}
                }
        };

        String[] groupTitles = {
                "Numere",
                "Zile ale săptămânii",
                "Elemente de bază",
                "Familie",
                "Timp",
                "Locuri și direcții",
                "Verbe comune"
        };

        for (int i = 0; i < kanjiGroups.length; i++) {
            addGroupTitle(kanjiContainer, groupTitles[i]);

            // Creăm un GridLayout cu 2 coloane
            GridLayout gridLayout = new GridLayout(this);
            gridLayout.setColumnCount(2);
            gridLayout.setPadding(8, 8, 8, 16);

            for (String[] kanji : kanjiGroups[i]) {
                View card = getLayoutInflater().inflate(R.layout.item_kanji, null);

                TextView tvKanji = card.findViewById(R.id.tvKanji);
                TextView tvReading = card.findViewById(R.id.tvReading);
                TextView tvMeaning = card.findViewById(R.id.tvMeaning);

                tvKanji.setText(kanji[0]);
                tvReading.setText(kanji[1]);
                tvMeaning.setText(kanji[2]);

                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = 0;
                params.height = GridLayout.LayoutParams.WRAP_CONTENT;
                params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
                params.setMargins(8, 8, 8, 8);
                card.setLayoutParams(params);

                gridLayout.addView(card);
            }

            kanjiContainer.addView(gridLayout);
        }
    }

    private void addCharacterCard(LinearLayout container, String character, String pronunciation) {
        View card = getLayoutInflater().inflate(R.layout.item_character, null);

        TextView tvChar = card.findViewById(R.id.tvCharacter);
        TextView tvPron = card.findViewById(R.id.tvPronunciation);

        tvChar.setText(character);
        tvPron.setText(pronunciation);

        container.addView(card);
    }
}