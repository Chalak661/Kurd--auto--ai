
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
import android.widget.Toast;

public class MainActivity extends Activity {

    LinearLayout main;
    int white = Color.WHITE;
    int yellow = Color.rgb(255, 210, 0);
    int green = Color.rgb(0, 180, 80);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Color.rgb(10, 10, 10));

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(20, 25, 20, 30);

        scroll.addView(main);

        TextView title = new TextView(this);
        title.setText("Kurd Auto AI");
        title.setTextColor(white);
        title.setTextSize(30);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        main.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("زیرەکی دەستکردی ئۆتۆمبێل");
        subtitle.setTextColor(yellow);
        subtitle.setTextSize(20);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 8, 0, 25);
        main.addView(subtitle);

        TextView car = new TextView(this);
        car.setText("🚙  Jeep Liberty 2007");
        car.setTextColor(white);
        car.setTextSize(22);
        car.setGravity(Gravity.CENTER);
        car.setPadding(10, 20, 10, 20);
        car.setBackground(background(30, Color.rgb(35,35,35)));
        main.addView(car);

        TextView engine = new TextView(this);
        engine.setText("⚙️  مەکینەی 3.7L V6");
        engine.setTextColor(yellow);
        engine.setTextSize(23);
        engine.setTypeface(null, Typeface.BOLD);
        engine.setGravity(Gravity.CENTER);
        engine.setPadding(10, 25, 10, 25);
        main.addView(engine);

        addButton("🔧  پارچەکانی مەکینە", "پارچەکانی مەکینە");
        addButton("🔍  دیاریکردنی کێشە", "بەشی دیاریکردنی کێشە");
        addButton("🛠️  فێرکاری چاککردنەوە", "بەشی فێرکاری");
        addButton("🚗  هەڵبژاردنی ئۆتۆمبێل", "هەڵبژاردنی ئۆتۆمبێل");

        TextView footer = new TextView(this);
        footer.setText("KURDISTAN  •  KURD AUTO AI");
        footer.setTextColor(green);
        footer.setTextSize(14);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, 35, 0, 10);
        main.addView(footer);

        setContentView(scroll);
    }

    void addButton(String text, String message) {
        TextView button = new TextView(this);
        button.setText(text);
        button.setTextColor(white);
        button.setTextSize(18);
        button.setGravity(Gravity.CENTER);
        button.setPadding(12, 20, 12, 20);
        button.setBackground(background(18, Color.rgb(38,38,38)));

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );

        params.setMargins(0, 8, 0, 8);
        main.addView(button, params);

        button.setOnClickListener(v ->
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        );
    }

    GradientDrawable background(int radius, int color) {
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(color);
        shape.setCornerRadius(radius);
        shape.setStroke(2, yellow);
        return shape;
    }
}
