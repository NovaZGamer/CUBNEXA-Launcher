
package com.cubnexa.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.graphics.drawable.GradientDrawable;
import android.widget.Toast;

public class MainActivity extends Activity {

    int blue = Color.rgb(0, 145, 255);
    int dark = Color.rgb(5, 8, 16);
    Handler handler = new Handler();
    Runnable introRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        enableFullscreen();
        showIntro();
    }

    void enableFullscreen() {
        getWindow().setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        );

        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN
            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
            | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
            | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
            | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
            | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        );
    }

    GradientDrawable makeBackground(int color, int radius) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(radius);
        return bg;
    }

    TextView makeText(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    void showIntro() {

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(25, 25, 25, 25);
        root.setBackgroundColor(dark);

        TextView logo = makeText("CUBNEXA", 40, Color.WHITE);
        logo.setGravity(Gravity.CENTER);
        logo.setTypeface(null, Typeface.BOLD);

        TextView slogan = makeText(
            "POWER YOUR MINECRAFT", 14, blue);
        slogan.setGravity(Gravity.CENTER);
        slogan.setTypeface(null, Typeface.BOLD);

        TextView edition = makeText(
            "JAVA EDITION  •  ANDROID LAUNCHER",
            10, Color.LTGRAY);
        edition.setGravity(Gravity.CENTER);

        TextView loading = makeText(
            "INITIALIZING LAUNCHER...", 11, blue);
        loading.setGravity(Gravity.CENTER);

        TextView skip = makeText(
            "SKIP INTRO  →", 13, Color.WHITE);
        skip.setGravity(Gravity.CENTER);
        skip.setPadding(35, 17, 35, 17);
        skip.setBackground(makeBackground(
            Color.rgb(18, 35, 58), 40));

        root.addView(logo);
        root.addView(slogan);

        TextView gap1 = makeText("", 30, Color.WHITE);
        root.addView(gap1);

        TextView line = makeText(
            "━━━━━━━━━━━━━━━━", 17, blue);
        line.setGravity(Gravity.CENTER);
        root.addView(line);

        TextView gap2 = makeText("", 15, Color.WHITE);
        root.addView(gap2);

        root.addView(edition);
        root.addView(loading);

        TextView gap3 = makeText("", 35, Color.WHITE);
        root.addView(gap3);
        root.addView(skip);

        setContentView(root);
        enableFullscreen();

        AlphaAnimation animation =
            new AlphaAnimation(0.25f, 1f);
        animation.setDuration(1000);
        animation.setRepeatMode(
            AlphaAnimation.REVERSE);
        animation.setRepeatCount(
            AlphaAnimation.INFINITE);

        logo.startAnimation(animation);

        skip.setOnClickListener(v -> {
            handler.removeCallbacksAndMessages(null);
            showDashboard();
        });

        introRunnable = () -> showDashboard();
        handler.postDelayed(introRunnable, 3500);
    }

    void showDashboard() {

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 28, 22, 25);
        root.setBackgroundColor(dark);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(dark);

        TextView logo = makeText(
            "CUBNEXA", 31, Color.WHITE);
        logo.setTypeface(null, Typeface.BOLD);
        root.addView(logo);

        TextView slogan = makeText(
            "POWER YOUR MINECRAFT", 12, blue);
        slogan.setTypeface(null, Typeface.BOLD);
        root.addView(slogan);

        TextView edition = makeText(
            "JAVA EDITION  •  LAUNCHER V1",
            11, Color.LTGRAY);
        edition.setPadding(0, 18, 0, 22);
        root.addView(edition);

        TextView welcome = makeText(
            "WELCOME TO YOUR WORLD", 20, Color.WHITE);
        welcome.setTypeface(null, Typeface.BOLD);
        root.addView(welcome);

        TextView description = makeText(
            "Your Minecraft journey starts here.",
            13, Color.LTGRAY);
        description.setPadding(0, 8, 0, 20);
        root.addView(description);

        addCard(root, "GAME MANAGER",
            "Minecraft Java Edition  •  Versions");

        addCard(root, "PERFORMANCE",
            "RAM  •  FPS  •  Resolution  •  Graphics");

        addCard(root, "MOD MANAGER",
            "Fabric  •  Forge  •  Mods");

        addCard(root, "GAME FILES",
            "Worlds  •  Screenshots  •  Configs");

        addCard(root, "CONTROLS",
            "Touch  •  Keyboard  •  Mouse");

        addCard(root, "SETTINGS",
            "Language  •  Theme  •  Updates");

        TextView play = makeText(
            "▶  PLAY MINECRAFT", 17, Color.WHITE);
        play.setGravity(Gravity.CENTER);
        play.setTypeface(null, Typeface.BOLD);
        play.setPadding(15, 21, 15, 21);
        play.setBackground(makeBackground(blue, 18));

        LinearLayout.LayoutParams playParams =
            new LinearLayout.LayoutParams(-1, -2);
        playParams.setMargins(0, 12, 0, 20);
        root.addView(play, playParams);

        play.setOnClickListener(v ->
            Toast.makeText(this,
                "Minecraft engine is not connected yet.",
                Toast.LENGTH_LONG).show()
        );

        TextView footer = makeText(
            "CUBNEXA  •  POWER YOUR MINECRAFT",
            10, Color.GRAY);
        footer.setGravity(Gravity.CENTER);
        root.addView(footer);

        scroll.addView(root);
        setContentView(scroll);
        enableFullscreen();
    }

    void addCard(LinearLayout root,
                 String title, String detail) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 18, 18, 18);
        card.setBackground(makeBackground(
            Color.rgb(17, 29, 47), 18));

        TextView heading = makeText(
            title, 15, blue);
        heading.setTypeface(null, Typeface.BOLD);

        TextView subtitle = makeText(
            detail, 12, Color.LTGRAY);
        subtitle.setPadding(0, 7, 0, 0);

        card.addView(heading);
        card.addView(subtitle);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 0, 0, 13);

        root.addView(card, params);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
