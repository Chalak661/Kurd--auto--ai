
package com.kurdauto.ai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {

    LinearLayout main;

    int gold = Color.rgb(190, 145, 35);
    int dark = Color.rgb(45, 48, 45);
    int white = Color.WHITE;
    int soft = Color.rgb(250, 247, 238);

    String[] parts = {
        "بڵۆکی مەکینە - Engine Block",
        "پیستۆن - Piston",
        "کرانک شافت - Crankshaft",
        "کام شافت - Camshaft",
        "ڤاڵڤەکان - Valves",
        "پەمپی ڕۆن - Oil Pump",
        "پەمپی ئاو - Water Pump",
        "سیستەمی سووتەمەنی - Fuel System",
        "سیستەمی ساردکردنەوە - Cooling System",
        "بوجی - Spark Plugs",
        "کویل - Ignition Coils",
        "مانیفۆڵدی هەوا - Intake Manifold"
    };

    String[] icons = {
        "⚙️", "🔩", "🔄", "⚙️",
        "🔧", "🛢️", "💧", "⛽",
        "🌡️", "⚡", "🔌", "🌬️"
    };

    String[] descriptions = {
        "بڵۆکی مەکینە جەستەی سەرەکی مەکینەیە و سیلێندەرەکان لەخۆ دەگرێت.",
        "پیستۆن هێزی سووتانەوە دەگۆڕێت بۆ جووڵەی مکانیکی.",
        "کرانک شافت جووڵەی پیستۆن دەگۆڕێت بۆ سووڕانەوە.",
        "کام شافت کردنەوە و داخستنی ڤاڵڤەکان کۆنترۆڵ دەکات.",
        "ڤاڵڤەکان چوونەژوورەوەی هەوا و دەرچوونی گاز کۆنترۆڵ دەکەن.",
        "پەمپی ڕۆن ڕۆن دەگەیەنێت بە بەشە جووڵاوەکانی مەکینە.",
        "پەمپی ئاو شلەی ساردکەرەوە لە سیستەمدا دەخولێنێتەوە.",
        "سیستەمی سووتەمەنی بەنزین دەگەیەنێت بە مەکینە.",
        "سیستەمی ساردکردنەوە پلەی گەرمی مەکینە ڕێک دەخات.",
        "بوجی جرقە دروست دەکات بۆ سووتاندنی تێکەڵەی هەوا و بەنزین.",
        "کویل ڤۆڵتاژی پێویست بۆ جرقەی بوجی دابین دەکات.",
        "مانیفۆڵدی هەوا هەوا دابەش دەکات بۆ سیلێندەرەکان."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    GradientDrawable background(int color, int stroke) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(28);
        bg.setStroke(2, stroke);
        return bg;
    }

    TextView makeText(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setPadding(12, 14, 12, 14);
        t.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        return t;
    }

    void setup(String title) {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(white);

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setGravity(Gravity.CENTER_HORIZONTAL);
        main.setPadding(20, 25, 20, 30);

        TextView heading = makeText(title, 28, gold);
        main.addView(heading);

        scroll.addView(main);
        setContentView(scroll);
    }

    void addButton(String icon, String label, Runnable action) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(12, 10, 12, 10);
        row.setBackground(background(soft, gold));

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 10, 0, 10);

        TextView symbol = makeText(icon, 30, gold);
        symbol.setBackground(background(white, gold));
        row.addView(symbol, new LinearLayout.LayoutParams(75, 75));

        TextView title = makeText(label, 19, gold);
        title.setGravity(Gravity.CENTER);
        row.addView(title, new LinearLayout.LayoutParams(
            0, -2, 1
        ));

        main.addView(row, params);

        row.setOnClickListener(v -> action.run());
    }

    void showHome() {
        setup("KURD AUTO AI");

        main.addView(makeText("🚙", 65, gold));

        main.addView(makeText(
            "زیرەکی دەستکردی ئۆتۆمبێل",
            23, gold
        ));

        main.addView(makeText(
            "Jeep Liberty 2007\nEngine 3.7L V6",
            21, dark
        ));

        addButton("🔧", "پارچەکانی مەکینە",
            () -> showParts());

        addButton("🔍", "دیاریکردنی کێشە",
            () -> showInfo("دیاریکردنی کێشە",
                "بەشی دیاریکردنی کێشە لە قۆناغی دروستکردندایە."));

        addButton("🛠️", "فێرکاری چاککردنەوە",
            () -> showInfo("فێرکاری چاککردنەوە",
                "فێرکارییەکانی چاککردنەوە بەردەوام زیاد دەکرێن."));

        addButton("🚗", "هەڵبژاردنی ئۆتۆمبێل",
            () -> showInfo("هەڵبژاردنی ئۆتۆمبێل",
                "ئەم بەشە لە قۆناغی دروستکردندایە."));

        main.addView(makeText(
            "KURDISTAN • KURD AUTO AI",
            15, gold
        ));
    }

    void showParts() {
        setup("پارچەکانی مەکینە");

        main.addView(makeText(
            "Jeep 3.7L V6",
            21, dark
        ));

        for (int i = 0; i < parts.length; i++) {
            final int index = i;
            addButton(icons[i], parts[i],
                () -> showPartInfo(index));
        }

        addButton("⬅️", "گەڕانەوە بۆ سەرەتا",
            () -> showHome());
    }

    void showPartInfo(int index) {
        setup(parts[index]);

        main.addView(makeText(
            icons[index], 75, gold
        ));

        main.addView(makeText(
            descriptions[index], 21, dark
        ));

        main.addView(makeText(
            "تێبینی: ئەم زانیارییانە بنەڕەتین و پشکنینی ئۆتۆمبێل پێویستە بۆ دیاریکردنی کێشە.",
            17, gold
        ));

        addButton("⬅️", "گەڕانەوە بۆ پارچەکان",
            () -> showParts());

        addButton("🏠", "پەڕەی سەرەکی",
            () -> showHome());
    }

    void showInfo(String title, String description) {
        setup(title);

        main.addView(makeText(
            "⚙️", 65, gold
        ));

        main.addView(makeText(
            description, 21, dark
        ));

        addButton("🏠", "پەڕەی سەرەکی",
            () -> showHome());
    }
}
