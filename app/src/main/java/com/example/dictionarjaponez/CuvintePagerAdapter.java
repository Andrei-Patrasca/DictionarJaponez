package com.example.dictionarjaponez;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class CuvintePagerAdapter extends FragmentStateAdapter {

    public CuvintePagerAdapter(FragmentActivity fa) {
        super(fa);
    }

    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return new CuvinteFragment("Salutări", getSalutari());
            case 1: return new CuvinteFragment("Mâncare", getMancare());
            case 2: return new CuvinteFragment("Casă", getCasa());
            case 3: return new CuvinteFragment("Urgențe", getUrgente());
            case 4: return new CuvinteFragment("Verbe", getVerbe());
            default: return new Fragment();
        }
    }

    @Override
    public int getItemCount() {
        return 5;
    }

    private String[][] getSalutari() {
        return new String[][]{
                {"こんにちは", "Konnichiwa", "Bună ziua"},
                {"おはよう", "Ohayou", "Bună dimineața"},
                {"こんばんは", "Konbanwa", "Bună seara"},
                {"さようなら", "Sayounara", "La revedere"},
                {"ありがとう", "Arigatou", "Mulțumesc"},
                {"すみません", "Sumimasen", "Scuzați-mă"}
        };
    }

    private String[][] getMancare() {
        return new String[][]{
                {"ごはん", "Gohan", "Orez"},
                {"みず", "Mizu", "Apă"},
                {"さかな", "Sakana", "Pește"},
                {"にく", "Niku", "Carne"},
                {"やさい", "Yasai", "Legume"},
                {"くだもの", "Kudamono", "Fructe"},
                {"パン", "Pan", "Pâine"},
                {"ぎゅうにゅう", "Gyuunyuu", "Lapte"}
        };
    }

    private String[][] getCasa() {
        return new String[][]{
                {"いえ", "Ie", "Casă"},
                {"へや", "Heya", "Cameră"},
                {"だいどころ", "Daidokoro", "Bucătărie"},
                {"トイレ", "Toire", "Toaletă"},
                {"おふろ", "Ofuro", "Cadă"},
                {"ドア", "Doa", "Ușă"},
                {"まど", "Mado", "Fereastră"},
                {"いす", "Isu", "Scaun"}
        };
    }

    private String[][] getUrgente() {
        return new String[][]{
                {"たすけて", "Tasukete", "Ajutor!"},
                {"きけん", "Kiken", "Pericol"},
                {"びょういん", "Byouin", "Spital"},
                {"けが", "Kega", "Rănire"},
                {"ひなん", "Hinan", "Refugiu"},
                {"かじ", "Kaji", "Incendiu"},
                {"きゅうきゅうしゃ", "Kyuukyuusha", "Ambulanță"},
                {"けいさつ", "Keisatsu", "Poliție"}
        };
    }

    private String[][] getVerbe() {
        return new String[][]{
                {"たべる", "Taberu", "A mânca"},
                {"のむ", "Nomu", "A bea"},
                {"いく", "Iku", "A merge"},
                {"くる", "Kuru", "A veni"},
                {"する", "Suru", "A face"},
                {"みる", "Miru", "A vedea"},
                {"きく", "Kiku", "A asculta"},
                {"はなす", "Hanasu", "A vorbi"},
                {"よむ", "Yomu", "A citi"},
                {"かく", "Kaku", "A scrie"}
        };
    }
}