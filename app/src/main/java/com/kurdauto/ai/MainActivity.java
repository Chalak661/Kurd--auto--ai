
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
import java.util.ArrayList;
import java.util.Locale;

public class MainActivity extends Activity {

    private final int BG = Color.rgb(10, 11, 14);
    private final int CARD = Color.rgb(25, 27, 32);
    private final int CARD2 = Color.rgb(35, 36, 40);
    private final int GOLD = Color.rgb(225, 181, 82);
    private final int WHITE = Color.WHITE;
    private final int GRAY = Color.rgb(180, 181, 185);
    private final int GREEN = Color.rgb(45, 165, 100);
    private final int RED = Color.rgb(205, 65, 65);

    private LinearLayout page;
    private GridLayout grid;
    private EditText symptomInput;
    private String selectedVehicle = "Jeep Grand Cherokee Laredo 2007";

    private static class Part {
        String name, icon, image, function, location, symptoms, checks, causes;

        Part(String n, String i, String img, String f,
             String l, String s, String c, String ca) {
            name=n; icon=i; image=img; function=f;
            location=l; symptoms=s; checks=c; causes=ca;
        }
    }

    private final ArrayList<Part> parts = new ArrayList<>();

    private void loadParts() {
        if (!parts.isEmpty()) return;

        parts.add(new Part("مۆتۆڕ","⚙️","part_engine",
            "وزەی پێویست بۆ جوڵەی ئۆتۆمبێل دروست دەکات. لە سیستەمی سووتاندن، پیستۆن، کرانک و ڤاڵڤ پێکدێت.",
            "لە بەشی پێشەوەی ئۆتۆمبێل.",
            "دەنگی نامۆ، لەرزین، کەمبوونی هێز، دووکەڵ یان بەکارهێنانی زۆری ڕۆن.",
            "ئاستی ڕۆن، پلەی گەرمی، کۆدی OBD-II و دۆخی کارکردن بپشکنە.",
            "کەمی ڕۆن، کێشەی جەرقە، سووتەمەنی یان بەشە میکانیکییەکان."));

        parts.add(new Part("گیربۆکس","⚙️","part_transmission",
            "گۆڕینی پلەی گێڕ و گواستنەوەی هێزی مۆتۆڕ بۆ چەرخەکان ئەنجام دەدات.",
            "لە نێوان مۆتۆڕ و شافت/سیستەمی گواستنەوە.",
            "دواکەوتنی گۆڕینی گێڕ، لەرزین، دەنگی نامۆ یان دەرچوونی ڕۆنی گیربۆکس.",
            "ئاست و دۆخی ڕۆنی گیربۆکس و کۆدی پەیوەندیدار بپشکنە.",
            "کەمی ڕۆن، کێشەی فشار، سێنسەر یان بەشی ناوخۆی گیربۆکس."));

        parts.add(new Part("سیستەمی بریک","🛑","part_brakes",
            "خێرایی ئۆتۆمبێل کەم دەکاتەوە و لە کاتی پێویستدا ئۆتۆمبێل دەوەستێنێت.",
            "لە چەرخەکان، دیسک، پاد و سیستەمی هیدرۆلیکی.",
            "دەنگ لە کاتی بریک، لەرزینی پێدالی بریک، لاچوونی ئۆتۆمبێل یان لاوازی بریک.",
            "پاد، دیسک، ئاستی شلەی بریک و چرای ئاگادارکردنەوە بپشکنە.",
            "بەسەرچوونی پاد، خراپی دیسک، کەمی شلە یان کێشەی هیدرۆلیک."));

        parts.add(new Part("ڕادیاتۆر","🌡️","part_radiator",
            "یارمەتی کەمکردنەوەی گەرمی مایعی ساردکەرەوە دەدات.",
            "لە سیستەمی ساردکردنەوە، زۆرجار لە پێشەوەی ئۆتۆمبێل.",
            "بەرزبوونەوەی پلەی گەرمی، دەرچوونی مایع یان گەرمبوونی زۆر.",
            "ئاستی مایع، لیک، فەن و شیلەکانی سیستەم بپشکنە. کاتێک گەرمە دەرپۆشی مەکەرەوە.",
            "لیک، داخستنی کەناڵەکان، کێشەی فەن یان thermostat."));

        parts.add(new Part("فلتەری هەوا","🌬️","part_air_filter",
            "هەوای پاک دەکاتەوە پێش ئەوەی بگاتە ناو مۆتۆڕ.",
            "لە ناو سندوقی فلتەری هەوا.",
            "کەمبوونی هێز، خراپبوونی کارکردن یان زیادبوونی بەکارهێنانی بەنزین.",
            "فلتەر بپشکنە و دڵنیا ببەوە ڕێگای هەوا داخراو نییە.",
            "پیسبوون، داخستنی فلتەر یان لیکی هەوا."));

        parts.add(new Part("فلتەری ڕۆن","🛢️","part_oil_filter",
            "پیسی و وردە پارچەکان لە ڕۆنی مۆتۆڕ جیا دەکاتەوە.",
            "لە سیستەمی ڕۆنی مۆتۆڕ.",
            "لیک لە فلتەر، کەمبوونی فشار یان پیسبوونی زووەوەی ڕۆن.",
            "شوێنی فلتەر و لیکی ڕۆن بپشکنە.",
            "فلتەری هەڵە، دانانی نادروست یان بەسەرچوونی فلتەر."));

        parts.add(new Part("ئۆیل پەمپ","🛢️","part_oil_pump",
            "ڕۆنی مۆتۆڕ بە فشار دەگوازێتەوە بۆ بەشە جووڵاوەکان.",
            "لە ناو مۆتۆڕ و سیستەمی ڕۆن.",
            "چرای فشار ڕۆن، دەنگی نامۆی مۆتۆڕ یان کەمبوونی فشار.",
            "فشار ڕۆن بە ئامێری گونجاو بپشکنە.",
            "کەمی ڕۆن، داخستنی ڕێڕەوی ڕۆن یان خراپی پەمپ."));

        parts.add(new Part("سپارک پلەگ","⚡","part_spark_plug",
            "جەرقە دروست دەکات بۆ سووتاندنی تێکەڵەی هەوا و بەنزین.",
            "لە ناو سیلێندەرەکانی مۆتۆڕ.",
            "لەرزین، misfire، کەمبوونی هێز و خراپبوونی ستارت.",
            "کۆدی P0300 تا P0306 و دۆخی سپارک پلەگ بپشکنە.",
            "بەسەرچوون، گەپێکی نادروست یان کێشەی جەرقە."));

        parts.add(new Part("کۆیلی جەرقە","🔌","part_coil",
            "ڤۆڵتاژی گونجاو بۆ دروستکردنی جەرقە دابین دەکات.",
            "لە سەر یان نزیک سپارک پلەگەکان.",
            "لەرزین، کەمبوونی هێز، misfire و چرای Check Engine.",
            "کۆدی misfire و پەیوەندی کارەبایی بپشکنە.",
            "خراپی کۆیل، وایەر یان پەیوەندی کارەبایی."));

        parts.add(new Part("ئینژێکتەر","💧","part_injector",
            "بەنزین بە بڕ و کاتی گونجاو دەخاتە ناو سیستەمی سووتاندن.",
            "لە سیستەمی سووتەمەنی مۆتۆڕ.",
            "ستارتی سەخت، لەرزین، بۆنی بەنزین یان کەمبوونی هێز.",
            "کۆدی OBD-II و فشار و کارکردنی injector بپشکنە.",
            "پیسبوون، داخستن، لیک یان کێشەی کارەبا."));

        parts.add(new Part("ثڕۆتل بۆدی","🔧","part_throttle",
            "ڕێژەی هەوای چوونە ناو مۆتۆڕ کۆنترۆڵ دەکات.",
            "لە ڕێڕەوی هەوای نێوان فلتەر و مۆتۆڕ.",
            "ناڕێکی خێرایی idle، وەستانی مۆتۆڕ یان وەڵامی خاو بە گاز.",
            "پشکنینی throttle body و کۆدی پەیوەندیدار.",
            "پیسبوون، کێشەی سێنسەر یان پەیوەندی کارەبایی."));

        parts.add(new Part("ئەلترناتەر","🔋","part_alternator",
            "کارەبا دروست دەکات و لە کاتی کارکردنی مۆتۆڕدا باتری شارژ دەکات.",
            "لە بەشی پێشەوەی مۆتۆڕ و بە belt دەسووڕێت.",
            "چرای باتری، لاوازی کارەبا یان کێشەی شارژ.",
            "ڤۆڵتاژی سیستەمی شارژ و belt بپشکنە.",
            "خراپی ئەلترناتەر، ڕێکخەری ڤۆڵتاژ یان belt."));

        parts.add(new Part("ستارتەر","🔩","part_starter",
            "مۆتۆڕ دەسووڕێنێت بۆ ئەوەی دەست بە کارکردن بکات.",
            "لە نزیک پەیوەندی مۆتۆڕ و گیربۆکس.",
            "کرتەی ستارت، سووڕنەکردنی مۆتۆڕ یان ستارتی هەندێک جار.",
            "باتری، پەیوەندی و سیستەمی ستارت بپشکنە.",
            "باتری لاواز، کێشەی ستارتەر یان وایەر."));

        parts.add(new Part("ئاو پەمپ","💧","part_water_pump",
            "مایعی ساردکەرەوە لە ناو مۆتۆڕ و ڕادیاتۆر دەسووڕێنێتەوە.",
            "لە سیستەمی ساردکردنەوەی مۆتۆڕ.",
            "لیک، دەنگی پەمپ یان بەرزبوونەوەی پلەی گەرمی.",
            "شوێنی لیک و کارکردنی سیستەمی ساردکردنەوە بپشکنە.",
            "خراپی پەمپ، بیرینگ یان گاسکێت."));

        parts.add(new Part("تایمینگ چین","⚙️","part_timing_chain",
            "هاوکاتی نێوان کرانک و کامشافت ڕێک دەخات.",
            "لە ناو بەشی تایمینگ مۆتۆڕ.",
            "دەنگی زنجیر، کەمبوونی هێز یان کۆدی تایمینگ.",
            "کۆدی OBD-II و دەنگی مۆتۆڕ لەلایەن پسپۆڕەوە بپشکنرێت.",
            "کشانی زنجیر، خراپی tensioner یان کەمبوونی ڕۆن."));

        parts.add(new Part("سێنسەری ئۆکسجین","📡","part_o2_sensor",
            "ڕێژەی ئۆکسجینی گازی دەرچوو دەپێوێت و زانیاری بۆ ECU دەنێرێت.",
            "لە سیستەمی دەرچوونی گاز.",
            "چرای Check Engine، زیادبوونی سووتەمەنی یان کۆدی O2.",
            "کۆدی OBD-II و زانیاری live data بپشکنە.",
            "خراپی سێنسەر، وایەر یان لیکی exhaust."));

        parts.add(new Part("باتری","🔋","part_battery",
            "کارەبای پێویست بۆ ستارت و سیستەمە کارەباییەکان دابین دەکات.",
            "لە شوێنی دیاریکراوی بەشی مۆتۆڕ.",
            "ستارتی لاواز، چرای لاواز یان کارنەکردنی هەندێک سیستەم.",
            "ڤۆڵتاژ، سەری باتری و سیستەمی شارژ بپشکنە.",
            "کۆتایی تەمەنی باتری، پەیوەندی پیس یان کێشەی شارژ."));

        parts.add(new Part("فەن","🌀","part_fan",
            "هەوا بە ڕادیاتۆر دەگوازێتەوە بۆ یارمەتیدانی کەمکردنەوەی گەرمی.",
            "لە پشت یان پێش ڕادیاتۆر.",
            "بەرزبوونەوەی گەرمی بە تایبەتی لە کاتی وەستان.",
            "کارکردنی فەن و فیوز و ڕیلەی پەیوەندیدار بپشکنە.",
            "مۆتۆڕی فەن، فیوز، ڕیلە یان سێنسەر."));

        parts.add(new Part("ترمۆستات","🌡️","part_thermostat",
            "جریانی مایعی ساردکەرەوە بە پێی پلەی گەرمی ڕێک دەخات.",
            "لە ڕێڕەوی مایعی ساردکەرەوە.",
            "گەرمی زۆر، گەرمبوونی خاو یان گۆڕانی نائاسایی پلەی گەرمی.",
            "پلەی گەرمی و جریانی سیستەم لەلایەن پسپۆڕەوە بپشکنرێت.",
            "گیرکردنی ترمۆستات یان کێشەی سیستەمی ساردکردنەوە."));

        parts.add(new Part("سێنسەری کرانک","📡","part_crank_sensor",
            "شوێن و خێرایی سووڕانی کرانک دەناسێنێت بۆ ECU.",
            "لە نزیک کرانک یان قەداغەی مۆتۆڕ.",
            "هەڵنەکردنی مۆتۆڕ، وەستانی لەناکاو یان کۆدی پەیوەندیدار.",
            "کۆدی OBD-II و پەیوەندی سێنسەر بپشکنە.",
            "خراپی سێنسەر، وایەر یان پەیوەندی."));

        parts.add(new Part("سێنسەری کامشافت","📡","part_cam_sensor",
            "زانیاری شوێنی کامشافت بۆ ڕێکخستنی جەرقە و سووتاندن دەدات.",
            "لە نزیک کامشافت یان سەری مۆتۆڕ.",
            "ستارتی سەخت، کارکردنی نائاسایی یان کۆدی تایمینگ.",
            "کۆدی OBD-II و سیگناڵی سێنسەر بپشکنە.",
            "خراپی سێنسەر، وایەر یان کێشەی تایمینگ."));

        parts.add(new Part("فلتەری بەنزین","⛽","part_fuel_filter",
            "وردە پیسییەکان لە بەنزین جیا دەکاتەوە.",
            "لە ڕێڕەوی سووتەمەنی.",
            "کەمبوونی هێز، ستارتی سەخت یان کارکردنی نائاسایی.",
            "فشار و جریانی سووتەمەنی بە ئامێری گونجاو بپشکنە.",
            "داخستن یان پیسبوونی فلتەر."));

        parts.add(new Part("سیستەمی دەرچوونی گاز","💨","part_exhaust",
            "گازی دەرچوو بە شێوەیەکی ڕێکخراو لە مۆتۆڕ دوور دەخاتەوە.",
            "لە ژێر ئۆتۆمبێل و پشت مۆتۆڕ.",
            "دەنگی بەرز، بۆنی گاز یان کەمبوونی هێز.",
            "لیک، زەنگ و کۆدی سێنسەرەکانی exhaust بپشکنە.",
            "لیک، داخستن یان خراپی بەشەکانی سیستەم."));

        parts.add(new Part("بیرینگی چەرخ","⚙️","part_wheel_bearing",
            "سووڕانی چەرخ بە شێوەیەکی نەرم و کەمکردنەوەی friction یارمەتیدەدات.",
            "لە ناو hub ـی هەر چەرخێک.",
            "دەنگی وزەوز، زیادبوونی دەنگ بە خێرایی یان لەرزین.",
            "پشکنینی بیرینگ لەلایەن میکانیکەوە.",
            "بەسەرچوون، زیانی بیرینگ یان داخڵبوونی ئاو."));

        parts.add(new Part("سیستەمی فەرمان","🛞","part_steering",
            "یارمەتی گۆڕینی ئاراستەی چەرخە پێشەوەکان دەدات.",
            "لە فەرمان و بەشەکانی پەیوەندیدار.",
            "قورس بوونی فەرمان، دەنگ یان لاچوونی ئۆتۆمبێل.",
            "مایع و پەیوەندییەکان بپشکنە؛ پشکنینی پسپۆڕ پێویستە.",
            "کێشەی مایع، پەمپ، rack یان بەشەکان."));

        parts.add(new Part("مایەی فەرمان","🛢️","part_power_steering",
            "لە سیستەمی فەرمانی هیدرۆلیکی یارمەتی گواستنەوەی فشار دەدات.",
            "لە تانکی مایعی فەرمان و سیستەمی پەیوەندیدار.",
            "دەنگی پەمپ، قورس بوونی فەرمان یان لیک.",
            "ئاستی مایع و لیک بپشکنە.",
            "کەمی مایع، لیک یان خراپی پەمپ."));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        loadParts();
        showHome();
    }

    private int dp(int n) {
        return (int)(n * getResources().getDisplayMetrics().density);
    }

    private GradientDrawable shape(int color, int radius, int stroke) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        if (stroke != 0) d.setStroke(dp(1), stroke);
        return d;
    }

    private TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setTypeface(Typeface.DEFAULT, bold ? Typeface.BOLD : Typeface.NORMAL);
        t.setPadding(dp(9), dp(8), dp(9), dp(8));
        t.setTextDirection(View.TEXT_DIRECTION_RTL);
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

        LinearLayout flag = new LinearLayout(this);
        flag.setOrientation(LinearLayout.VERTICAL);
        flag.setGravity(Gravity.CENTER);
        int[] colors = {Color.rgb(210,35,45), WHITE, GREEN};
        for (int c : colors) {
            View line = new View(this);
            line.setBackgroundColor(c);
            flag.addView(line, new LinearLayout.LayoutParams(dp(95), dp(3)));
        }
        page.addView(flag);

        TextView brand = text("KURD AUTO AI", 27, GOLD, true);
        brand.setPadding(0, dp(15), 0, 0);
        page.addView(brand);

        page.addView(text(title, 15, GRAY, true));
        addSpace(12);
    }

    private void addSpace(int h) {
        View v = new View(this);
        page.addView(v, new LinearLayout.LayoutParams(1, dp(h)));
    }

    private void addTitle(String s) {
        TextView t = text(s, 19, GOLD, true);
        t.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        t.setPadding(dp(5), dp(13), dp(5), dp(9));
        page.addView(t);
    }

    private void addCard(View child) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(12), dp(10), dp(12), dp(10));
        box.setBackground(shape(CARD, 17, Color.rgb(83,68,43)));
        box.addView(child);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, dp(5), 0, dp(8));
        page.addView(box, p);
    }

    private void addButton(String title, Runnable action) {
        TextView b = text(title, 16, GOLD, true);
        b.setBackground(shape(CARD2, 14, GOLD));
        b.setPadding(dp(12), dp(15), dp(12), dp(15));
        b.setOnClickListener(v -> action.run());
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, dp(5), 0, dp(6));
        page.addView(b, p);
    }

    private void addTile(String icon, String title, String imageName, Runnable action) {
        LinearLayout tile = new LinearLayout(this);
        tile.setOrientation(LinearLayout.VERTICAL);
        tile.setGravity(Gravity.CENTER);
        tile.setPadding(dp(5), dp(10), dp(5), dp(10));
        tile.setBackground(shape(CARD, 17, Color.rgb(113,87,42)));

        int imageId = getResources().getIdentifier(
            imageName, "drawable", getPackageName());

        if (imageId != 0) {
            ImageView img = new ImageView(this);
            img.setImageResource(imageId);
            img.setScaleType(ImageView.ScaleType.FIT_CENTER);
            tile.addView(img, new LinearLayout.LayoutParams(-1, dp(85)));
        } else {
            TextView emoji = text(icon, 42, GOLD, true);
            tile.addView(emoji, new LinearLayout.LayoutParams(-1, dp(85)));
        }

        TextView label = text(title, 14, WHITE, true);
        tile.addView(label);

        tile.setOnClickListener(v -> action.run());

        GridLayout.LayoutParams p = new GridLayout.LayoutParams();
        p.width = 0;
        p.height = -2;
        p.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
        p.setMargins(dp(5), dp(5), dp(5), dp(5));
        grid.addView(tile, p);
    }

    private void addPartImage(String imageName, String icon) {
        int id = getResources().getIdentifier(imageName, "drawable", getPackageName());
        if (id != 0) {
            ImageView img = new ImageView(this);
            img.setImageResource(id);
            img.setScaleType(ImageView.ScaleType.FIT_CENTER);
            addCard(img);
            img.getLayoutParams().height = dp(180);
        } else {
            addCard(text(icon, 65, GOLD, true));
        }
    }

    private void showHome() {
        setup("سیستەمی زیرەکی ئۆتۆمبێل");

        addCard(text("بەخێربێیت بۆ Kurd Auto AI\nزانیاری و یارمەتی تەکنیکی بۆ ئۆتۆمبێلەکان", 17, WHITE, true));

        addTitle("ئۆتۆمبێلی تۆ");

        LinearLayout car = new LinearLayout(this);
        car.setOrientation(LinearLayout.VERTICAL);
        car.setGravity(Gravity.CENTER);
        car.setPadding(dp(10), dp(12), dp(10), dp(12));
        car.setBackground(shape(CARD, 20, GOLD));

        int id = getResources().getIdentifier("jeep_2007", "drawable", getPackageName());
        if (id != 0) {
            ImageView image = new ImageView(this);
            image.setImageResource(id);
            image.setScaleType(ImageView.ScaleType.FIT_CENTER);
            car.addView(image, new LinearLayout.LayoutParams(-1, dp(205)));
        } else {
            car.addView(text("🚙", 75, GOLD, true));
        }

        car.addView(text(selectedVehicle, 19, GOLD, true));
        car.addView(text("3.7L V6  |  6 سیلێندەر  |  بەنزین", 14, WHITE, true));
        addCard(car);

        addTitle("بەشە سەرەکییەکان");
        grid = new GridLayout(this);
        grid.setColumnCount(2);
        page.addView(grid);

        addTile("🚙","ئۆتۆمبێلەکەم","",() -> showVehicle());
        addTile("⚙️","پارچەکانی ئۆتۆمبێل","",() -> showParts());
        addTile("🔍","دەستنیشانکردنی کێشە","",() -> showDiagnosis());
        addTile("🔧","ڕێنمایی چاککردنەوە","",() -> showRepair());
        addTile("🛢️","چاودێری و خزمەتگوزاری","",() -> showMaintenance());
        addTile("📟","کۆدەکانی OBD-II","",() -> showObd());
        addTile("📘","فێربوونی ئۆتۆمبێل","",() -> showLearning());
        addTile("ℹ️","دەربارەی بەرنامە","",() -> showAbout());

        addSpace(12);
        addButton("گەڕانەوە بۆ سەرەتا", () -> showHome());
    }

    private void showVehicle() {
        setup("زانیاری ئۆتۆمبێل");

        addCard(text("Jeep Grand Cherokee Laredo 2007", 21, GOLD, true));
        addTitle("تایبەتمەندییەکان");

        String[] data = {
            "مۆدێل: Jeep Grand Cherokee Laredo",
            "ساڵ: 2007",
            "مۆتۆڕ: 3.7L V6",
            "سیلێندەر: 6",
            "سووتەمەنی: بەنزین",
            "سیستەمی گێڕ: ئۆتۆماتیک",
            "ڕەنگ: نەوتی تۆخ"
        };

        for (String s : data) addCard(text(s, 15, WHITE, false));

        addButton("گۆڕینی ئۆتۆمبێل", () -> {
            String[] choices = {
                "Jeep Grand Cherokee Laredo 2007",
                "Jeep Grand Cherokee 2008",
                "Jeep Grand Cherokee 2009"
            };
            new AlertDialog.Builder(this)
                .setTitle("هەڵبژاردنی ئۆتۆمبێل")
                .setItems(choices, (d,w) -> {
                    selectedVehicle = choices[w];
                    showVehicle();
                })
                .setNegativeButton("داخستن", null).show();
        });

        addButton("گەڕانەوە", () -> showHome());
    }

    private void showParts() {
        setup("کتێبخانەی پارچەکانی ئۆتۆمبێل");
        addCard(text("هەر پارچەیەک هەڵبژێرە بۆ بینینی ئەرک، شوێن، نیشانەی خراپی و ڕێنمایی پشکنین.", 15, WHITE, false));

        EditText search = new EditText(this);
        search.setSingleLine(true);
        search.setTextColor(WHITE);
        search.setHintTextColor(GRAY);
        search.setHint("گەڕان بە ناوی پارچە...");
        search.setPadding(dp(12), dp(12), dp(12), dp(12));
        search.setBackground(shape(CARD2, 12, GOLD));
        page.addView(search);

        addButton("گەڕان", () -> showPartSearch(search.getText().toString()));

        grid = new GridLayout(this);
        grid.setColumnCount(2);
        page.addView(grid);

        for (int i=0; i<parts.size(); i++) {
            final int index=i;
            Part p=parts.get(i);
            addTile(p.icon,p.name,p.image,() -> showPartInfo(index));
        }

        addButton("گەڕانەوە", () -> showHome());
    }

    private void showPartSearch(String q) {
        setup("ئەنجامی گەڕان");
        boolean found=false;
        for (int i=0;i<parts.size();i++) {
            if (parts.get(i).name.contains(q.trim()) || q.trim().isEmpty()) {
                final int x=i;
                addButton(parts.get(i).icon+"  "+parts.get(i).name,() -> showPartInfo(x));
                found=true;
            }
        }
        if (!found) addCard(text("هیچ پارچەیەک نەدۆزرایەوە.",16,WHITE,false));
        addButton("گەڕانەوە",() -> showParts());
    }

    private void showPartInfo(int i) {
        Part p=parts.get(i);
        setup("وردەکاری پارچە");

        addPartImage(p.image,p.icon);
        addCard(text(p.name,24,GOLD,true));

        addTitle("ئەرکی پارچە");
        addCard(text(p.function,15,WHITE,false));

        addTitle("شوێنی پارچە");
        addCard(text(p.location,15,WHITE,false));

        addTitle("نیشانەکانی خراپی");
        addCard(text(p.symptoms,15,WHITE,false));

        addTitle("ڕێنمایی پشکنین");
        addCard(text(p.checks,15,WHITE,false));

        addTitle("هۆکارە ئەگەرییەکان");
        addCard(text(p.causes,15,WHITE,false));

        addCard(text("ئاگاداری: ئەم زانیارییانە فێرکاری و سەرەتایین. پێش گۆڕینی پارچە، پشکنینی دروست ئەنجام بدە.",13,GRAY,false));

        addButton("دەستنیشانکردنی کێشە",() -> showDiagnosis());
        addButton("گەڕانەوە بۆ پارچەکان",() -> showParts());
    }

    private void showDiagnosis() {
        setup("سیستەمی دەستنیشانکردنی کێشە");

        addCard(text("نیشانەکانی ئۆتۆمبێلەکەت بە وردی بنووسە. ئەنجامەکان هۆکارە ئەگەرییەکانن، نەک دڵنیایی تەواو.",15,WHITE,false));

        symptomInput = new EditText(this);
        symptomInput.setTextColor(WHITE);
        symptomInput.setHintTextColor(GRAY);
        symptomInput.setHint("نموونە: مۆتۆڕ لەرزین دەکات و چرای Check Engine هەڵکراوە...");
        symptomInput.setGravity(Gravity.TOP | Gravity.RIGHT);
        symptomInput.setMinLines(4);
        symptomInput.setPadding(dp(12),dp(12),dp(12),dp(12));
        symptomInput.setBackground(shape(CARD2,14,GOLD));
        page.addView(symptomInput);

        addSpace(8);
        addButton("شیکردنەوەی نیشانەکان",() -> analyze(symptomInput.getText().toString()));

        addTitle("کێشە باوەکان");
        addButton("دەنگی نامۆی مۆتۆڕ",() -> analyze("دەنگی نامۆی مۆتۆڕ"));
        addButton("گەرمی مۆتۆڕ",() -> analyze("گەرمی مۆتۆڕ"));
        addButton("لەرزینی مۆتۆڕ",() -> analyze("لەرزینی مۆتۆڕ"));
        addButton("زیادبوونی بەکارهێنانی بەنزین",() -> analyze("زیادبوونی بەنزین"));
        addButton("هەڵنەکردنی ئۆتۆمبێل",() -> analyze("هەڵنەکردنی ئۆتۆمبێل"));
        addButton("چرای Check Engine",() -> analyze("چرای Check Engine"));
        addButton("لیککردنی ڕۆن",() -> analyze("لیککردنی ڕۆن"));

        addButton("گەڕانەوە",() -> showHome());
    }

    private void analyze(String problem) {
        String p=problem.toLowerCase(Locale.ROOT);
        String result;
        String warning="ئەنجامەکە پێویستی بە زانیاری و پشکنینی زیاتر هەیە.";
        String checks="کۆدی OBD-II بخوێنەوە و پشکنینی فنی ئەنجام بدە.";

        if (p.contains("گەرمی") || p.contains("حرارة")) {
            result="هۆکارە ئەگەرییەکان:\n• کەمی مایعی ساردکەرەوە\n• ڕادیاتۆر یان فەن\n• ترمۆستات\n• ئاو پەمپ\n• لیک لە سیستەمی ساردکردنەوە";
            checks="ئاستی مایع تەنها کاتێک مۆتۆڕ ساردە بپشکنە. لیک و فەن بپشکنە.";
            warning="ئەگەر گەرمی زۆر بەرزە، ئۆتۆمبێل بوەستێنە. دەرپۆشی ڕادیاتۆر لە کاتی گەرمی مەکەرەوە.";
        } else if (p.contains("لەرز") || p.contains("اهتزاز")) {
            result="هۆکارە ئەگەرییەکان:\n• سپارک پلەگ\n• کۆیلی جەرقە\n• ئینژێکتەر\n• engine mount\n• misfire";
            checks="کۆدی P0300 تا P0306 و دۆخی جەرقە و سووتاندن بپشکنە.";
        } else if (p.contains("بەنزین") || p.contains("سووتەمەنی")) {
            result="هۆکارە ئەگەرییەکان:\n• فلتەری هەوا\n• سێنسەری ئۆکسجین\n• ئینژێکتەر\n• فشار تایەر\n• کێشەی سووتاندن";
            checks="بەکارهێنانی بەنزین بە شێوازی دروست بپێوە و live data و کۆدی OBD-II بپشکنە.";
        } else if (p.contains("هەڵن") || p.contains("ستارت")) {
            result="هۆکارە ئەگەرییەکان:\n• باتری\n• ستارتەر\n• پەیوەندی کارەبایی\n• فیوز و ڕیلە\n• سیستەمی سووتەمەنی";
            checks="جیاوازی بکە: مۆتۆڕ دەسووڕێت بەڵام هەڵناکات، یان هەر ناسووڕێت.";
        } else if (p.contains("دەنگ") || p.contains("growl")) {
            result="هۆکارە ئەگەرییەکان:\n• belt و pulley\n• بیرینگ\n• سیستەمی دەرچوونی گاز\n• بەشەکانی مۆتۆڕ\n• ڕۆن و فشار ڕۆن";
            checks="شوێنی دەنگ، کاتی دەرکەوتن و گۆڕانی دەنگ بە زیادبوونی RPM تۆمار بکە.";
        } else if (p.contains("چێک") || p.contains("check engine")) {
            result="چرای Check Engine دەتوانێت پەیوەندی بە سێنسەر، جەرقە، سووتاندن یان سیستەمی exhaust هەبێت.";
            checks="کۆدی OBD-II بخوێنەوە. پێش خوێندنەوەی کۆد باتری جیا مەکەرەوە.";
        } else if (p.contains("ڕۆن") || p.contains("لیک")) {
            result="هۆکارە ئەگەرییەکان:\n• فلتەری ڕۆن\n• گاسکێت\n• کاسەی ڕۆن\n• seal\n• پەیوەندییەکانی ڕۆن";
            checks="شوێنی لیک و ئاستی ڕۆن بپشکنە. ئەگەر چرای فشار ڕۆن هەڵکرا، مۆتۆڕ بوەستێنە.";
        } else {
            result="هۆکاری کێشەکە بە وردی دیاری نەکرا. زانیاری زیاتر لەبارەی دەنگ، کات، چرای ئاگادارکردنەوە و شێوازی کارکردن پێویستە.";
        }

        setup("ئەنجامی شیکردنەوە");
        addCard(text("نیشانەی تۆ:\n"+problem,17,GOLD,true));
        addTitle("هۆکارە ئەگەرییەکان");
        addCard(text(result,15,WHITE,false));
        addTitle("پشکنینی پێشنیارکراو");
        addCard(text(checks,15,WHITE,false));
        addCard(text("ئاگاداری:\n"+warning,14,RED,true));
        addCard(text("ئەم سیستەمە شیکردنەوەی سەرەتاییە و بە AI یان OBD بە ئۆتۆمبێلەکەتەوە نەبەستراوە.",13,GRAY,false));

        addButton("دووبارە پشکنین",() -> showDiagnosis());
        addButton("بینینی پارچەکان",() -> showParts());
        addButton("گەڕانەوە",() -> showHome());
    }

    private void showObd() {
        setup("کتێبخانەی کۆدەکانی OBD-II");
        addCard(text("کۆدەکان بۆ فێربوون و ناسینی هەڵەکانن. کۆدی تەنها بەڵگەی خراپی پارچەیەک نییە؛ پێویستی بە پشکنینی زیاتر هەیە.",14,WHITE,false));

        String[][] codes = {
            {"P0300","Misfire چەند سیلێندەر","کێشەی سووتاندن یان جەرقە."},
            {"P0301","Misfire سیلێندەری 1","سپارک پلەگ، کۆیل، ئینژێکتەر یان کێشەی compression."},
            {"P0302","Misfire سیلێندەری 2","سپارک پلەگ، کۆیل، ئینژێکتەر یان کێشەی compression."},
            {"P0303","Misfire سیلێندەری 3","سپارک پلەگ، کۆیل، ئینژێکتەر یان کێشەی compression."},
            {"P0304","Misfire سیلێندەری 4","سپارک پلەگ، کۆیل، ئینژێکتەر یان کێشەی compression."},
            {"P0305","Misfire سیلێندەری 5","سپارک پلەگ، کۆیل، ئینژێکتەر یان کێشەی compression."},
            {"P0306","Misfire سیلێندەری 6","سپارک پلەگ، کۆیل، ئینژێکتەر یان کێشەی compression."},
            {"P0171","تێکەڵەی هەوا و سووتەمەنی لاوازە","لیک هەوا، فشار سووتەمەنی یان سێنسەر."},
            {"P0172","تێکەڵەی سووتەمەنی زۆرە","سێنسەر، ئینژێکتەر یان فشار سووتەمەنی."},
            {"P0420","کارایی کاتالیزەر","کاتالیزەر، سێنسەری ئۆکسجین یان لیکی exhaust."},
            {"P0128","پلەی گەرمی مۆتۆڕ","ترمۆستات یان سیستەمی ساردکردنەوە."},
            {"P0135","گەرماکەری O2 sensor","سێنسەر، فیوز یان وایەر."}
        };

        for (String[] c : codes) {
            LinearLayout box = new LinearLayout(this);
            box.setOrientation(LinearLayout.VERTICAL);
            box.setPadding(dp(10),dp(7),dp(10),dp(7));
            box.setBackground(shape(CARD,14,GOLD));
            box.addView(text(c[0],19,GOLD,true));
            box.addView(text(c[1],15,WHITE,true));
            box.addView(text(c[2],13,GRAY,false));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1,-2);
            lp.setMargins(0,dp(5),0,dp(5));
            page.addView(box,lp);
        }

        addButton("گەڕانەوە",() -> showHome());
    }

    private void showRepair() {
        setup("ڕێنمایی چاککردنەوە");
        addCard(text("ڕێنمایی فێرکاری بۆ تێگەیشتن لە سیستەمەکانی ئۆتۆمبێل. چاککردنی بریک، سووتەمەنی و کارەبای پڕمەترسی بسپێرە بە پسپۆڕ.",14,WHITE,false));

        String[][] repair = {
            {"سیستەمی ڕۆن","پشکنینی ئاستی ڕۆن، دڵنیابوون لە جۆری گونجاو و پشکنینی لیک."},
            {"سیستەمی ساردکردنەوە","پشکنینی مایع، ڕادیاتۆر و فەن. دەرپۆشی ڕادیاتۆر لە کاتی گەرمی مەکەرەوە."},
            {"سیستەمی کارەبا","پشکنینی باتری، شارژ، فیوز و پەیوەندییەکان."},
            {"سیستەمی جەرقە","پشکنینی سپارک پلەگ، کۆیل و کۆدی misfire."},
            {"سیستەمی سووتەمەنی","پشکنینی فشار و کۆدی OBD-II بە ئامێری گونجاو."},
            {"سیستەمی بریک","پشکنینی پاد، دیسک و شلەی بریک لەلایەن میکانیکی پسپۆڕ."},
            {"گیربۆکس","پشکنینی لیک، ڕۆن و کۆدی گیربۆکس بە ڕێنمایی بەرهەمهێنەر."}
        };

        for (String[] r : repair) {
            addTitle(r[0]);
            addCard(text(r[1],15,WHITE,false));
        }
        addButton("گەڕانەوە",() -> showHome());
    }

    private void showMaintenance() {
        setup("خشتەی چاودێری ئۆتۆمبێل");
        addCard(text("ئەم خشتەیە بیرخستنەوەی گشتییە. ماوەی خزمەتگوزاری بە کتێبی Jeep و دۆخی بەکارهێنان دیاری بکە.",14,WHITE,false));

        String[][] items = {
            {"ڕۆنی مۆتۆڕ","بەپێی ڕێنمایی بەرهەمهێنەر و جۆری ڕۆن."},
            {"فلتەری ڕۆن","زۆرجار لەگەڵ گۆڕینی ڕۆن."},
            {"فلتەری هەوا","پشکنینی بەردەوام و گۆڕین کاتێک پیس یان داخراوە."},
            {"باتری","پشکنینی شارژ و سەری باتری."},
            {"تایەر","پشکنینی فشار، دۆخ و یەکسانی خواردن."},
            {"مایعی ساردکەرەوە","پشکنینی ئاست و دۆخی مایع لە کاتی ساردبوون."},
            {"بریک","پشکنینی پاد، دیسک و شلەی بریک."},
            {"گیربۆکس","پشکنینی لیک و خزمەتگوزاری بەپێی ڕێنمایی."},
            {"belt","پشکنینی درز، خراپی و دەنگ."}
        };

        for (String[] x : items) {
            addCard(text(x[0]+"\n"+x[1],15,WHITE,true));
        }

        addButton("گەڕانەوە",() -> showHome());
    }

    private void showLearning() {
        setup("فێربوونی ئۆتۆمبێل");

        String[][] lessons = {
            {"مۆتۆڕ چی دەکات؟","مۆتۆڕ وزەی سووتەمەنی دەگۆڕێت بۆ وزەی میکانیکی بۆ جوڵاندنی ئۆتۆمبێل."},
            {"ECU چییە؟","ECU کۆمپیوتەری کۆنترۆڵی مۆتۆڕە و زانیاری سێنسەرەکان بەکاردەهێنێت."},
            {"OBD-II چییە؟","ستانداردێکە بۆ خوێندنەوەی کۆدەکانی هەڵە و زانیارییەکانی ئۆتۆمبێل بە ئامێری گونجاو."},
            {"سیستەمی ساردکردنەوە","مایعی ساردکەرەوە گەرمی مۆتۆڕ کۆنترۆڵ دەکات."},
            {"سیستەمی جەرقە","جەرقەی پێویست بۆ سووتاندنی تێکەڵەی هەوا و بەنزین دروست دەکات."},
            {"سیستەمی سووتەمەنی","بەنزین هەڵدەگرێت، دەیگوازێتەوە و بە بڕی پێویست دەیگەیەنێت."}
        };

        for (String[] l : lessons) {
            addTitle(l[0]);
            addCard(text(l[1],15,WHITE,false));
        }

        addButton("گەڕانەوە",() -> showHome());
    }

    private void showAbout() {
        setup("دەربارەی Kurd Auto AI");
        addCard(text("KURD AUTO AI",27,GOLD,true));
        addCard(text("بەرنامەیەکی کوردی بۆ فێربوون، زانیاری و چاودێری ئۆتۆمبێل.",16,WHITE,false));

        addTitle("تواناکانی وەشانی ئێستا");
        addCard(text(
            "• کتێبخانەی پارچەکانی ئۆتۆمبێل\n"+
            "• زانیاری ئەرک و شوێنی پارچەکان\n"+
            "• نیشانە و هۆکارە ئەگەرییەکانی خراپی\n"+
            "• دەستنیشانکردنی سەرەتایی\n"+
            "• کتێبخانەی کۆدەکانی OBD-II\n"+
            "• ڕێنمایی چاودێری و خزمەتگوزاری\n"+
            "• فێربوونی بنەماکانی ئۆتۆمبێل",
            15,WHITE,false));

        addCard(text("تێبینی: وەشانی ئێستا ئۆفلاینە. پەیوەندی بە AI، شیکردنەوەی وێنە و خوێندنەوەی ڕاستەوخۆی OBD-II هێشتا پێویستی بە پەرەپێدانی جیاواز هەیە.",14,GRAY,false));

        addButton("گەڕانەوە",() -> showHome());
    }
}
