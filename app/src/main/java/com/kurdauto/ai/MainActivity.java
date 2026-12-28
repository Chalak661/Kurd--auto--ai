
package com.kurdauto.ai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.content.res.ColorStateList;

public class MainActivity extends Activity {

    final int BG = Color.rgb(12, 14, 17);
    final int CARD = Color.rgb(27, 30, 35);
    final int GOLD = Color.rgb(220, 177, 75);
    final int WHITE = Color.WHITE;
    final int GRAY = Color.rgb(175, 180, 190);
    final int GREEN = Color.rgb(35, 155, 75);
    final int RED = Color.rgb(190, 45, 55);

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
        "جرقە بۆ سووتاندنی تێکەڵەی هەوا و بەنزین دروست دەکات.",
        "کارەبای پێویست بۆ بۆجی دابین دەکات.",
        "بەنزین دەخاتە ناو سیلەندەر.",
        "ڕێژەی هاتنی هەوا کۆنترۆڵ دەکات.",
        "خۆڵ و تۆزی هەوا دەگرێت.",
        "ڕۆن بۆ پارچەکانی مەکینە دابەش دەکات.",
        "شلەی ساردکەرەوە دەگەڕێنێت.",
        "یارمەتی ساردکردنەوەی مەکینە دەدات.",
        "کارەبا بۆ ئۆتۆمبێل دابین دەکات.",
        "جووڵەی پیستۆنەکان دەگوازێتەوە.",
        "کاتی کردنەوەی ڤاڵڤەکان ڕێک دەخات.",
        "هێزی مەکینە بۆ بەشەکان دەگوازێتەوە.",
        "پلەی گەرمی مەکینە ڕادەگرێت."
    };

    String[] icons = {
        "⚙️", "🔩", "⚡", "🔌", "💉",
        "🌬️", "🌀", "🛢️", "💧", "🌡️",
        "🔋", "⚙️", "🔧", "🔗", "❄️"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    GradientDrawable shape(int color, int stroke, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        if (stroke != 0) d.setStroke(2, stroke);
        return d;
    }

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setPadding(10, 10, 10, 10);
        t.setTextDirection(View.TEXT_DIRECTION_FIRST_STRONG);
        return t;
    }

    void setup(String title) {
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(16, 12, 16, 24);
        page.setBackgroundColor(BG);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BG);
        scroll.addView(page);

        setContentView(scroll);
        root = page;

        TextView logo = text("KURD AUTO AI", 27, GOLD);
        logo.setLetterSpacing(0.12f);
        root.addView(logo);

        TextView subtitle = text(title, 17, WHITE);
        root.addView(subtitle);

        LinearLayout flag = new LinearLayout(this);
        flag.setOrientation(LinearLayout.HORIZONTAL);
        flag.setGravity(Gravity.CENTER);
        int[] colors = {RED, WHITE, GREEN};
        for (int c : colors) {
            View v = new View(this);
            v.setBackgroundColor(c);
            LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(65, 4);
            p.setMargins(3, 8, 3, 12);
            flag.addView(v, p);
        }
        root.addView(flag);
    }

    void addCard(String title, String description) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(14, 14, 14, 14);
        card.setBackground(shape(CARD, GOLD, 24));

        TextView heading = text(title, 19, GOLD);
        TextView body = text(description, 15, WHITE);

        card.addView(heading);
        card.addView(body);

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 9, 0, 9);
        root.addView(card, p);
    }

    void section(String title) {
        TextView t = text(title, 21, GOLD);
        t.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        root.addView(t);
    }

    void addButton(String label, Runnable action) {
        LinearLayout b = new LinearLayout(this);
        b.setGravity(Gravity.CENTER);
        b.setPadding(12, 14, 12, 14);
        b.setBackground(shape(CARD, GOLD, 20));

        TextView t = text(label, 17, WHITE);
        b.addView(t);

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 7, 0, 7);
        root.addView(b, p);

        b.setOnClickListener(v -> action.run());
    }

    void addImage() {
        int id = getResources().getIdentifier(
            "jeep_2007",
            "drawable",
            getPackageName()
        );

        if (id != 0) {
            ImageView image = new ImageView(this);
            image.setImageResource(id);
            image.setScaleType(ImageView.ScaleType.FIT_CENTER);
            image.setBackground(shape(CARD, GOLD, 25));
            image.setPadding(5, 5, 5, 5);

            LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, 240);
            p.setMargins(0, 10, 0, 12);
            root.addView(image, p);
        } else {
            TextView placeholder = text(
                "🚙\nJeep Grand Cherokee Laredo\n2007 • Dark Petroleum",
                22, GOLD
            );
            placeholder.setBackground(shape(CARD, GOLD, 25));

            LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, 190);
            p.setMargins(0, 10, 0, 12);
            root.addView(placeholder, p);
        }
    }

    void addTile(String icon, String title, Runnable action) {
        LinearLayout tile = new LinearLayout(this);
        tile.setOrientation(LinearLayout.VERTICAL);
        tile.setGravity(Gravity.CENTER);
        tile.setPadding(8, 15, 8, 15);
        tile.setBackground(shape(CARD, GOLD, 22));

        TextView symbol = text(icon, 37, GOLD);
        TextView name = text(title, 15, WHITE);

        tile.addView(symbol);
        tile.addView(name);

        GridLayout.LayoutParams p =
            new GridLayout.LayoutParams();
        p.width = 0;
        p.height = 125;
        p.columnSpec = GridLayout.spec(
            GridLayout.UNDEFINED, 1f
        );
        p.setMargins(5, 5, 5, 5);

        tile.setOnClickListener(v -> action.run());
        grid.addView(tile, p);
    }

    GridLayout grid;

    void showHome() {
        setup("سیستەمی زیرەکی ئۆتۆمبێل");

        addCard(
            "JEEP GRAND CHEROKEE LAREDO",
            "MODEL 2007  •  3.7L V6\n6 CYLINDERS  •  DARK PETROLEUM"
        );

        addImage();

        section("بەشە سەرەکییەکان");

        grid = new GridLayout(this);
        grid.setColumnCount(2);
        root.addView(grid);

        addTile("⚙️", "پارچەکانی مەکینە",
            () -> showParts());

        addTile("🔍", "پشکنین و دۆزینەوەی کێشە",
            () -> showDiagnosis());

        addTile("🔧", "ڕێنمایی چاککردنەوە",
            () -> showRepair());

        addTile("🚙", "زانیاری ئۆتۆمبێل",
            () -> showVehicle());

        addTile("📚", "دەربارەی بەرنامە",
            () -> showAbout());

        TextView footer = text(
            "KURDISTAN  •  KURD AUTO AI",
            14, GOLD
        );
        root.addView(footer);
    }

    void showVehicle() {
        setup("زانیاری ئۆتۆمبێل");

        addImage();

        addCard("Jeep Grand Cherokee Laredo",
            "مودێل: 2007\nمۆتۆڕ: 3.7L V6\nسیلەندەر: 6\nسووتەمەنی: بەنزین\nڕەنگ: نەوتی تۆخ");

        addButton("⬅️ گەڕانەوە", () -> showHome());
    }

    void showParts() {
        setup("پارچەکانی مەکینەی 3.7L V6");

        addCard("مەکینەی Jeep 3.7L V6",
            "هەموو پارچە سەرەکییەکان بەپێی ئۆتۆمبێلەکەت.");

        for (int i = 0; i < parts.length; i++) {
            final int index = i;
            addButton(icons[i] + "   " + parts[i],
                () -> showPartInfo(index));
        }

        addButton("⬅️ گەڕانەوە", () -> showHome());
    }

    void showPartInfo(int index) {
        setup("زانیاری پارچە");

        addCard(icons[index] + "  " + parts[index],
            descriptions[index]);

        addCard("ئاگاداری",
            "پێش دەستکاریکردن، ئۆتۆمبێل بوەستێنە و ڕێنمایی پاراستن جێبەجێ بکە.");

        addButton("⬅️ پارچەکانی مەکینە",
            () -> showParts());

        addButton("🏠 سەرەتا",
            () -> showHome());
    }

    void showDiagnosis() {
        setup("پشکنین و دۆزینەوەی کێشە");

        addCard("پشکنینی ئۆتۆمبێل",
            "نیشانەکانی کێشەکەت بنووسە: دەنگ، لەرزین، گەرمی یان کەمبوونی هێز.");

        problemInput = new EditText(this);
        problemInput.setTextColor(WHITE);
        problemInput.setHintTextColor(GRAY);
        problemInput.setTextSize(17);
        problemInput.setHint("نیشانەکانی کێشەکە بنووسە...");
        problemInput.setMinLines(4);
        problemInput.setGravity(Gravity.TOP);
        problemInput.setPadding(15, 15, 15, 15);
        problemInput.setBackground(shape(CARD, GOLD, 20));
        root.addView(problemInput);

        addButton("🔍 پشکنینی نیشانەکان",
            () -> analyzeProblem());

        addButton("⬅️ گەڕانەوە", () -> showHome());
    }

    void analyzeProblem() {
        String problem =
            problemInput.getText().toString().trim();

        if (problem.isEmpty()) {
            Toast.makeText(this,
                "تکایە نیشانەی کێشەکە بنووسە",
                Toast.LENGTH_SHORT).show();
            return;
        }

        setup("ئەنجامی پشکنین");

        addCard("نیشانەی تۆمارکراو", problem);

        addCard("هەنگاوی داهاتوو",
            "بۆ دیاریکردنی هۆکاری کێشەکە پێویستە زانیاری زیاتر و پشکنینی ئۆتۆمبێل ئەنجام بدرێت. ئەم وەشانە هێشتا بە AI ی ئینتەرنێتی پەیوەست نییە.");

        addButton("گەڕانەوە بۆ پشکنین",
            () -> showDiagnosis());

        addButton("🏠 سەرەتا",
            () -> showHome());
    }

    void showRepair() {
        setup("ڕێنمایی چاککردنەوە");

        addCard("پاراستنی مەکینە",
            "پشکنینی ڕۆنی مەکینە، شلەی ساردکەرەوە و فلتەری هەوا.");

        addCard("سیستەمی ساردکردنەوە",
            "ئەگەر پلەی گەرمی مەکینە زۆر بەرز بوو، ئۆتۆمبێل بوەستێنە و چاوەڕێی ساردبوونەوە بکە.");

        addCard("سیستەمی کارەبا",
            "پشکنینی باتری و دینامۆ لەلایەن میکانیکی شارەزا.");

        addButton("⬅️ گەڕانەوە", () -> showHome());
    }

    void showAbout() {
        setup("دەربارەی Kurd Auto AI");

        addCard("KURD AUTO AI",
            "بەرنامەیەکی تایبەت بۆ زانیاری، پشکنین و ڕێنمایی ئۆتۆمبێل.");

        addCard("ئۆتۆمبێلی سەرەتایی",
            "Jeep Grand Cherokee Laredo 2007\n3.7L V6 • 6 Cylinders");

        addButton("⬅️ گەڕانەوە", () -> showHome());
    }
}
