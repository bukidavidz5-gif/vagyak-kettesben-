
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
    {"Lótuszülés","Üljetek egymással szemben, kényelmes keresztezett lábtartásban. Öleljétek át egymást, ha jólesik.","60"},
    {"Összefonódás","Feküdjetek egymás mellé, és kulcsoljátok össze a kezeteket.","60"},
    {"Királyi ölelés","Az egyik fél üljön kényelmesen, a másik bújjon hozzá.","45"},
    {"Oldalsó ölelés","Feküdjetek egymással szemben az oldalatokra, és simuljatok össze.","60"},
    {"Arc a szívhez","Helyezd a fejed a párod mellkasára, és hallgassátok egymás szívverését.","60"},
    {"Lassú csók","Csókolózzatok lassan, csak ha mindketten szeretnétek.","45"},
    {"Tükörmozdulat","Mutass három lassú mozdulatot, amelyet a párod utánoz.","60"},
    {"Közös egyensúly","Álljatok egymással szemben, fogjátok meg egymás kezét, és próbáljatok együtt egyensúlyozni.","45"},
    {"Pillangóülés","Üljetek szembe egymással, talpatokat érintsétek össze, és fogjátok meg egymás kezét.","60"},
    {"Ölelő pihenő","Helyezkedjetek el kényelmesen összebújva, és pihenjetek együtt.","90"},
    {"Közös nyújtózás","Végezzetek egymás mellett egy lassú, kényelmes nyújtózást.","60"},
    {"Homlokérintés","Érintsétek össze a homlokotokat, és tartsatok szemkontaktust.","30"},
    {"Kéz a kézben","Simítsd végig a párod tenyerét, majd cseréljetek.","45"},
    {"Közös hullám","Üljetek egymás mellett, és utánozzátok egymás lassú mozdulatait.","60"},
    {"Párnás póz","Alkossatok kényelmes, egymást átölelő pózt párnákkal.","60"},
    {"Szerelmes tekintet","Nézzetek egymás szemébe egy teljes percig.","60"},
    {"Lábfejérintés","Üljetek szembe, és finoman érintsétek össze a lábfejeteket.","45"},
    {"Közös ringás","Ölelkezve ringatózzatok lassan.","60"},
    {"Váll a vállhoz","Üljetek összeérő vállakkal, és mondjatok egymásnak egy kedves emléket.","60"},
    {"Kényelmes kanálpóz","Feküdjetek egymás mögött oldalt, kényelmesen összebújva.","60"},
    {"Páros nyújtás","Fogjátok meg egymás kezét, és végezzetek finom, fájdalommentes nyújtást.","60"},
    {"Csók vagy bók","Válassz: egy csók vagy három őszinte bók.","30"},
    {"Közös fantázia","Mesélj el egy romantikus közös pillanatot, amit szívesen átélnél.","90"},
    {"Póztervező","Találjatok ki egy saját, kényelmes Kámaszútra-ihlette pózt.","90"},
    {"Nagy összebújás","Válasszatok egy kedvenc páros pózt, és maradjatok benne kényelmesen.","120"}
};

String[][] menCards = {
    {"Lótuszölelés","Üljetek egymással szemben, és öleljétek át egymást kényelmesen.","60"},
    {"Kanálpóz","Feküdjetek egymás mögött oldalt, és simuljatok össze.","60"},
    {"Pillangóülés","Üljetek szembe, talpatokat érintsétek össze, és fogjátok meg egymás kezét.","60"},
    {"Arc a szívhez","Hajtsd a fejed a párod mellkasára, és pihenjetek együtt.","60"},
    {"Homlokcsók","Adj egy homlokcsókot, ha a párod is szeretné.","30"},
    {"Tükörpóz","Mutass egy lassú mozdulatsort, amelyet a párod utánoz.","60"},
    {"Oldalsó összebújás","Feküdjetek egymással szemben az oldalatokra, és öleljétek át egymást.","60"},
    {"Közös egyensúly","Álljatok szembe, fogjátok meg egymás kezét, és tartsatok egyensúlyt.","45"},
    {"Párnás pihenő","Helyezkedjetek el kényelmesen párnák segítségével.","60"},
    {"Lassú csók","Csókolózzatok lassan, ha mindketten szeretnétek.","45"},
    {"Kézsimítás","Finoman simítsd végig a párod tenyerét, majd cseréljetek.","45"},
    {"Ölelő tánc","Ölelkezve ringatózzatok lassan, mintha táncolnátok.","60"},
    {"Vállmasszázs","Adj a párodnak egy gyengéd vállmasszázst.","90"},
    {"Lábfejérintés","Üljetek szembe, és finoman érintsétek össze a lábfejeteket.","45"},
    {"Közös nyújtás","Fogjátok meg egymás kezét, és nyújtózzatok óvatosan.","60"},
    {"Szemkontaktus","Nézzetek egymás szemébe mosolyogva.","45"},
    {"Királyi ölelés","Az egyik fél üljön kényelmesen, a másik bújjon hozzá.","60"},
    {"Összefonódás","Feküdjetek egymás mellé, és kulcsoljátok össze a kezeteket.","60"},
    {"Közös hullám","Utánozzátok egymás lassú mozdulatait.","60"},
    {"Szerelmes vallomás","Mondd el, mitől érzed magad közel a párodhoz.","60"},
    {"Kényelmes póz","Alkossatok egy saját, kényelmes páros pózt.","90"},
    {"Csók vagy bók","Válassz: egy csók vagy három őszinte bók.","30"},
    {"Közös fantázia","Mesélj egy romantikus közös pillanatról, amelyre vágysz.","90"},
    {"Pózcsere","Válasszatok egy új, kényelmes Kámaszútra-ihlette pózt.","90"},
    {"Nagy finálé","Válasszátok ki a kedvenc páros pózotokat, és pihenjetek együtt.","120"}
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
