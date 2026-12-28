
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
    int yellow = Color.rgb(255, 210, 0);
    int dark = Color.rgb(15, 15, 15);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    GradientDrawable bg(int color) {
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(color);
        shape.setCornerRadius(22);
        shape.setStroke(2, yellow);
        return shape;
    }

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setPadding(12, 18, 12, 18);
        return t;
    }

    void setup(String title) {
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(dark);

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(18, 20, 18, 25);

        TextView heading = text(title, 25, yellow);
        heading.setTypeface(null, Typeface.BOLD);
        main.addView(heading);

        scroll.addView(main);
        setContentView(scroll);
    }

    void addButton(String label, Runnable action) {
        TextView b = text(label, 19, white);
        b.setBackground(bg(Color.rgb(38, 38, 38)));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 9, 0, 9);

        main.addView(b, p);
        b.setOnClickListener(v -> action.run());
    }

    void showHome() {
        setup("Kurd Auto AI");

        main.addView(text(
            "زیرەکی دەستکردی ئۆتۆمبیل",
            20, yellow));

        main.addView(text(
            "🚙 Jeep Liberty 2007\n⚙️ Engine 3.7L V6",
            22, white));

        addButton("🔧 پارچەکانی مەکینە",
            () -> showParts());

        addButton("🔍 دیاریکردنی کێشە",
            () -> showInfo("دیاریکردنی کێشە"));

        addButton("🛠️ فێرکاری چاککردنەوە",
            () -> showInfo("فێرکاری چاککردنەوە"));

        addButton("🚗 هەڵبژاردنی ئۆتۆمبێل",
            () -> showInfo("هەڵبژاردنی ئۆتۆمبێل"));
    }

    void showParts() {
        setup("پارچەکانی مەکینەی 3.7L V6");

        String[] parts = {
            "1. بڵۆکی مەکینە - Engine Block",
            "2. پیستۆن - Piston",
            "3. کرانک شافت - Crankshaft",
            "4. کام شافت - Camshaft",
            "5. ڤاڵڤەکان - Valves",
            "6. پەمپی ڕۆن - Oil Pump",
            "7. پەمپی ئاو - Water Pump",
            "8. سیستەمی سووتەمەنی - Fuel System",
            "9. سیستەمی ساردکردنەوە - Cooling System",
            "10. بوجی - Spark Plugs",
            "11. کویل - Ignition Coils",
            "12. مانیفۆڵدی هەوا - Intake Manifold"
        };

        for (String part : parts) {
            addButton(part, () -> showInfo(part));
        }

        addButton("⬅️ گەڕانەوە بۆ پەڕەی سەرەکی",
            () -> showHome());
    }

    void showInfo(String name) {
        setup(name);

        main.addView(text(
            "ئەم بەشە هێشتا لە قۆناغی دروستکردندایە.",
            19, white));

        addButton("⬅️ گەڕانەوە بۆ پارچەکان",
            () -> showParts());

        addButton("🏠 پەڕەی سەرەکی",
            () -> showHome());
    }
}
