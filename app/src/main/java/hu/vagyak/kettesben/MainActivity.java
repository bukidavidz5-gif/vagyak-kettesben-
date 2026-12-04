
package hu.vagyak.kettesben;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private final int BACKGROUND = Color.rgb(22, 12, 19);
    private final int GOLD = Color.rgb(218, 180, 105);
    private final int WHITE = Color.WHITE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(BACKGROUND);
        getWindow().setNavigationBarColor(BACKGROUND);

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setGravity(Gravity.CENTER);
        main.setPadding(dp(24), dp(30), dp(24), dp(30));
        main.setBackgroundColor(BACKGROUND);

        TextView symbol = new TextView(this);
        symbol.setText("♥");
        symbol.setTextColor(GOLD);
        symbol.setTextSize(54);
        symbol.setGravity(Gravity.CENTER);
        main.addView(symbol);

        TextView title = new TextView(this);
        title.setText("VÁGYAK\nKETTESBEN");
        title.setTextColor(GOLD);
        title.setTextSize(32);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER);
        main.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("KETTEN. EGY JÁTÉK. KÖZÖS ÉLMÉNYEK.");
        subtitle.setTextColor(WHITE);
        subtitle.setTextSize(11);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, dp(16), 0, dp(40));
        main.addView(subtitle);

        TextView cards = new TextView(this);
        cards.setText("♥  25 NŐI KÁRTYA     ♦  25 FÉRFI KÁRTYA");
        cards.setTextColor(GOLD);
        cards.setTextSize(13);
        cards.setGravity(Gravity.CENTER);
        cards.setPadding(0, dp(20), 0, dp(20));
        main.addView(cards);

        TextView mode = new TextView(this);
        mode.setText("ROMANTIKUS • FOKOZATOSAN MERÉSZ");
        mode.setTextColor(WHITE);
        mode.setTextSize(12);
        mode.setGravity(Gravity.CENTER);
        mode.setPadding(0, dp(12), 0, dp(35));
        main.addView(mode);

        Button start = new Button(this);
        start.setText("JÁTÉK INDÍTÁSA");
        start.setTextColor(BACKGROUND);
        start.setTextSize(16);
        start.setTypeface(Typeface.DEFAULT_BOLD);

        GradientDrawable buttonBg = new GradientDrawable();
        buttonBg.setColor(GOLD);
        buttonBg.setCornerRadius(dp(18));
        start.setBackground(buttonBg);

        main.addView(start, new LinearLayout.LayoutParams(
            -1, dp(58)
        ));

        start.setOnClickListener(v ->
            Toast.makeText(
                this,
                "A játék következő fejlesztési lépése készül!",
                Toast.LENGTH_SHORT
            ).show()
        );

        setContentView(main);
    }

    private int dp(int value) {
        return (int) (value *
            getResources().getDisplayMetrics().density);
    }
  }
          
