
package com.cubnexa.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.widget.LinearLayout;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    int blue = Color.rgb(0, 145, 255);
    int dark = Color.rgb(5, 8, 16);
    int panel = Color.rgb(15, 27, 44);
    int white = Color.WHITE;

    Handler handler = new Handler();

    LinearLayout pageContent;
    String activePage = "HOME";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        fullscreen();
        showIntro();
    }

    // FULL SCREEN
    void fullscreen() {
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

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) fullscreen();
    }

    GradientDrawable bg(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    LinearLayout.LayoutParams params(int w, int h) {
        return new LinearLayout.LayoutParams(w, h);
    }

    void showIntro() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setBackgroundColor(dark);
        root.setPadding(20, 20, 20, 20);

        TextView logo = text("CUBNEXA", 42, white);
        logo.setGravity(Gravity.CENTER);
        logo.setTypeface(null, Typeface.BOLD);

        TextView slogan = text(
            "POWER YOUR MINECRAFT", 14, blue);
        slogan.setGravity(Gravity.CENTER);
        slogan.setTypeface(null, Typeface.BOLD);

        TextView edition = text(
            "JAVA EDITION  •  ANDROID LAUNCHER",
            10, Color.LTGRAY);
        edition.setGravity(Gravity.CENTER);

        TextView loading = text(
            "INITIALIZING...", 11, blue);
        loading.setGravity(Gravity.CENTER);

        TextView skip = text("SKIP INTRO  →", 12, white);
        skip.setGravity(Gravity.CENTER);
        skip.setPadding(30, 16, 30, 16);
        skip.setBackground(bg(panel, 40));

        root.addView(logo);
        root.addView(slogan);

        TextView gap = text("", 35, white);
        root.addView(gap);

        TextView line = text(
            "━━━━━━━━━━━━━━━━", 16, blue);
        line.setGravity(Gravity.CENTER);
        root.addView(line);

        TextView gap2 = text("", 25, white);
        root.addView(gap2);

        root.addView(edition);
        root.addView(loading);

        TextView gap3 = text("", 35, white);
        root.addView(gap3);

        root.addView(skip);

        setContentView(root);
        fullscreen();

        AlphaAnimation animation =
            new AlphaAnimation(0.15f, 1f);
        animation.setDuration(1100);
        animation.setRepeatMode(
            AlphaAnimation.REVERSE);
        animation.setRepeatCount(
            AlphaAnimation.INFINITE);

        logo.startAnimation(animation);

        skip.setOnClickListener(v -> {
            handler.removeCallbacksAndMessages(null);
            showMain();
        });

        handler.postDelayed(() -> showMain(), 4000);
    }

    // MAIN APP
    void showMain() {
        activePage = "HOME";

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(dark);

        // TOP HEADER
        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(18, 12, 18, 12);
        header.setBackgroundColor(dark);

        LinearLayout brand = new LinearLayout(this);
        brand.setOrientation(LinearLayout.VERTICAL);

        TextView logo = text("CUBNEXA", 23, white);
        logo.setTypeface(null, Typeface.BOLD);

        TextView tagline = text(
            "POWER YOUR MINECRAFT", 9, blue);
        tagline.setTypeface(null, Typeface.BOLD);

        brand.addView(logo);
        brand.addView(tagline);

        header.addView(brand,
            new LinearLayout.LayoutParams(0, -2, 1));

        TextView settings = text("⚙", 25, white);
        settings.setGravity(Gravity.CENTER);
        settings.setPadding(12, 8, 12, 8);
        settings.setOnClickListener(v -> openPage("SETTINGS"));
        header.addView(settings);

        root.addView(header);

        // PAGE CONTENT
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(dark);

        pageContent = new LinearLayout(this);
        pageContent.setOrientation(LinearLayout.VERTICAL);
        pageContent.setPadding(16, 12, 16, 20);

        scroll.addView(pageContent);

        root.addView(scroll,
            new LinearLayout.LayoutParams(
                -1, 0, 1
            )
        );

        // BOTTOM NAVIGATION
        LinearLayout nav = new LinearLayout(this);
        nav.setGravity(Gravity.CENTER);
        nav.setBackgroundColor(Color.rgb(9, 17, 29));
        nav.setPadding(3, 9, 3, 9);

        addNav(nav, "⌂", "HOME");
        addNav(nav, "▣", "VERSIONS");
        addNav(nav, "◇", "MODS");
        addNav(nav, "▤", "FILES");
        addNav(nav, "⚙", "SETTINGS");

        root.addView(nav);

        setContentView(root);
        fullscreen();
        renderPage();
    }

    void addNav(LinearLayout nav, String icon, String name) {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setGravity(Gravity.CENTER);

        TextView symbol = text(icon, 21,
            activePage.equals(name) ? blue : Color.LTGRAY);
        symbol.setGravity(Gravity.CENTER);

        TextView label = text(name, 9,
            activePage.equals(name) ? blue : Color.LTGRAY);
        label.setGravity(Gravity.CENTER);
        label.setTypeface(null, Typeface.BOLD);

        item.addView(symbol);
        item.addView(label);

        item.setOnClickListener(v -> openPage(name));

        nav.addView(item,
            new LinearLayout.LayoutParams(0, -2, 1));
    }

    void openPage(String name) {
        activePage = name;
        showMain();
    }

    void renderPage() {
        pageContent.removeAllViews();

        switch (activePage) {
            case "HOME":
                homePage();
                break;
            case "VERSIONS":
                simplePage("GAME VERSIONS",
                    "Choose and manage Minecraft versions.",
                    new String[]{
                        "LATEST VERSION",
                        "1.21.x",
                        "1.20.x",
                        "1.19.x"
                    });
                break;
            case "MODS":
                simplePage("MOD MANAGER",
                    "Manage your mod loader and mods.",
                    new String[]{
                        "FABRIC",
                        "FORGE",
                        "NEOFORGE",
                        "INSTALLED MODS"
                    });
                break;
            case "FILES":
                simplePage("GAME FILES",
                    "Your Minecraft data and files.",
                    new String[]{
                        "WORLDS",
                        "SCREENSHOTS",
                        "CONFIGS",
                        "LOGS"
                    });
                break;
            case "SETTINGS":
                simplePage("SETTINGS",
                    "Customize your launcher.",
                    new String[]{
                        "PERFORMANCE",
                        "RAM SETTINGS",
                        "CONTROLS",
                        "LANGUAGE",
                        "ABOUT CUBNEXA"
                    });
                break;
        }
    }

    void homePage() {
        TextView welcome = text(
            "WELCOME BACK", 12, blue);
        welcome.setTypeface(null, Typeface.BOLD);
        pageContent.addView(welcome);

        TextView title = text(
            "YOUR WORLD.", 29, white);
        title.setTypeface(null, Typeface.BOLD);
        title.setPadding(0, 5, 0, 2);
        pageContent.addView(title);

        TextView subtitle = text(
            "Ready for your next adventure?",
            12, Color.LTGRAY);
        subtitle.setPadding(0, 0, 0, 18);
        pageContent.addView(subtitle);

        // GAME HERO PANEL
        LinearLayout hero = new LinearLayout(this);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setPadding(18, 20, 18, 20);
        hero.setBackground(bg(
            Color.rgb(16, 38, 65), 22));

        TextView game = text(
            "MINECRAFT", 25, white);
        game.setTypeface(null, Typeface.BOLD);
        hero.addView(game);

        TextView edition = text(
            "JAVA EDITION", 11, blue);
        edition.setTypeface(null, Typeface.BOLD);
        edition.setPadding(0, 3, 0, 15);
        hero.addView(edition);

        TextView version = text(
            "SELECTED VERSION: Not installed",
            11, Color.LTGRAY);
        hero.addView(version);

        TextView play = text(
            "▶   PLAY GAME", 17, white);
        play.setGravity(Gravity.CENTER);
        play.setTypeface(null, Typeface.BOLD);
        play.setPadding(12, 19, 12, 19);
        play.setBackground(bg(blue, 15));

        LinearLayout.LayoutParams playParams =
            params(-1, -2);
        playParams.setMargins(0, 20, 0, 0);
        hero.addView(play, playParams);

        play.setOnClickListener(v ->
            Toast.makeText(this,
                "Minecraft engine is not connected yet.",
                Toast.LENGTH_LONG).show()
        );

        addPanel(hero);
        
        TextView tools = text(
            "LAUNCHER TOOLS", 15, white);
        tools.setTypeface(null, Typeface.BOLD);
        tools.setPadding(0, 22, 0, 12);
        pageContent.addView(tools);

        addFeature("▣", "GAME VERSIONS",
            "Select your Minecraft version", "VERSIONS");

        addFeature("◇", "MOD MANAGER",
            "Fabric • Forge • NeoForge", "MODS");

        addFeature("▤", "GAME FILES",
            "Worlds • Screenshots • Configs", "FILES");

        addFeature("⚡", "PERFORMANCE",
            "RAM • FPS • Graphics", "SETTINGS");

        addFeature("⌨", "CONTROLS",
            "Touch • Keyboard • Mouse", "SETTINGS");
    }

    void addPanel(LinearLayout view) {
        LinearLayout.LayoutParams p =
            params(-1, -2);
        p.setMargins(0, 0, 0, 4);
        pageContent.addView(view, p);
    }

    void addFeature(String icon, String title,
                    String detail, String page) {

        LinearLayout card = new LinearLayout(this);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(15, 15, 15, 15);
        card.setBackground(bg(panel, 16));

        TextView symbol = text(icon, 24, blue);
        symbol.setGravity(Gravity.CENTER);
        card.addView(symbol);

        LinearLayout labels = new LinearLayout(this);
        labels.setOrientation(LinearLayout.VERTICAL);
        labels.setPadding(14, 0, 0, 0);

        TextView heading = text(title, 13, white);
        heading.setTypeface(null, Typeface.BOLD);

        TextView sub = text(detail, 10, Color.LTGRAY);
        sub.setPadding(0, 4, 0, 0);

        labels.addView(heading);
        labels.addView(sub);

        card.addView(labels,
            new LinearLayout.LayoutParams(0, -2, 1));

        TextView arrow = text("›", 25, blue);
        card.addView(arrow);

        LinearLayout.LayoutParams p =
            params(-1, -2);
        p.setMargins(0, 0, 0, 10);
        pageContent.addView(card, p);

        card.setOnClickListener(v -> openPage(page));
    }

    void simplePage(String title, String description,
                    String[] options) {

        TextView heading = text(title, 24, white);
        heading.setTypeface(null, Typeface.BOLD);
        pageContent.addView(heading);

        TextView desc = text(
            description, 12, Color.LTGRAY);
        desc.setPadding(0, 8, 0, 20);
        pageContent.addView(desc);

        for (String option : options) {
            addFeature("◆", option,
                "Configuration is not connected yet.",
                activePage);
        }
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
