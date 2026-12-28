
package com.kurdauto.ai;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    private final int BG = Color.rgb(12, 13, 15);
    private final int CARD = Color.rgb(27, 29, 32);
    private final int GOLD = Color.rgb(218, 174, 76);
    private final int WHITE = Color.WHITE;
    private final int GRAY = Color.rgb(175, 175, 175);
    private final int GREEN = Color.rgb(30, 145, 75);
    private final int RED = Color.rgb(190, 45, 45);

    private LinearLayout page;
    private EditText symptomInput;
    private String selectedVehicle = "Jeep Grand Cherokee Laredo 2007";

    private final String[] partNames = {
        "فلتەری هەوا", "باتری", "ڕادیاتۆر",
        "ئۆیل پەمپ", "فلتەری ڕۆن", "سپارک پلەگ",
        "کۆیل", "ئینژێکتەر", "ثڕۆتل بۆدی",
        "ئەلترناتەر", "ستارتەر", "ئاو پەمپ",
        "تایمینگ چین", "سێنسەری ئۆکسجین", "مۆتۆڕ"
    };

    private final String[] partIcons = {
        "🌬️", "🔋", "🌡️", "🛢️", "⚙️",
        "⚡", "🔌", "💧", "🔧", "⚡",
        "🔩", "💦", "⚙️", "📡", "🚘"
    };

    private final String[] partInfo = {
        "فلتەری هەوا هەوای پاک دەگوازێتەوە بۆ مۆتۆڕ. پیسبوونی دەکرێت کاریگەری لەسەر کارکردنی مۆتۆڕ هەبێت.",
        "باتری کارەبای پێویست بۆ ستارت و سیستەمە کارەباییەکان دابین دەکات.",
        "ڕادیاتۆر گەرمای مایعی ساردکەرەوە کەم دەکاتەوە و یارمەتی پاراستنی پلەی گەرمی مۆتۆڕ دەدات.",
        "ئۆیل پەمپ ڕۆنی مۆتۆڕ بە سیستەمی ڕۆن گەیەنێت.",
        "فلتەری ڕۆن پیسی و وردە پارچەکانی ناو ڕۆن دەگرێت.",
        "سپارک پلەگ جەرقە دروست دەکات بۆ سووتاندنی تێکەڵەی هەوا و بەنزین.",
        "کۆیل ڤۆڵتاژی پێویست بۆ دروستکردنی جەرقە دابین دەکات.",
        "ئینژێکتەر بەنزین بە شێوەی پێویست دەخاتە ناو سیلێندەر.",
        "ثڕۆتل بۆدی ڕێژەی هەوای چوونە ناو مۆتۆڕ کۆنترۆڵ دەکات.",
        "ئەلترناتەر کارەبا دروست دەکات و باتری شارژ دەکات.",
        "ستارتەر یارمەتی دەدات مۆتۆڕ دەست بە سووڕان بکات.",
        "ئاو پەمپ مایعی ساردکەرەوە دەسووڕێنێتەوە.",
        "تایمینگ چین هاوکاتی جوڵەی بەشەکانی مۆتۆڕ ڕێک دەخات.",
        "سێنسەری ئۆکسجین زانیاریی ئۆکسجینی گازی دەرچوو دەدات بە کۆمپیوتەری ئۆتۆمبێل.",
        "مۆتۆڕ وزەی پێویست بۆ جوڵەی ئۆتۆمبێل دروست دەکات."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    private int dp(int value) {
        return (int)(value * getResources().getDisplayMetrics().density);
    }

    private GradientDrawable shape(int color, int radius, int stroke) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        if (stroke > 0) d.setStroke(dp(1), stroke);
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setTypeface(null, bold ? Typeface.BOLD : Typeface.NORMAL);
        t.setPadding(dp(8), dp(8), dp(8), dp(8));
        return t;
    }

    private void setup(String title) {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BG);

        page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(16), dp(12), dp(16), dp(25));
        scroll.addView(page);

        setContentView(scroll);

        LinearLayout flags = new LinearLayout(this);
        flags.setOrientation(LinearLayout.HORIZONTAL);
        flags.setGravity(Gravity.CENTER);
        flags.addView(flagLine(RED));
        flags.addView(flagLine(WHITE));
        flags.addView(flagLine(GREEN));
        page.addView(flags);

        TextView heading = text("KURD AUTO AI", 25, GOLD, true);
        heading.setPadding(0, dp(17), 0, dp(2));
        page.addView(heading);

        TextView sub = text(title, 15, GRAY, true);
        page.addView(sub);

        addSpace(12);
    }

    private View flagLine(int color) {
        View v = new View(this);
        v.setBackgroundColor(color);
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(dp(65), dp(4));
        p.setMargins(dp(3), 0, dp(3), 0);
        v.setLayoutParams(p);
        return v;
    }

    private void addSpace(int height) {
        View v = new View(this);
        page.addView(v, new LinearLayout.LayoutParams(1, dp(height)));
    }

    private void addTitle(String title) {
        TextView t = text(title, 19, GOLD, true);
        t.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        t.setPadding(dp(5), dp(12), dp(5), dp(8));
        page.addView(t);
    }

    private void addCard(View view) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(12), dp(12), dp(12), dp(12));
        box.setBackground(shape(CARD, 16, Color.rgb(65, 59, 43)));
        box.addView(view);
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, dp(5), 0, dp(9));
        page.addView(box, p);
    }

    private void addButton(String title, Runnable action) {
        TextView b = text(title, 16, GOLD, true);
        b.setBackground(shape(CARD, 13, GOLD));
        b.setPadding(dp(12), dp(15), dp(12), dp(15));
        b.setOnClickListener(v -> action.run());

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, dp(5), 0, dp(6));
        page.addView(b, p);
    }

    private void addTile(String icon, String title, Runnable action) {
        TextView tile = text(icon + "\n" + title, 17, WHITE, true);
        tile.setBackground(shape(CARD, 15, GOLD));
        tile.setPadding(dp(5), dp(18), dp(5), dp(18));
        tile.setOnClickListener(v -> action.run());
        tile.setGravity(Gravity.CENTER);
        tile.setMinHeight(dp(105));

        GridLayout.LayoutParams p = new GridLayout.LayoutParams();
        p.width = 0;
        p.height = -2;
        p.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
        p.setMargins(dp(5), dp(5), dp(5), dp(5));
        grid.addView(tile, p);
    }

    private GridLayout grid;

    private void showHome() {
        setup("سیستەمی زیرەکی ئۆتۆمبێل");

        addCard(text("بەخێربێیت بۆ Kurd Auto AI\nیارمەتی و زانیاری بۆ ئۆتۆمبێلەکان", 17, WHITE, true));

        addTitle("ئۆتۆمبێلی تۆ");

        LinearLayout car = new LinearLayout(this);
        car.setOrientation(LinearLayout.VERTICAL);
        car.setGravity(Gravity.CENTER);
        car.setBackground(shape(CARD, 18, GOLD));
        car.setPadding(dp(10), dp(12), dp(10), dp(12));

        int imageId = getResources().getIdentifier(
            "jeep_2007", "drawable", getPackageName()
        );

        if (imageId != 0) {
            ImageView image = new ImageView(this);
            image.setImageResource(imageId);
            image.setScaleType(ImageView.ScaleType.FIT_CENTER);
            car.addView(image, new LinearLayout.LayoutParams(-1, dp(190)));
        } else {
            car.addView(text("🚙", 75, GOLD, true));
            car.addView(text("وێنەی ئۆتۆمبێل نەدۆزرایەوە", 12, GRAY, false));
        }

        car.addView(text(selectedVehicle, 19, GOLD, true));
        car.addView(text("3.7L V6  |  6 سیلێندەر  |  Dark Petroleum", 13, WHITE, true));
        addCard(car);

        addTitle("بەشەکانی بەرنامە");

        grid = new GridLayout(this);
        grid.setColumnCount(2);
        page.addView(grid);

        addTile("🚘", "ئۆتۆمبێلەکەم", () -> showVehicle());
        addTile("⚙️", "پارچەکانی مۆتۆڕ", () -> showParts());
        addTile("🔍", "دەستنیشانکردنی کێشە", () -> showDiagnosis());
        addTile("🔧", "ڕێنمایی چاککردنەوە", () -> showRepair());
        addTile("🛢️", "چاودێری و خزمەتگوزاری", () -> showMaintenance());
        addTile("ℹ️", "دەربارەی بەرنامە", () -> showAbout());

        addSpace(12);
        addButton("گەڕان بۆ پەڕەی سەرەکی", () -> showHome());
    }

    private void showVehicle() {
        setup("زانیاری ئۆتۆمبێل");

        addCard(text("🚙\nJeep Grand Cherokee Laredo\n2007", 23, GOLD, true));
        addTitle("تایبەتمەندییەکان");

        String[] details = {
            "مۆدێل: Jeep Grand Cherokee Laredo",
            "ساڵ: 2007",
            "مۆتۆڕ: 3.7L V6",
            "ژمارەی سیلێندەر: 6",
            "سووتەمەنی: بەنزین",
            "ڕەنگ: نەوتی تۆخ"
        };

        for (String s : details) {
            addCard(text(s, 16, WHITE, false));
        }

        addButton("گۆڕینی ئۆتۆمبێل", () -> showVehicleChoices());
        addButton("گەڕانەوە", () -> showHome());
    }

    private void showVehicleChoices() {
        String[] choices = {
            "Jeep Grand Cherokee Laredo 2007",
            "Jeep Grand Cherokee 2008",
            "Jeep Grand Cherokee 2009"
        };

        new AlertDialog.Builder(this)
            .setTitle("هەڵبژاردنی ئۆتۆمبێل")
            .setItems(choices, (dialog, which) -> {
                selectedVehicle = choices[which];
                showVehicle();
            })
            .setNegativeButton("داخستن", null)
            .show();
    }

    private void showParts() {
        setup("پارچەکانی مۆتۆڕ");

        addCard(text("پارچەیەک هەڵبژێرە بۆ بینینی زانیاری و ئەرکی ئەو پارچەیە.", 15, WHITE, false));

        EditText search = new EditText(this);
        search.setSingleLine(true);
        search.setTextColor(WHITE);
        search.setHintTextColor(GRAY);
        search.setHint("گەڕان بە ناوی پارچە...");
        search.setBackground(shape(CARD, 12, GOLD));
        page.addView(search);

        addButton("گەڕان", () -> showSearchResults(search.getText().toString()));

        grid = new GridLayout(this);
        grid.setColumnCount(2);
        page.addView(grid);

        for (int i = 0; i < partNames.length; i++) {
            final int index = i;
            addTile(partIcons[i], partNames[i],
                () -> showPartInfo(index));
        }

        addButton("گەڕانەوە", () -> showHome());
    }

    private void showSearchResults(String query) {
        setup("ئەنجامی گەڕان");

        boolean found = false;

        for (int i = 0; i < partNames.length; i++) {
            if (partNames[i].contains(query.trim()) ||
                query.trim().isEmpty()) {
                final int index = i;
                addButton(partIcons[i] + "  " + partNames[i],
                    () -> showPartInfo(index));
                found = true;
            }
        }

        if (!found) {
            addCard(text("هیچ پارچەیەک نەدۆزرایەوە.", 16, WHITE, false));
        }

        addButton("گەڕانەوە بۆ پارچەکان", () -> showParts());
    }

    private void showPartInfo(int index) {
        setup("زانیاری پارچە");

        addCard(text(partIcons[index] + "\n" + partNames[index], 25, GOLD, true));

        addTitle("ئەرکی پارچە");
        addCard(text(partInfo[index], 16, WHITE, false));

        addTitle("تێبینی");
        addCard(text(
            "ئەگەر گومان لە خراپی ئەم پارچەیە هەیە، پێش گۆڕینی پارچەکە پشکنینی دروست ئەنجام بدە.",
            14, GRAY, false
        ));

        addButton("گەڕانەوە بۆ پارچەکان", () -> showParts());
        addButton("دەستنیشانکردنی کێشە", () -> showDiagnosis());
    }

    private void showDiagnosis() {
        setup("دەستنیشانکردنی کێشە");

        addCard(text(
            "نیشانەکانی ئۆتۆمبێلەکەت بنووسە. سیستەم هۆکارە ئەگەرییەکان پیشان دەدات.",
            15, WHITE, false
        ));

        addTitle("کێشەکە بنووسە");

        symptomInput = new EditText(this);
        symptomInput.setTextColor(WHITE);
        symptomInput.setHintTextColor(GRAY);
        symptomInput.setHint("بۆ نموونە: دەنگی نامۆ، لەرزین، گەرمی...");
        symptomInput.setGravity(Gravity.TOP | Gravity.RIGHT);
        symptomInput.setMinLines(4);
        symptomInput.setPadding(dp(12), dp(12), dp(12), dp(12));
        symptomInput.setBackground(shape(CARD, 14, GOLD));
        page.addView(symptomInput);

        addSpace(10);

        addButton("شیکردنەوەی کێشە", () ->
            analyzeProblem(symptomInput.getText().toString())
        );

        addTitle("هەڵبژاردنی کێشەی باو");

        addButton("دەنگی نامۆی مۆتۆڕ", () -> quickDiagnosis("دەنگی نامۆی مۆتۆڕ"));
        addButton("گەرمی مۆتۆڕ", () -> quickDiagnosis("گەرمی مۆتۆڕ"));
        addButton("لەرزینی مۆتۆڕ", () -> quickDiagnosis("لەرزینی مۆتۆڕ"));
        addButton("زیادبوونی بەکارهێنانی بەنزین", () -> quickDiagnosis("زیادبوونی بەنزین"));
        addButton("هەڵنەکردنی ئۆتۆمبێل", () -> quickDiagnosis("هەڵنەکردنی ئۆتۆمبێل"));

        addButton("گەڕانەوە", () -> showHome());
    }

    private void quickDiagnosis(String problem) {
        showDiagnosis();
        symptomInput.setText(problem);
        analyzeProblem(problem);
    }

    private void analyzeProblem(String problem) {
        String p = problem.toLowerCase();

        String result = "نیشانەکە پێویستی بە پشکنینی زیاتر هەیە. تکایە وردەکاری زیاتر بنووسە.";

        if (p.contains("دەنگ") || p.contains("growl")) {
            result =
                "هۆکارە ئەگەرییەکان:\n" +
                "١. کێشەی بەشی ڕۆن و ڕێژەی ڕۆن.\n" +
                "٢. بەشی بەردەوامی مۆتۆڕ.\n" +
                "٣. بەشی belt یان pulley.\n" +
                "٤. سیستەمی دەرچوونی گاز.\n\n" +
                "پێشنیار: شوێنی دەنگ و کاتی دەربڕینی دەنگەکە پشکنین بکە.";
        } else if (p.contains("گەرمی") || p.contains("حرارة")) {
            result =
                "هۆکارە ئەگەرییەکان:\n" +
                "١. کەمی مایعی ساردکەرەوە.\n" +
                "٢. کێشەی ڕادیاتۆر.\n" +
                "٣. کێشەی thermostat.\n" +
                "٤. کێشەی fan یان water pump.\n\n" +
                "ئاگاداری: ئەگەر پلەی گەرمی زۆر بەرزە، ئۆتۆمبێل بوەستێنە و تا سارد نەبێتەوە دەرپۆشی ڕادیاتۆر مەکەرەوە.";
        } else if (p.contains("لەرز") || p.contains("اهتزاز")) {
            result =
                "هۆکارە ئەگەرییەکان:\n" +
                "١. کێشەی spark plug.\n" +
                "٢. کێشەی ignition coil.\n" +
                "٣. کێشەی injector.\n" +
                "٤. کێشەی engine mount.\n\n" +
                "پێشنیار: کۆدی OBD-II بخوێنەوە بۆ دیاریکردنی هۆکار.";
        } else if (p.contains("بەنزین") || p.contains("سووتەمەنی")) {
            result =
                "هۆکارە ئەگەرییەکان:\n" +
                "١. پیسبوونی فلتەری هەوا.\n" +
                "٢. کێشەی oxygen sensor.\n" +
                "٣. کێشەی injector.\n" +
                "٤. فشار و دۆخی تایەرەکان.\n\n" +
                "پێشنیار: سەرەتا پشکنینی سێنسەر و فلتەری هەوا بکە.";
        } else if (p.contains("هەڵن") || p.contains("ستارت")) {
            result =
                "هۆکارە ئەگەرییەکان:\n" +
                "١. باتری لاواز.\n" +
                "٢. کێشەی ستارتەر.\n" +
                "٣. کێشەی کارەبا و وایەرەکان.\n" +
                "٤. کێشەی سیستەمی سووتەمەنی.\n\n" +
                "پێشنیار: پشکنینی باتری و پەیوەندییە کارەباییەکان بکە.";
        }

        setup("ئەنجامی شیکردنەوە");

        addCard(text("🔍 ئەنجامی پشکنین", 21, GOLD, true));
        addCard(text("نیشانە: " + problem, 16, WHITE, true));
        addCard(text(result, 15, WHITE, false));

        addCard(text(
            "تێبینی: ئەم ئەنجامە ڕێنمایی سەرەتاییە، نەک دەستنیشانکردنی دڵنیای کێشە. بۆ پشکنینی ورد، پێویستە ئۆتۆمبێل بپشکنرێت.",
            13, GRAY, false
        ));

        addButton("دووبارە پشکنین", () -> showDiagnosis());
        addButton("گەڕانەوە بۆ سەرەتا", () -> showHome());
    }

    private void showRepair() {
        setup("ڕێنمایی چاککردنەوە");

        addCard(text(
            "ڕێنمایی سەرەتایی بۆ چاودێری و چاککردنەوەی ئۆتۆمبێل.",
            16, WHITE, false
        ));

        addButton("سیستەمی ڕۆن", () ->
            showRepairInfo("پشکنینی ڕێژەی ڕۆن، دڵنیابوون لە ڕۆنی گونجاو و گۆڕینی فلتەری ڕۆن بە پێی ڕێنمایی بەرهەمهێنەر.")
        );

        addButton("سیستەمی ساردکردنەوە", () ->
            showRepairInfo("پشکنینی مایعی ساردکەرەوە، ڕادیاتۆر و fan. کاتێک مۆتۆڕ گەرمە دەرپۆشی ڕادیاتۆر مەکەرەوە.")
        );

        addButton("سیستەمی کارەبا", () ->
            showRepairInfo("پشکنینی باتری، ئەلترناتەر، فیوز و پەیوەندییە کارەباییەکان.")
        );

        addButton("سیستەمی جەرقە", () ->
            showRepairInfo("پشکنینی spark plug و ignition coil بە ئامێری گونجاو.")
        );

        addButton("سیستەمی سووتەمەنی", () ->
            showRepairInfo("پشکنینی فلتەری سووتەمەنی، injector و فشار بە ئامێری تایبەت.")
        );

        addButton("گەڕانەوە", () -> showHome());
    }

    private void showRepairInfo(String info) {
        new AlertDialog.Builder(this)
            .setTitle("ڕێنمایی چاککردنەوە")
            .setMessage(info)
            .setPositiveButton("باشە", null)
            .show();
    }

    private void showMaintenance() {
        setup("چاودێری و خزمەتگوزاری");

        addCard(text(
            "خشتەی گشتی بۆ بیرخستنەوەی چاودێری ئۆتۆمبێل. ماوەی گۆڕین بە ڕێنمایی کتێبی ئۆتۆمبێل و جۆری ڕۆن دیاری دەکرێت.",
            14, WHITE, false
        ));

        String[][] items = {
            {"ڕۆنی مۆتۆڕ", "بەپێی ماوەی دیاریکراوی بەرهەمهێنەر"},
            {"فلتەری ڕۆن", "لەگەڵ گۆڕینی ڕۆن"},
            {"فلتەری هەوا", "پشکنینی بەردەوام و گۆڕین کاتێک پیس بوو"},
            {"باتری", "پشکنینی شارژ و پەیوەندییەکان"},
            {"تایەر", "پشکنینی فشار و دۆخی تایەر"},
            {"مایعی ساردکەرەوە", "پشکنینی ئاست و دۆخی مایع"},
            {"بریک", "پشکنینی پاد و دیسک"}
        };

        for (String[] item : items) {
            addCard(text(
                item[0] + "\n" + item[1],
                15, WHITE, true
            ));
        }

        addButton("گەڕانەوە", () -> showHome());
    }

    private void showAbout() {
        setup("دەربارەی بەرنامە");

        addCard(text(
            "KURD AUTO AI",
            27, GOLD, true
        ));

        addCard(text(
            "بەرنامەیەکی کوردی بۆ زانیاری، فێربوون و چاودێری ئۆتۆمبێل.",
            16, WHITE, false
        ));

        addTitle("ئامانجەکان");
        addCard(text(
            "• ناساندنی پارچەکانی ئۆتۆمبێل\n" +
            "• زانیاری دەربارەی مۆتۆڕ\n" +
            "• یارمەتی لە تێگەیشتن لە کێشەکان\n" +
            "• ڕێنمایی چاودێری و خزمەتگوزاری\n" +
            "• پشتیوانی لە زمانی کوردی",
            15, WHITE, false
        ));

        addCard(text(
            "وەشانی ئێستا: سەرەتایی\n" +
            "داهاتوو: زیادکردنی پەیوەندی AI، شیکردنەوەی وێنە و خوێندنەوەی کۆدی OBD-II.",
            14, GRAY, false
        ));

        addButton("گەڕانەوە", () -> showHome());
    }
}
