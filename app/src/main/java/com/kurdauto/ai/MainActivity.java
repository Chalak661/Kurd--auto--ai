
package com.kurdauto.ai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.util.LinkedHashMap;

public class MainActivity extends Activity {

    int gold = Color.rgb(190, 145, 35);
    int dark = Color.rgb(42, 42, 42);
    int cream = Color.rgb(250, 247, 239);
    int gray = Color.rgb(110, 110, 110);

    LinearLayout root;
    EditText problemInput;

    String[] parts = {
        "مەکینە (Engine Block)",
        "سەری مەکینە (Cylinder Head)",
        "بۆجی (Spark Plugs)",
        "کۆیلی بۆجی (Ignition Coils)",
        "ئینجێکتەر (Fuel Injectors)",
        "بوخچەی هەوا (Throttle Body)",
        "فلتەری هەوا (Air Filter)",
        "پەمپی ڕۆن (Oil Pump)",
        "پەمپی ئاو (Water Pump)",
        "ڕادیاتۆر (Radiator)",
        "دینامۆ (Alternator)",
        "میلەی کرانک (Crankshaft)",
        "میلەی کام (Camshaft)",
        "بەلتی مەکینە (Serpentine Belt)",
        "سیستەمی ساردکردنەوە (Cooling System)"
    };

    String[] descriptions = {
        "بەشی سەرەکی مەکینەیە. شەش سیلەندەری V6 لەخۆ دەگرێت.",
        "لەسەر بلۆکی مەکینە دادەنرێت و ڤاڵڤ و بەشەکانی تێدایە.",
        "بەرهەمهێنانی جرقە بۆ سووتاندنی تێکەڵەی هەوا و بەنزین.",
        "کارەبای پێویست بۆ بۆجی دابین دەکات.",
        "بەنزین بە ڕێژەی دیاریکراو دەخاتە ناو سیلەندەر.",
        "ڕێژەی هاتنی هەوا بۆ ناو مەکینە کۆنترۆڵ دەکات.",
        "خۆڵ و تۆزی هەوای هاتوو بۆ مەکینە دەگرێت.",
        "ڕۆن بۆ پارچە جووڵاوەکانی مەکینە دابەش دەکات.",
        "ئاو/ساردکەرەوە لە سیستەمەکەدا دەگەڕێنێت.",
        "یارمەتی ساردکردنەوەی شلەی ساردکەرەوە دەدات.",
        "کارەبا بۆ سیستەمی ئۆتۆمبێل و باتری دابین دەکات.",
        "جووڵەی پیستۆنەکان دەگوازێتەوە بۆ جووڵەی سوڕان.",
        "کاتی کردنەوە و داخستنی ڤاڵڤەکان ڕێک دەخات.",
        "هێزی مەکینە بۆ بەشە جیاوازەکان دەگوازێتەوە.",
        "پلەی گەرمی مەکینە لە ئاستێکی گونجاو ڕادەگرێت."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    GradientDrawable background(int color, int border) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(25);
        d.setStroke(2, border);
        return d;
    }

    TextView makeText(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setPadding(12, 12, 12, 12);
        t.setTextDirection(View.TEXT_DIRECTION_FIRST_STRONG);
        return t;
    }

    void setup(String title) {
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(18, 12, 18, 22);
        page.setBackgroundColor(Color.WHITE);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(page);
        scroll.setBackgroundColor(Color.WHITE);
        setContentView(scroll);

        root = page;

        TextView logo = makeText("KURD AUTO AI", 27, gold);
        root.addView(logo);

        TextView subtitle = makeText(title, 18, dark);
        root.addView(subtitle);

        View line = new View(this);
        line.setBackgroundColor(gold);
        LinearLayout.LayoutParams lp =
            new LinearLayout.LayoutParams(-1, 3);
        lp.setMargins(0, 8, 0, 12);
        root.addView(line, lp);
    }

    void addButton(String label, Runnable action) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(dark);
        b.setTextSize(16);
        b.setAllCaps(false);
        b.setGravity(Gravity.CENTER);
        b.setBackground(background(cream, gold));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, 62);
        p.setMargins(0, 7, 0, 7);
        root.addView(b, p);

        b.setOnClickListener(v -> action.run());
    }

    void addSection(String title) {
        TextView t = makeText(title, 20, gold);
        root.addView(t);
    }

    void addCard(String title, String description) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(12, 12, 12, 12);
        card.setBackground(background(cream, gold));

        TextView heading = makeText(title, 19, gold);
        TextView body = makeText(description, 15, dark);

        card.addView(heading);
        card.addView(body);

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 8, 0, 8);
        root.addView(card, p);
    }

    void showHome() {
        setup("سیستەمی زیرەکی ئۆتۆمبێل");

        addCard(
            "🚙  JEEP GRAND CHEROKEE",
            "LAREDO • MODEL 2007\n3.7L V6 • 6 CYLINDERS\nڕەنگ: نەوتی تۆخ"
        );

        TextView car = makeText(
            "🚘\nوێنەی Jeep Grand Cherokee Laredo 2007\nDark Petroleum",
            20, gold
        );
        car.setBackground(background(cream, gold));
        root.addView(car, new LinearLayout.LayoutParams(-1, 180));

        addSection("بەشە سەرەکییەکان");

        addButton("⚙️  پارچەکانی مەکینە", () -> showParts());

        addButton("🔍  پشکنین و دۆزینەوەی کێشە",
            () -> showDiagnosis());

        addButton("🔧  ڕێنمایی چاککردنەوە",
            () -> showRepair());

        addButton("🚘  زانیاری ئۆتۆمبێل",
            () -> showVehicle());

        addButton("ℹ️  دەربارەی Kurd Auto AI",
            () -> showAbout());

        root.addView(makeText(
            "KURDISTAN • KURD AUTO AI",
            13, gold
        ));
    }

    void showVehicle() {
        setup("زانیاری ئۆتۆمبێل");

        addCard("Jeep Grand Cherokee Laredo",
            "مودێل: 2007\nمۆتۆڕ: 3.7L V6\nژمارەی سیلەندەر: 6\nسیستەمی سووتەمەنی: بەنزین\nڕەنگ: نەوتی تۆخ");

        addButton("⬅️ گەڕانەوە", () -> showHome());
    }

    void showParts() {
        setup("پارچەکانی مەکینەی 3.7L V6");

        addCard("مەکینەی Jeep 3.7L V6",
            "شەش سیلەندەر بە شێوەی V6\nهەموو پارچەکان بەپێی جۆری ئۆتۆمبێلەکەت");

        for (int i = 0; i < parts.length; i++) {
            final int index = i;
            addButton("⚙️  " + parts[i],
                () -> showPartInfo(index));
        }

        addButton("⬅️ گەڕانەوە", () -> showHome());
    }

    void showPartInfo(int index) {
        setup(parts[index]);

        addCard("ناوی پارچە",
            parts[index]);

        addCard("ئەرکی پارچە",
            descriptions[index]);

        addCard("ئاگاداری",
            "پێش دەستکاریکردنی پارچەکە، ئۆتۆمبێل بوەستێنە و ڕێنمایی پاراستن جێبەجێ بکە.");

        addButton("⬅️ گەڕانەوە بۆ پارچەکان",
            () -> showParts());

        addButton("🏠 سەرەتا",
            () -> showHome());
    }

    void showDiagnosis() {
        setup("پشکنین و دۆزینەوەی کێشە");

        addCard("ڕێنمایی",
            "کێشەی ئۆتۆمبێلەکەت بنووسە. وەک دەنگ، لەرزین، گەرمی یان کەمبوونی هێز.");

        problemInput = new EditText(this);
        problemInput.setTextSize(17);
        problemInput.setTextColor(dark);
        problemInput.setHint("نیشانەکانی کێشەکە لێرە بنووسە...");
        problemInput.setGravity(Gravity.TOP);
        problemInput.setMinLines(4);
        problemInput.setPadding(15, 15, 15, 15);
        problemInput.setBackground(background(cream, gold));
        root.addView(problemInput);

        addButton("پشکنینی نیشانەکان",
            () -> analyzeProblem());

        addButton("⬅️ گەڕانەوە",
            () -> showHome());
    }

    void analyzeProblem() {
        String problem = problemInput.getText().toString().trim();

        if (problem.isEmpty()) {
            Toast.makeText(this,
                "تکایە نیشانەی کێشەکە بنووسە",
                Toast.LENGTH_SHORT).show();
            return;
        }

        setup("ئەنجامی تۆمارکردنی کێشە");

        addCard("نیشانەی تۆمارکراو", problem);

        addCard("هەنگاوی داهاتوو",
            "پێویستە زانیاری زیاتر لەسەر کێشەکە وەربگیرێت. ئەم وەشانە هێشتا بە AI ی ئینتەرنێتی پەیوەست نییە.");

        addButton("گەڕانەوە بۆ پشکنین",
            () -> showDiagnosis());

        addButton("🏠 سەرەتا",
            () -> showHome());
    }

    void showRepair() {
        setup("ڕێنمایی چاککردنەوە");

        addCard("پاراستنی مەکینە",
            "بەردەوامی لە پشکنینی ڕۆنی مەکینە، ئاستی شلەی ساردکەرەوە و فلتەری هەوا بکە.");

        addCard("سیستەمی ساردکردنەوە",
            "ئەگەر پلەی گەرمی مەکینە زۆر بەرز بوو، ئۆتۆمبێل بوەستێنە و پێش کردنەوەی قاپی ڕادیاتۆر چاوەڕێی ساردبوونەوە بکە.");

        addCard("سیستەمی کارەبا",
            "ئەگەر چرای ئاگادارکردنەوەی باتری هەڵکرا، پشکنینی دینامۆ و سیستەمی کارەبا پێویستە.");

        addCard("ئاگاداری",
            "چاککردنەوەی پارچە مەترسیدارەکان لەلایەن میکانیکی شارەزاوە ئەنجام بدرێت.");

        addButton("⬅️ گەڕانەوە",
            () -> showHome());
    }

    void showAbout() {
        setup("دەربارەی Kurd Auto AI");

        addCard("KURD AUTO AI",
            "بەرنامەیەک بۆ زانیاری، پشکنین و ڕێنمایی پاراستنی ئۆتۆمبێل.");

        addCard("ئۆتۆمبێلی سەرەتایی",
            "Jeep Grand Cherokee Laredo 2007\n3.7L V6 - 6 Cylinders");

        addButton("⬅️ گەڕانەوە",
            () -> showHome());
    }
}
