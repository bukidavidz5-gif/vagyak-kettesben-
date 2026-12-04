
package hu.vagyak.kettesben;

import android.app.Activity;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;
import android.view.View;
import java.util.*;

public class MainActivity extends Activity {

    int bg = Color.rgb(22,12,19);
    int gold = Color.rgb(218,180,105);
    int white = Color.WHITE;
    int burgundy = Color.rgb(125,35,65);

    String woman = "Nő";
    String man = "Férfi";

    int turn = 0;
    int completed = 0;
    int skipped = 0;

    ArrayList<Integer> womenDeck = new ArrayList<>();
    ArrayList<Integer> menDeck = new ArrayList<>();

    TextView playerView, cardTitle, cardText, timerView, progress;
    Button timerButton, completeButton, skipButton;

    CountDownTimer timer;
    long remaining = 0;
    boolean running = false;

    String[][] womenCards = {
        {"Romantikus tekintet","Nézz a párod szemébe, és mondj neki három kedves dolgot.", "30"},
        {"Közel hozzád","Üljetek egymással szemben, és fogjátok meg egymás kezét.", "45"},
        {"Csók kihívás","Lepd meg a párodat egy gyengéd csókkal, ha mindketten szeretnétek.", "30"},
        {"Tükörpóz","Válassz egy elegáns pózt, amit a párodnak le kell utánoznia.", "60"},
        {"Titkos kívánság","Súgj a párod fülébe egy romantikus kívánságot.", "45"},
        {"Ölelés","Öleld meg a párodat legalább fél percig.", "30"},
        {"Közös ritmus","Mozogjatok együtt lassú, képzeletbeli zenére.", "60"},
        {"Kézcsók","Adj a párod kezére egy gyengéd csókot.", "30"},
        {"Pózválasztás","Mutass egy romantikus páros pózt.", "60"},
        {"Dicséret","Mondj öt dolgot, amit szeretsz a párodban.", "60"},
        {"Közelítés","Lassan közelítsetek egymáshoz, amíg összeér a homlokotok.", "45"},
        {"Masszázs","Adj a párodnak egy rövid vállmasszázst.", "90"},
        {"Szerelmes vallomás","Mondd el, miért választanád újra a párodat.", "60"},
        {"Csábító mosoly","Próbáld meg mosolyra fakasztani a párodat.", "45"},
        {"Közös póz","Alkossatok együtt egy különleges páros pózt.", "60"},
        {"Romantikus tánc","Táncoljatok együtt egy képzeletbeli lassú zenére.", "90"},
        {"Kívánság","Mondj egy közös programot, amire vágysz.", "45"},
        {"Szemkontaktus","Nézzetek egymás szemébe mosolygás nélkül.", "60"},
        {"Ölelős póz","Válasszatok egy kényelmes, ölelős pózt.", "45"},
        {"Emlék","Meséld el a kedvenc közös emlékedet.", "90"},
        {"Közeledés","Közeledj a párodhoz egy kedves gesztussal.", "45"},
        {"Bókok","Adj három különböző bókot a párodnak.", "60"},
        {"Közös kihívás","Találjatok ki egy új páros pózt.", "90"},
        {"Romantikus pillanat","Tartsatok egy perc csendes, összebújós pillanatot.", "60"},
        {"Nagy finálé","Válasszatok egy közös romantikus feladatot.", "120"}
    };

    String[][] menCards = {
        {"Lovagias gesztus","Fogd meg a párod kezét, és mondj neki valami szépet.", "30"},
        {"Szemkontaktus","Nézz a párod szemébe, és mosolyogj rá.", "30"},
        {"Gyengéd csók","Adj a párodnak egy gyengéd csókot, ha szeretné.", "30"},
        {"Póz kihívás","Mutass egy romantikus páros pózt.", "60"},
        {"Dicséret","Mondj három dolgot, amit különösen szeretsz benne.", "45"},
        {"Ölelés","Öleld át a párodat, és maradjatok így fél percig.", "30"},
        {"Masszázs","Adj egy rövid vállmasszázst a párodnak.", "90"},
        {"Romantikus tánc","Hívd el a párodat egy lassú táncra.", "90"},
        {"Kézcsók","Adj egy gyengéd csókot a párod kezére.", "30"},
        {"Közös póz","Találjatok ki egy különleges páros pózt.", "60"},
        {"Vallomás","Mondd el, miért különleges számodra a párod.", "60"},
        {"Csábító mosoly","Próbáld meg elvarázsolni egy mosollyal.", "45"},
        {"Közelség","Üljetek közel egymáshoz, és fogjátok meg egymás kezét.", "45"},
        {"Kívánság","Mondj egy romantikus közös kívánságot.", "45"},
        {"Tükörpóz","Utánozd le a párod által mutatott pózt.", "60"},
        {"Közös emlék","Meséld el a kedvenc közös emlékedet.", "90"},
        {"Figyelmesség","Tegyél valami kedveset a párodért.", "60"},
        {"Homlokcsók","Adj egy gyengéd csókot a párod homlokára.", "30"},
        {"Ölelős kihívás","Találjatok ki egy új ölelős pózt.", "60"},
        {"Meglepetés","Találj ki egy romantikus meglepetést.", "90"},
        {"Közös ritmus","Mozogjatok együtt lassú ritmusban.", "60"},
        {"Bókok","Mondj öt dolgot, amit csodálsz benne.", "60"},
        {"Közeledés","Közeledj a párodhoz egy kedves gesztussal.", "45"},
        {"Romantikus pillanat","Tartsatok egy perc közös, meghitt pillanatot.", "60"},
        {"Nagy finálé","Válasszatok együtt egy romantikus kihívást.", "120"}
    };

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        showStart();
    }

    int dp(int n) {
        return (int)(n * getResources().getDisplayMetrics().density);
    }

    GradientDrawable shape(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(18));
        return d;
    }

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setPadding(dp(8),dp(10),dp(8),dp(10));
        return t;
    }

    Button button(String value) {
        Button b = new Button(this);
        b.setText(value);
        b.setTextColor(bg);
        b.setTextSize(15);
        b.setTypeface(null, Typeface.BOLD);
        b.setBackground(shape(gold));
        return b;
    }

    LinearLayout layout() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setGravity(Gravity.CENTER);
        l.setPadding(dp(22),dp(20),dp(22),dp(20));
        l.setBackgroundColor(bg);
        return l;
    }

    void showStart() {
        LinearLayout root = layout();

        root.addView(text("♥",48,gold));
        root.addView(text("VÁGYAK\nKETTESBEN",32,gold));
        root.addView(text("KÉT JÁTÉKOS • 50 KÁRTYA",14,white));

        EditText w = new EditText(this);
        w.setSingleLine(true);
        w.setHint("Női játékos neve");
        w.setHintTextColor(gold);
        w.setTextColor(white);
        root.addView(w);

        EditText m = new EditText(this);
        m.setSingleLine(true);
        m.setHint("Férfi játékos neve");
        m.setHintTextColor(gold);
        m.setTextColor(white);
        root.addView(m);

        Button start = button("JÁTÉK INDÍTÁSA");
        root.addView(start,new LinearLayout.LayoutParams(-1,dp(58)));

        start.setOnClickListener(v -> {
            woman = w.getText().toString().trim();
            man = m.getText().toString().trim();

            if(woman.isEmpty()) woman = "Nő";
            if(man.isEmpty()) man = "Férfi";

            turn = 0;
            completed = 0;
            skipped = 0;

            womenDeck.clear();
            menDeck.clear();

            for(int i=0;i<25;i++) {
                womenDeck.add(i);
                menDeck.add(i);
            }

            Collections.shuffle(womenDeck);
            Collections.shuffle(menDeck);

            showGame();
        });

        setContentView(root);
    }

    void showGame() {
        if(turn >= 50) {
            showEnd();
            return;
        }

        if(timer != null) timer.cancel();
        running = false;

        boolean femaleTurn = turn % 2 == 0;
        int index = femaleTurn
            ? womenDeck.get(turn / 2)
            : menDeck.get(turn / 2);

        String[] card = femaleTurn
            ? womenCards[index] : menCards[index];

        LinearLayout root = layout();

        playerView = text(
            "♥ " + (femaleTurn ? woman : man) + " KÖRE",
            23, gold
        );

        root.addView(playerView);
        root.addView(text("KÁRTYA " + (turn + 1) + " / 50",14,white));

        LinearLayout cardBox = new LinearLayout(this);
        cardBox.setOrientation(LinearLayout.VERTICAL);
        cardBox.setGravity(Gravity.CENTER);
        cardBox.setPadding(dp(15),dp(20),dp(15),dp(20));
        cardBox.setBackground(shape(burgundy));

        cardBox.addView(text(
            femaleTurn ? "NŐI KÁRTYA" : "FÉRFI KÁRTYA",
            13,gold
        ));

        cardTitle = text(card[0],26,white);
        cardTitle.setTypeface(null,Typeface.BOLD);
        cardBox.addView(cardTitle);

        cardText = text(card[1],17,white);
        cardBox.addView(cardText);

        root.addView(cardBox,new LinearLayout.LayoutParams(
            -1,dp(230)
        ));

        remaining = Long.parseLong(card[2]);
        timerView = text("⏳ " + remaining + " mp",30,gold);
        root.addView(timerView);

        timerButton = button("HOMOKÓRA INDÍTÁSA");
        root.addView(timerButton,new LinearLayout.LayoutParams(
            -1,dp(55)
        ));

        timerButton.setOnClickListener(v -> startTimer());

        completeButton = button("✓ FELADAT TELJESÍTVE");
        root.addView(completeButton,new LinearLayout.LayoutParams(
            -1,dp(55)
        ));

        completeButton.setOnClickListener(v -> {
            completed++;
            nextTurn();
        });

        skipButton = button("KIHAGYÁS");
        root.addView(skipButton,new LinearLayout.LayoutParams(
            -1,dp(50)
        ));

        skipButton.setOnClickListener(v -> {
            skipped++;
            nextTurn();
        });

        progress = text(
            "Teljesítve: " + completed +
            "   Kihagyva: " + skipped,
            13,white
        );

        root.addView(progress);
        root.addView(text(
            "Mindkét játékos bármikor megállíthatja a játékot.",
            11,gold
        ));

        setContentView(root);
    }

    void startTimer() {
        if(running) return;

        running = true;
        timerButton.setEnabled(false);
        timerButton.setText("HOMOKÓRA FUT");

        timer = new CountDownTimer(remaining * 1000,1000) {
            public void onTick(long millis) {
                remaining = (millis + 999) / 1000;
                timerView.setText("⏳ " + remaining + " mp");
            }

            public void onFinish() {
                remaining = 0;
                running = false;
                timerView.setText("⌛ LEJÁRT AZ IDŐ!");
                timerButton.setText("IDŐ LEJÁRT");
                Toast.makeText(
                    MainActivity.this,
                    "Lejárt a homokóra!",
                    Toast.LENGTH_LONG
                ).show();
            }
        }.start();
    }

    void nextTurn() {
        if(timer != null) timer.cancel();
        running = false;
        turn++;
        showGame();
    }

    void showEnd() {
        LinearLayout root = layout();

        root.addView(text("♥",55,gold));
        root.addView(text("JÁTÉK VÉGE",30,gold));
        root.addView(text(
            "Teljesített feladatok: " + completed,
            20,white
        ));
        root.addView(text(
            "Kihagyott feladatok: " + skipped,
            20,white
        ));

        Button again = button("ÚJ JÁTÉK");
        root.addView(again,new LinearLayout.LayoutParams(
            -1,dp(60)
        ));

        again.setOnClickListener(v -> showStart());

        setContentView(root);
    }

    @Override
    protected void onDestroy() {
        if(timer != null) timer.cancel();
        super.onDestroy();
    }
}
