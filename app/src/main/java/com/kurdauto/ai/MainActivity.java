
package com.kurdauto.ai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {

    LinearLayout main;
    int white = Color.WHITE;
    int green = Color.rgb(20, 115, 75);
    int dark = Color.rgb(35, 45, 42);
    int light = Color.rgb(240, 248, 244);

    String[] parts = {
        "🔩 بڵۆکی مەکینە - Engine Block",
        "⚙️ پیستۆن - Piston",
        "🔄 کرانک شافت - Crankshaft",
        "⚙️ کام شافت - Camshaft",
        "🔧 ڤاڵڤەکان - Valves",
        "🛢️ پەمپی ڕۆن - Oil Pump",
        "💧 پەمپی ئاو - Water Pump",
        "⛽ سیستەمی سووتەمەنی - Fuel System",
        "🌡️ سیستەمی ساردکردنەوە - Cooling System",
        "⚡ بوجی - Spark Plugs",
        "🔌 کویل - Ignition Coils",
        "🌬️ مانیفۆڵدی هەوا - Intake Manifold"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    GradientDrawable shape(int color) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(25);
        bg.setStroke(2, Color.rgb(225, 235, 229));
        return bg;
    }

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setPadding(14, 18, 14, 18);
        t.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
        return t;
    }

    void setup(String title) {
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(white);

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(18, 20, 18, 25);

        TextView heading = text(title, 25, green);
        heading.setTypeface(null, Typeface.BOLD);
        main.addView(heading);

        scroll.addView(main);
        setContentView(scroll);
    }

    void addButton(String label, Runnable action) {
        TextView b = text(label, 18, dark);
        b.setBackground(shape(light));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 8, 0, 8);

        main.addView(b, p);
        b.setOnClickListener(v -> action.run());
    }

    void showHome() {
        setup("KURD AUTO AI");

        TextView logo = text("🚙", 55, green);
        main.addView(logo);

        TextView subtitle = text(
            "زیرەکی دەستکردی ئۆتۆمبێل",
            21, green);
        subtitle.setTypeface(null, Typeface.BOLD);
        main.addView(subtitle);

        main.addView(text(
            "Jeep Liberty 2007\nEngine 3.7L V6",
            19, dark));

        addButton("🔧  پارچەکانی مەکینە",
            () -> showParts());

        addButton("🔍  دیاریکردنی کێشە",
            () -> showInfo("دیاریکردنی کێشە"));

        addButton("🛠️  فێرکاری چاککردنەوە",
            () -> showInfo("فێرکاری چاککردنەوە"));

        addButton("🚗  هەڵبژاردنی ئۆتۆمبێل",
            () -> showInfo("هەڵبژاردنی ئۆتۆمبێل"));

        main.addView(text(
            "Kurdistan • Kurd Auto AI",
            14, green));
    }

    void showParts() {
        setup("پارچەکانی مەکینەی 3.7L V6");

        main.addView(text(
            "پارچەی دڵخوازت هەڵبژێرە",
            17, green));

        for (String part : parts) {
            addButton(part, () -> showPartInfo(part));
        }

        addButton("⬅️ گەڕانەوە بۆ سەرەتا",
            () -> showHome());
    }

    void showPartInfo(String part) {
        setup(part);

        String info = "زانیاریی ئەم پارچەیە";

        if (part.contains("پیستۆن")) {
            info = "کاری پیستۆن: گۆڕینی هێزی سووتانەوە بۆ جووڵەی مکانیکی.\n\nنیشانەی کێشە: دەنگی نائاسایی، لاوازی مەکینە و بەکارهێنانی زۆری ڕۆن.";
        } else if (part.contains("بوجی")) {
            info = "کاری بوجی: دروستکردنی جرقە بۆ سووتاندنی تێکەڵەی هەوا و بەنزین.\n\nنیشانەی کێشە: لەرزینی مەکینە، دواکەوتنی وەڵامی گاز و سووتاندنی ناتەواو.";
        } else if (part.contains("پەمپی ئاو")) {
            info = "کاری پەمپی ئاو: گەڕاندنەوەی شلەی ساردکەرەوە لە سیستەمدا.\n\nنیشانەی کێشە: گەرمی زۆری مەکینە یان دەرچوونی شلەی ساردکەرەوە.";
        } else if (part.contains("پەمپی ڕۆن")) {
            info = "کاری پەمپی ڕۆن: گەیاندنی ڕۆن بە بەشە جووڵاوەکانی مەکینە.\n\nنیشانەی کێشە: کەمبوونی فشاری ڕۆن یان ئاگادارکەرەوەی ڕۆن.";
        } else if (part.contains("کرانک")) {
            info = "کاری کرانک شافت: گۆڕینی جووڵەی سەرەوخوارەوەی پیستۆن بۆ سووڕانەوە.\n\nنیشانەی کێشە: دەنگی نائاسایی و لەرزینی مەکینە.";
        } else if (part.contains("کویل")) {
            info = "کاری کویل: بەرزکردنەوەی ڤۆڵتاژ بۆ دروستکردنی جرقەی بوجی.\n\nنیشانەی کێشە: لەرزین، دابەزینی هێزی مەکینە و چرای Check Engine.";
        } else if (part.contains("ساردکردنەوە")) {
            info = "کاری سیستەمی ساردکردنەوە: پاراستنی پلەی گەرمی گونجاوی مەکینە.\n\nنیشانەی کێشە: بەرزبوونەوەی پلەی گەرمی و کەمبوونی شلەی ساردکەرەوە.";
        } else if (part.contains("سووتەمەنی")) {
            info = "کاری سیستەمی سووتەمەنی: گەیاندنی بەنزین بە مەکینە بە بڕی پێویست.\n\nنیشانەی کێشە: سەخت بوونی هەڵکردن و لاوازی مەکینە.";
        } else if (part.contains("ڤاڵڤ")) {
            info = "کاری ڤاڵڤەکان: کۆنترۆڵکردنی چوونەژوورەوەی هەوا و دەرچوونی گاز.\n\nنیشانەی کێشە: دەنگی نائاسایی و دابەزینی کارایی مەکینە.";
        } else if (part.contains("مانیفۆڵد")) {
            info = "کاری مانیفۆڵدی هەوا: دابەشکردنی هەوا بۆ سیلێندەرەکان.\n\nنیشانەی کێشە: هەڵمژینی هەوای زیادە و نائاسایی بوونی کارکردنی مەکینە.";
        } else if (part.contains("کام شافت")) {
            info = "کاری کام شافت: کۆنترۆڵکردنی کردنەوە و داخستنی ڤاڵڤەکان.\n\nنیشانەی کێشە: دەنگی نائاسایی و کەمبوونی هێزی مەکینە.";
        } else if (part.contains("بڵۆک")) {
            info = "کاری بڵۆکی مەکینە: جەستەی سەرەکیی مەکینەیە و سیلێندەرەکان لەخۆ دەگرێت.\n\nنیشانەی کێشە: دەرچوونی شلە یان ڕۆن و گەرمی زۆر.";
        }

        main.addView(text(info, 18, dark));

        addButton("⬅️ گەڕانەوە بۆ پارچەکان",
            () -> showParts());

        addButton("🏠 پەڕەی سەرەکی",
            () -> showHome());
    }

    void showInfo(String name) {
        setup(name);

        main.addView(text(
            "ئەم بەشە لە قۆناغی دروستکردندایە.",
            19, dark));

        addButton("🏠 پەڕەی سەرەکی",
            () -> showHome());
    }
}
