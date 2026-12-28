package com.kurdauto.ai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.widget.TextView;
import android.widget.LinearLayout;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(17);
        layout.setBackgroundColor(Color.BLACK);

        TextView title = new TextView(this);
        title.setText("Kurd Auto AI");
        title.setTextColor(Color.WHITE);
        title.setTextSize(30);
        title.setGravity(17);

        TextView subtitle = new TextView(this);
        subtitle.setText("سیستەمی زیرەکی دەستکاریکردنی ئۆتۆمبێل");
        subtitle.setTextColor(Color.YELLOW);
        subtitle.setTextSize(18);
        subtitle.setGravity(17);

        layout.addView(title);
        layout.addView(subtitle);

        setContentView(layout);
    }
}
