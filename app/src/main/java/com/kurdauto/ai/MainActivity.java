
package com.kurdauto.ai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {

    int gold = Color.rgb(190, 145, 35);
    int dark = Color.rgb(45, 45, 45);
    int cream = Color.rgb(250, 247, 239);

    LinearLayout root;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    GradientDrawable shape(int color, int stroke) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(28);
        bg.setStroke(2, stroke);
        return bg;
    }

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setPadding(12, 12, 12, 12);
        return t;
    }

    void setup(String title) {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(18, 18, 18, 18);
        root.setBackgroundColor(Color.WHITE);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);
        
        setContentView(scroll);

        TextView heading = text("KURD AUTO AI", 27, gold);
        root.addView(heading);

        TextView subtitle = text(title, 18, dark);
        root.addView(subtitle);

        View line = new View(this);
        line.setBackgroundColor(gold);
        root.addView(line, new LinearLayout.LayoutParams(
            -1, 3
        ));
    }

    void addButton(String label, Runnable action) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(gold);
        b.setTextSize(17);
        b.setAllCaps(false);
        b.setBackground(shape(cream, gold));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, 65);
        p.setMargins(0, 9, 0, 9);
        root.addView(b, p);

        b.setOnClickListener(v -> action.run());
    }

    void showHome() {
        setup("بەخێربێیت بۆ سیستەمی ئۆتۆمبێل");

        TextView car = text(
            "🚙\nJEEP GRAND CHEROKEE\nLAREDO 2007\n\n3.7L V6",
            23, gold
        );
        car.setBackground(shape(cream, gold));
        LinearLayout.LayoutParams cp =
            new LinearLayout.LayoutParams(-1, 220);
        cp.setMargins(0, 20, 0, 20);
        root.addView(car, cp);

        root.addView(text(
            "بەشی سەرەکی",
            21, dark
        ));

        addButton("⚙️  پارچەکانی مەکینە", () -> showParts());

        addButton("🔍  پشکنین و دۆزینەوەی کێشە", () ->
            showInfo("پشکنین", "ناوی پارچەکە هەڵبژێرە و نیشانەکانی کێشەکە بنووسە.")
        );

        addButton("🔧  ڕێنمایی چاککردنەوە", () ->
            showInfo("ڕێنمایی چاککردنەوە", "ئەم بەشە بۆ ڕێنمایی چاککردنەوەی ئۆتۆمبێلە.")
        );

        addButton("🚘  هەڵبژاردنی ئۆتۆمبێل", () ->
            showInfo("ئۆتۆمبێل", "Jeep Grand Cherokee Laredo 2007 - 3.7L V6")
        );

        root.addView(text(
            "KURDISTAN • KURD AUTO AI",
            13, gold
        ));
    }

    void showParts() {
        setup("پارچەکانی مەکینەی 3.7L V6");

        String[] parts = {
            "1. Engine Block - بلۆکی مەکینە",
            "2. Cylinder Head - سەری مەکینە",
            "3. Spark Plugs - بۆجی",
            "4. Ignition Coils - کۆیلی بۆجی",
            "5. Fuel Injectors - ئینجێکتەر",
            "6. Throttle Body - بوخچەی هەوا",
            "7. Alternator - دینامۆ",
            "8. Water Pump - پەمپی ئاو",
            "9. Radiator - ڕادیاتۆر",
            "10. Oil Pump - پەمپی ڕۆن",
            "11. Crankshaft - میلەی کرانک",
            "12. Air Filter - فلتەری هەوا"
        };

        for (String part : parts) {
            addButton(part, () -> showInfo(
                part,
                "ئەمە یەکێکە لە پارچەکانی مەکینەی 3.7L V6. لە وەشانی داهاتوودا وردەکاری و وێنەی تایبەتی زیاد دەکرێت."
            ));
        }

        addButton("⬅️ گەڕانەوە", () -> showHome());
    }

    void showInfo(String title, String description) {
        setup(title);
        TextView info = text(description, 19, dark);
        info.setBackground(shape(cream, gold));
        root.addView(info);

        addButton("⬅️ گەڕانەوە", () -> showHome());
    }
}
