package com.cubnexa.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    LinearLayout root;
    int blue = Color.rgb(0, 145, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showDashboard();
    }

    void showDashboard() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 35, 22, 25);
        root.setBackgroundColor(Color.rgb(5, 8, 16));

        TextView logo = new TextView(this);
        logo.setText("CUBNEXA");
        logo.setTextColor(Color.WHITE);
        logo.setTextSize(30);
        logo.setTypeface(null, Typeface.BOLD);
        root.addView(logo);

        TextView slogan = new TextView(this);
        slogan.setText("POWER YOUR WORLD");
        slogan.setTextColor(blue);
        slogan.setTextSize(12);
        root.addView(slogan);

        addCard("GAME MANAGER", "Minecraft Java Edition");
        addCard("PERFORMANCE", "RAM • FPS • Graphics");
        addCard("MOD MANAGER", "Fabric • Forge");
        addCard("GAME FILES", "Worlds • Screenshots • Logs");
        addCard("CONTROLS", "Touch • Keyboard • Mouse");
        addCard("SETTINGS", "Language • Theme • Updates");

        TextView play = new TextView(this);
        play.setText("▶  PLAY GAME");
        play.setTextColor(Color.WHITE);
        play.setTextSize(18);
        play.setGravity(Gravity.CENTER);
        play.setTypeface(null, Typeface.BOLD);
        play.setBackgroundColor(blue);
        play.setPadding(15, 20, 15, 20);

        play.setOnClickListener(v ->
            Toast.makeText(this,
                "Game engine integration is coming!",
                Toast.LENGTH_LONG).show()
        );

        root.addView(play);
        setContentView(root);
    }

    void addCard(String title, String detail) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 15, 18, 15);
        card.setBackgroundColor(Color.rgb(18, 27, 43));

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                -1, -2
            );
        params.setMargins(0, 18, 0, 0);

        TextView heading = new TextView(this);
        heading.setText(title);
        heading.setTextColor(blue);
        heading.setTextSize(16);
        heading.setTypeface(null, Typeface.BOLD);

        TextView sub = new TextView(this);
        sub.setText(detail);
        sub.setTextColor(Color.LTGRAY);
        sub.setTextSize(13);

        card.addView(heading);
        card.addView(sub);
        root.addView(card, params);
    }
}
