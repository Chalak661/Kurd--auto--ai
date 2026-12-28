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
    private final int CARD2 = Color.rgb(35, 37, 42);
    private final int GOLD = Color.rgb(225, 181, 82);
    private final int WHITE = Color.WHITE;
    private final int GRAY = Color.rgb(180, 181, 185);
    private final int RED = Color.rgb(210, 75, 75);

    private LinearLayout page;
    private GridLayout grid;
    private String selectedVehicle = "Jeep Grand Cherokee Laredo 2007";
    private final ArrayList<Part> parts = new ArrayList<>();

    private static class Part {
        String name, image, function, location, symptoms, checks, causes;
        Part(String n, String im, String f, String l, String s, String c, String ca) {
            name=n; image=im; function=f; location=l; symptoms=s; checks=c; causes=ca;
        }
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        loadParts();
        showHome();
    }

    private int dp(int n) {
        return (int)(n * getResources().getDisplayMetrics().density + 0.5f);
    }

    private GradientDrawable shape(int color, int radius, int stroke) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        if (stroke != 0) d.setStroke(dp(1), stroke);
        return d;
    }

    private TextView txt(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setTypeface(Typeface.DEFAULT, bold ? Typeface.BOLD : Typeface.NORMAL);
        t.setPadding(dp(9), dp(8), dp(9), dp(8));
        t.setTextDirection(View.TEXT_DIRECTION_RTL);
        return t;
    }

    private void setup(String subtitle) {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BG);

        page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(16), dp(12), dp(16), dp(26));
        scroll.addView(page);
        setContentView(scroll);

        LinearLayout flag = new LinearLayout(this);
        flag.setOrientation(LinearLayout.VERTICAL);
        flag.setGravity(Gravity.CENTER);
        int[] colors = {Color.rgb(210,35,45), WHITE, Color.rgb(35,150,85)};
        for (int c : colors) {
            View stripe = new View(this);
            stripe.setBackgroundColor(c);
            flag.addView(stripe, new LinearLayout.LayoutParams(dp(100), dp(3)));
        }
        page.addView(flag);

        TextView brand = txt("KURD AUTO AI", 27, GOLD, true);
        brand.setPadding(0, dp(13), 0, dp(2));
        page.addView(brand);
        page.addView(txt(subtitle, 14, GRAY, true));
        space(12);
    }

    private void space(int h) {
        View v = new View(this);
        page.addView(v, new LinearLayout.LayoutParams(1, dp(h)));
    }

    private void title(String value) {
        TextView t = txt(value, 18, GOLD, true);
        t.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        t.setPadding(dp(5), dp(13), dp(5), dp(8));
        page.addView(t);
    }

    private void card(View child) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(11), dp(10), dp(11), dp(10));
        box.setBackground(shape(CARD, 17, Color.rgb(90,72,42)));
        box.addView(child);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.setMargins(0, dp(5), 0, dp(8));
        page.addView(box, lp);
    }

    private void button(String label, Runnable action) {
        TextView b = txt(label, 15, GOLD, true);
        b.setBackground(shape(CARD2, 14, GOLD));
        b.setPadding(dp(12), dp(14), dp(12), dp(14));
        b.setOnClickListener(v -> action.run());
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.setMargins(0, dp(5), 0, dp(6));
        page.addView(b, lp);
    }

    private int drawable(String name) {
        if (name == null || name.trim().isEmpty()) return 0;
        return getResources().getIdentifier(name, "drawable", getPackageName());
    }

    // Photo placeholder is used until real photo assets are added to res/drawable.
    private View photo(String imageName, int height, String caption) {
        FrameLayout frame = new FrameLayout(this);
        frame.setBackground(shape(Color.rgb(17,19,23), 14, Color.rgb(105,82,43)));
        int id = drawable(imageName);
        if (id != 0) {
            ImageView image = new ImageView(this);
            image.setImageResource(id);
            image.setScaleType(ImageView.ScaleType.CENTER_CROP);
            frame.addView(image, new FrameLayout.LayoutParams(-1, -1));
        } else {
            LinearLayout placeholder = new LinearLayout(this);
            placeholder.setGravity(Gravity.CENTER);
            placeholder.setOrientation(LinearLayout.VERTICAL);
            TextView mark = txt("KURD AUTO AI", 17, GOLD, true);
            TextView note = txt(caption, 12, GRAY, false);
            placeholder.addView(mark);
            placeholder.addView(note);
            frame.addView(placeholder, new FrameLayout.LayoutParams(-1, -1));
        }
        frame.setLayoutParams(new LinearLayout.LayoutParams(-1, dp(height)));
        return frame;
    }

    private void photoCard(String imageName, int height, String caption) {
        card(photo(imageName, height, caption));
    }

    private void tile(String title, String imageName, Runnable action) {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setGravity(Gravity.CENTER);
        item.setPadding(dp(7), dp(7), dp(7), dp(9));
        item.setBackground(shape(CARD, 16, Color.rgb(113,87,42)));

        int id = drawable(imageName);
        if (id != 0) {
            ImageView img = new ImageView(this);
            img.setImageResource(id);
            img.setScaleType(ImageView.ScaleType.CENTER_CROP);
            item.addView(img, new LinearLayout.LayoutParams(-1, dp(94)));
        } else {
            LinearLayout ph = new LinearLayout(this);
            ph.setGravity(Gravity.CENTER);
            ph.setBackground(shape(Color.rgb(17,19,23), 11, Color.rgb(87,69,39)));
            ph.addView(txt("KURD AUTO", 14, GOLD, true));
            item.addView(ph, new LinearLayout.LayoutParams(-1, dp(94)));
        }
        item.addView(txt(title, 13, WHITE, true));
        item.setOnClickListener(v -> action.run());

        GridLayout.LayoutParams lp = new GridLayout.LayoutParams();
        lp.width = 0;
        lp.height = -2;
        lp.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
        lp.setMargins(dp(4), dp(4), dp(4), dp(4));
        grid.addView(item, lp);
    }

    private void loadParts() {
        if (!parts.isEmpty()) return;
        add("مۆتۆڕ","part_engine","وزەی پێویست بۆ جوڵەی ئۆتۆمبێل دروست دەکات؛ لە پیستۆن، کرانک و ڤاڵڤ پێکدێت.","لە بەشی پێشەوەی ئۆتۆمبێل.","دەنگی نامۆ، لەرزین، کەمبوونی هێز، دووکەڵ یان بەکارهێنانی زۆری ڕۆن.","ئاستی ڕۆن، پلەی گەرمی و کۆدی OBD-II بپشکنە.","کەمی ڕۆن، کێشەی جەرقە، سووتەمەنی یان بەشە میکانیکییەکان.");
        add("گیربۆکس","part_transmission","پلەی گێڕ دەگۆڕێت و هێزی مۆتۆڕ بۆ چەرخەکان دەگوازێتەوە.","لە نێوان مۆتۆڕ و سیستەمی گواستنەوە.","دواکەوتنی گۆڕینی گێڕ، لەرزین یان لیکی ڕۆن.","ئاست و دۆخی ڕۆن و کۆدی گیربۆکس بپشکنە.","کەمی ڕۆن، کێشەی فشار، سێنسەر یان بەشی ناوخۆ.");
        add("سیستەمی بریک","part_brakes","خێرایی کەم دەکاتەوە و ئۆتۆمبێل دەوەستێنێت.","لە چەرخەکان، دیسک و پاد.","دەنگ، لەرزینی پێدالی بریک یان لاوازی بریک.","پاد، دیسک و شلەی بریک لەلایەن پسپۆڕەوە بپشکنرێت.","بەسەرچوونی پاد، خراپی دیسک یان کێشەی هیدرۆلیک.");
        add("ڕادیاتۆر","part_radiator","یارمەتی کەمکردنەوەی گەرمی مایعی ساردکەرەوە دەدات.","لە پێشەوەی سیستەمی ساردکردنەوە.","بەرزبوونەوەی پلەی گەرمی یان دەرچوونی مایع.","ئاستی مایع تەنها کاتێک مۆتۆڕ ساردە بپشکنە.","لیک، داخستنی کەناڵ، فەن یان ترمۆستات.");
        add("فلتەری هەوا","part_air_filter","هەوا پاک دەکاتەوە پێش چوونە ناو مۆتۆڕ.","لە سندوقی فلتەری هەوا.","کەمبوونی هێز یان زیادبوونی سووتەمەنی.","دۆخی فلتەر و ڕێگای هەوا بپشکنە.","پیسبوون، داخستن یان لیکی هەوا.");
        add("فلتەری ڕۆن","part_oil_filter","پیسی و وردە پارچەکان لە ڕۆنی مۆتۆڕ جیا دەکاتەوە.","لە سیستەمی ڕۆنی مۆتۆڕ.","لیک لە فلتەر یان ئاگادارکردنەوەی فشار ڕۆن.","شوێنی فلتەر و لیکی ڕۆن بپشکنە.","فلتەری هەڵە، دانانی نادروست یان بەسەرچوون.");
        add("ئۆیل پەمپ","part_oil_pump","ڕۆن بە فشار دەگوازێتەوە بۆ بەشە جووڵاوەکان.","لە ناو مۆتۆڕ و سیستەمی ڕۆن.","چرای فشار ڕۆن یان دەنگی نامۆی مۆتۆڕ.","فشار ڕۆن بە ئامێری گونجاو لەلایەن پسپۆڕەوە بپشکنرێت.","کەمی ڕۆن، داخستنی ڕێڕەو یان خراپی پەمپ.");
        add("سپارک پلەگ","part_spark_plug","جەرقە دروست دەکات بۆ سووتاندنی تێکەڵەی هەوا و بەنزین.","لە سیلێندەرەکانی مۆتۆڕ.","لەرزین، misfire، کەمبوونی هێز و ستارتی سەخت.","کۆدی P0300 تا P0306 بپشکنە.","بەسەرچوون، گەپێکی نادروست یان کێشەی جەرقە.");
        add("کۆیلی جەرقە","part_coil","ڤۆڵتاژی پێویست بۆ جەرقە دابین دەکات.","لە سەر یان نزیک سپارک پلەگەکان.","لەرزین، misfire و چرای Check Engine.","کۆدی misfire و پەیوەندییەکان بپشکنە.","خراپی کۆیل، وایەر یان پەیوەندی کارەبایی.");
        add("ئینژێکتەر","part_injector","بەنزین بە بڕی گونجاو دەخاتە ناو سیستەمی سووتاندن.","لە سیستەمی سووتەمەنی مۆتۆڕ.","ستارتی سەخت، لەرزین یان بۆنی بەنزین.","کۆدی OBD-II و پشکنینی پسپۆڕ پێویستە.","پیسبوون، داخستن، لیک یان کێشەی کارەبا.");
        add("ثڕۆتل بۆدی","part_throttle","ڕێژەی هەوای چوونە ناو مۆتۆڕ کۆنترۆڵ دەکات.","لە ڕێڕەوی هەوا نێوان فلتەر و مۆتۆڕ.","ناڕێکی idle یان وەڵامی خاو بە گاز.","کۆدی پەیوەندیدار و دۆخی throttle بپشکنە.","پیسبوون، سێنسەر یان پەیوەندی کارەبایی.");
        add("ئەلترناتەر","part_alternator","کارەبا دروست دەکات و باتری شارژ دەکات.","لە بەشی پێشەوەی مۆتۆڕ.","چرای باتری یان لاوازی کارەبا.","سیستەمی شارژ لەلایەن پسپۆڕەوە بپشکنرێت.","ئەلترناتەر، ڕێکخەری ڤۆڵتاژ یان belt.");
        add("ستارتەر","part_starter","مۆتۆڕ دەسووڕێنێت بۆ دەستپێکردنی کارکردن.","لە نزیک مۆتۆڕ و گیربۆکس.","کرتەی ستارت یان سووڕنەکردنی مۆتۆڕ.","باتری و سیستەمی ستارت بپشکنە.","باتری لاواز، ستارتەر یان وایەر.");
        add("ئاو پەمپ","part_water_pump","مایعی ساردکەرەوە لە سیستەمدا دەسووڕێنێتەوە.","لە سیستەمی ساردکردنەوە.","لیک، دەنگی پەمپ یان گەرمی زۆر.","لیک و سیستەمی ساردکردنەوە بپشکنە.","خراپی پەمپ، بیرینگ یان گاسکێت.");
        add("تایمینگ چین","part_timing_chain","هاوکاتی نێوان کرانک و کامشافت ڕێک دەخات.","لە ناو بەشی تایمینگ مۆتۆڕ.","دەنگی زنجیر، کەمبوونی هێز یان کۆدی تایمینگ.","پشکنینی پسپۆڕ و کۆدی OBD-II پێویستە.","کشانی زنجیر، tensioner یان کەمی ڕۆن.");
        add("سێنسەری ئۆکسجین","part_o2_sensor","ڕێژەی ئۆکسجینی گازی دەرچوو دەپێوێت.","لە سیستەمی دەرچوونی گاز.","چرای Check Engine یان زیادبوونی سووتەمەنی.","کۆدی OBD-II و live data بپشکنە.","سێنسەر، وایەر یان لیکی exhaust.");
        add("باتری","part_battery","کارەبای پێویست بۆ ستارت و سیستەمەکان دابین دەکات.","لە بەشی مۆتۆڕ.","ستارتی لاواز یان کارنەکردنی سیستەمەکان.","باتری و سیستەمی شارژ بپشکنە.","کۆتایی تەمەنی باتری یان کێشەی شارژ.");
        add("فەن","part_fan","هەوا بە ڕادیاتۆر دەگوازێتەوە بۆ کەمکردنەوەی گەرمی.","لە نزیک ڕادیاتۆر.","گەرمی زۆر بە تایبەتی لە کاتی وەستان.","پشکنینی فەن و فیوز لەلایەن پسپۆڕەوە.","مۆتۆڕی فەن، فیوز، ڕیلە یان سێنسەر.");
        add("ترمۆستات","part_thermostat","جریانی مایعی ساردکەرەوە بە پلەی گەرمی ڕێک دەخات.","لە ڕێڕەوی مایعی ساردکەرەوە.","گەرمی زۆر یان گەرمبوونی خاو.","سیستەمی ساردکردنەوە بپشکنە.","گیرکردنی ترمۆستات یان کێشەی سیستەم.");
        add("سێنسەری کرانک","part_crank_sensor","شوێن و خێرایی سووڕانی کرانک بۆ ECU دەناسێنێت.","لە نزیک کرانک یان قەداغەی مۆتۆڕ.","هەڵنەکردنی مۆتۆڕ یان وەستانی لەناکاو.","کۆدی OBD-II و پەیوەندی سێنسەر بپشکنە.","سێنسەر، وایەر یان پەیوەندی.");
        add("سێنسەری کامشافت","part_cam_sensor","زانیاری شوێنی کامشافت بۆ ECU دەنێرێت.","لە نزیک کامشافت یان سەری مۆتۆڕ.","ستارتی سەخت یان کۆدی تایمینگ.","کۆدی OBD-II بپشکنە.","سێنسەر، وایەر یان کێشەی تایمینگ.");
        add("فلتەری بەنزین","part_fuel_filter","پیسییەکان لە بەنزین جیا دەکاتەوە.","لە ڕێڕەوی سووتەمەنی.","کەمبوونی هێز یان ستارتی سەخت.","فشار و جریانی سووتەمەنی لەلایەن پسپۆڕەوە بپشکنرێت.","داخستن یان پیسبوونی فلتەر.");
        add("سیستەمی دەرچوونی گاز","part_exhaust","گازی دەرچوو بە شێوەیەکی ڕێکخراو دوور دەخاتەوە.","لە ژێر ئۆتۆمبێل.","دەنگی بەرز، بۆنی گاز یان کەمبوونی هێز.","لیک و داخستنی سیستەم بپشکنە.","لیک، داخستن یان خراپی بەشەکان.");
        add("بیرینگی چەرخ","part_wheel_bearing","یارمەتی سووڕانی نەرم و کەمکردنەوەی friction دەدات.","لە hub ـی چەرخ.","دەنگی وزەوز کە بە خێرایی زیاد دەبێت.","پشکنینی میکانیکی پێویستە.","بەسەرچوون یان زیانی بیرینگ.");
        add("سیستەمی فەرمان","part_steering","یارمەتی گۆڕینی ئاراستەی چەرخە پێشەوەکان دەدات.","لە فەرمان و بەشەکانی پەیوەندیدار.","قورس بوونی فەرمان، دەنگ یان لاچوون.","پشکنینی پسپۆڕ پێویستە.","کێشەی مایع، پەمپ، rack یان بەشەکان.");
        add("مایەی فەرمان","part_power_steering","لە سیستەمی هیدرۆلیکی فەرمان فشار دەگوازێتەوە.","لە تانکی مایعی فەرمان.","دەنگی پەمپ، قورس بوونی فەرمان یان لیک.","ئاستی مایع تەنها بەپێی ڕێنمایی ئۆتۆمبێل بپشکنە.","کەمی مایع، لیک یان خراپی پەمپ.");
    }

    private void add(String n, String im, String f, String l, String s, String c, String ca) {
        parts.add(new Part(n, im, f, l, s, c, ca));
    }

    private void showHome() {
        setup("سیستەمی زیرەکی ئۆتۆمبێل");
        card(txt("بەخێربێیت بۆ Kurd Auto AI\nزانیاری و یارمەتی تەکنیکی بۆ ئۆتۆمبێلەکان", 16, WHITE, true));
        title("ئۆتۆمبێلی تۆ");
        LinearLayout car = new LinearLayout(this);
        car.setOrientation(LinearLayout.VERTICAL);
        car.setGravity(Gravity.CENTER);
        car.setPadding(dp(9), dp(9), dp(9), dp(9));
        car.setBackground(shape(CARD, 19, GOLD));
        car.addView(photo("jeep_2007", 190, "وێنەی Jeep Grand Cherokee 2007"));
        car.addView(txt(selectedVehicle, 18, GOLD, true));
        car.addView(txt("3.7L V6  |  6 سیلێندەر  |  بەنزین", 13, WHITE, true));
        card(car);

        title("بەشە سەرەکییەکان");
        grid = new GridLayout(this);
        grid.setColumnCount(2);
        page.addView(grid);
        tile("ئۆتۆمبێلەکەم", "menu_vehicle", this::showVehicle);
        tile("پارچەکانی ئۆتۆمبێل", "menu_parts", this::showParts);
        tile("دەستنیشانکردنی کێشە", "menu_diagnosis", this::showDiagnosis);
        tile("ڕێنمایی چاککردنەوە", "menu_repair", this::showRepair);
        tile("چاودێری و خزمەتگوزاری", "menu_maintenance", this::showMaintenance);
        tile("کۆدەکانی OBD-II", "menu_obd", this::showObd);
        tile("فێربوونی ئۆتۆمبێل", "menu_learning", this::showLearning);
        tile("دەربارەی بەرنامە", "menu_about", this::showAbout);
    }

    private void showVehicle() {
        setup("زانیاری ئۆتۆمبێل");
        photoCard("jeep_2007", 205, "وێنەی ئۆتۆمبێل");
        card(txt(selectedVehicle, 20, GOLD, true));
        title("تایبەتمەندییەکان");
        String[] rows = {"مۆدێل: Jeep Grand Cherokee Laredo","ساڵ: 2007","مۆتۆڕ: 3.7L V6","سیلێندەر: 6","سووتەمەنی: بەنزین","گێڕ: ئۆتۆماتیک","ڕەنگ: نەوتی تۆخ"};
        for (String row : rows) card(txt(row, 15, WHITE, false));
        button("گۆڕینی ئۆتۆمبێل", () -> {
            String[] choices = {"Jeep Grand Cherokee Laredo 2007","Jeep Grand Cherokee 2008","Jeep Grand Cherokee 2009"};
            new AlertDialog.Builder(this).setTitle("هەڵبژاردنی ئۆتۆمبێل")
                .setItems(choices, (d,w) -> { selectedVehicle=choices[w]; showVehicle(); })
                .setNegativeButton("داخستن", null).show();
        });
        button("گەڕانەوە", this::showHome);
    }

    private void showParts() {
        setup("کتێبخانەی پارچەکانی ئۆتۆمبێل");
        card(txt("پارچەیەک هەڵبژێرە بۆ بینینی ئەرک، شوێن، نیشانە و هۆکارە ئەگەرییەکان.", 14, WHITE, false));
        EditText search = new EditText(this);
        search.setSingleLine(true);
        search.setTextColor(WHITE);
        search.setHintTextColor(GRAY);
        search.setHint("گەڕان بە ناوی پارچە...");
        search.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        search.setPadding(dp(12), dp(10), dp(12), dp(10));
        search.setBackground(shape(CARD2, 12, GOLD));
        page.addView(search);
        button("گەڕان", () -> showPartSearch(search.getText().toString()));
        grid = new GridLayout(this);
        grid.setColumnCount(2);
        page.addView(grid);
        for (int i=0; i<parts.size(); i++) {
            final int index=i;
            tile(parts.get(i).name, parts.get(i).image, () -> showPartInfo(index));
        }
        button("گەڕانەوە", this::showHome);
    }

    private void showPartSearch(String query) {
        setup("ئەنجامی گەڕان");
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        boolean found=false;
        for (int i=0; i<parts.size(); i++) {
            if (q.isEmpty() || parts.get(i).name.toLowerCase(Locale.ROOT).contains(q)) {
                final int index=i;
                button(parts.get(i).name, () -> showPartInfo(index));
                found=true;
            }
        }
        if (!found) card(txt("هیچ پارچەیەک نەدۆزرایەوە.", 15, WHITE, false));
        button("گەڕانەوە", this::showParts);
    }

    private void showPartInfo(int index) {
        Part p=parts.get(index);
        setup("وردەکاری پارچە");
        photoCard(p.image, 180, "وێنەی ڕاستەقینەی " + p.name);
        card(txt(p.name, 22, GOLD, true));
        title("ئەرکی پارچە"); card(txt(p.function, 15, WHITE, false));
        title("شوێنی پارچە"); card(txt(p.location, 15, WHITE, false));
        title("نیشانەکانی خراپی"); card(txt(p.symptoms, 15, WHITE, false));
        title("ڕێنمایی پشکنین"); card(txt(p.checks, 15, WHITE, false));
        title("هۆکارە ئەگەرییەکان"); card(txt(p.causes, 15, WHITE, false));
        card(txt("ئاگاداری: ئەم زانیارییانە فێرکارییە. کار لەسەر بریک، سووتەمەنی، کارەبا و بەشە گەرمەکان بسپێرە بە میکانیکی پسپۆڕ.", 13, GRAY, false));
        button("دەستنیشانکردنی کێشە", this::showDiagnosis);
        button("گەڕانەوە بۆ پارچەکان", this::showParts);
    }

    private void showDiagnosis() {
        setup("سیستەمی دەستنیشانکردنی کێشە");
        card(txt("نیشانەکانی ئۆتۆمبێلەکەت بنووسە. ئەنجامەکان هۆکارە ئەگەرییەکانن، نەک دڵنیایی تەواو.", 14, WHITE, false));
        EditText input = new EditText(this);
        input.setTextColor(WHITE);
        input.setHintTextColor(GRAY);
        input.setHint("نموونە: مۆتۆڕ لەرزین دەکات و چرای Check Engine هەڵکراوە...");
        input.setGravity(Gravity.TOP | Gravity.RIGHT);
        input.setMinLines(4);
        input.setPadding(dp(12), dp(12), dp(12), dp(12));
        input.setBackground(shape(CARD2, 14, GOLD));
        page.addView(input);
        space(7);
        button("شیکردنەوەی نیشانەکان", () -> analyze(input.getText().toString()));
        title("کێشە باوەکان");
        button("دەنگی نامۆی مۆتۆڕ", () -> analyze("دەنگی نامۆی مۆتۆڕ"));
        button("گەرمی مۆتۆڕ", () -> analyze("گەرمی مۆتۆڕ"));
        button("لەرزینی مۆتۆڕ", () -> analyze("لەرزینی مۆتۆڕ"));
        button("زیادبوونی بەکارهێنانی بەنزین", () -> analyze("زیادبوونی بەنزین"));
        button("هەڵنەکردنی ئۆتۆمبێل", () -> analyze("هەڵنەکردنی ئۆتۆمبێل"));
        button("چرای Check Engine", () -> analyze("چرای Check Engine"));
        button("لیککردنی ڕۆن", () -> analyze("لیککردنی ڕۆن"));
        button("گەڕانەوە", this::showHome);
    }

    private void analyze(String problem) {
        String p = problem == null ? "" : problem.toLowerCase(Locale.ROOT);
        String result, checks, warning="ئەنجامەکە پێویستی بە پشکنینی زیاتر هەیە.";
        if (p.contains("گەرمی") || p.contains("حرارة")) {
            result="• کەمی مایعی ساردکەرەوە\n• ڕادیاتۆر یان فەن\n• ترمۆستات\n• ئاو پەمپ\n• لیک لە سیستەمی ساردکردنەوە";
            checks="ئاستی مایع تەنها کاتێک مۆتۆڕ ساردە بپشکنە. دەرپۆشی ڕادیاتۆر لە کاتی گەرمی مەکەرەوە.";
            warning="ئەگەر گەرمی زۆر بەرزە، ئۆتۆمبێل بوەستێنە و بەردەوام مەڕۆ.";
        } else if (p.contains("لەرز") || p.contains("اهتزاز")) {
            result="• سپارک پلەگ\n• کۆیلی جەرقە\n• ئینژێکتەر\n• engine mount\n• misfire";
            checks="کۆدی P0300 تا P0306 و سیستەمی جەرقە لەلایەن پسپۆڕەوە بپشکنرێت.";
        } else if (p.contains("بەنزین") || p.contains("سووتەمەنی")) {
            result="• فلتەری هەوا\n• سێنسەری ئۆکسجین\n• ئینژێکتەر\n• فشار تایەر\n• کێشەی سووتاندن";
            checks="کۆدی OBD-II و زانیاری live data بپشکنە.";
        } else if (p.contains("هەڵن") || p.contains("ستارت")) {
            result="• باتری\n• ستارتەر\n• پەیوەندی کارەبایی\n• فیوز و ڕیلە\n• سیستەمی سووتەمەنی";
            checks="دیاری بکە مۆتۆڕ دەسووڕێت بەڵام هەڵناکات، یان هەر ناسووڕێت.";
        } else if (p.contains("دەنگ") || p.contains("growl")) {
            result="• belt و pulley\n• بیرینگ\n• سیستەمی دەرچوونی گاز\n• بەشەکانی مۆتۆڕ\n• ڕۆن و فشار ڕۆن";
            checks="شوێن و کاتی دەرکەوتنی دەنگ تۆمار بکە؛ دەست مەخە نزیک بەشە جووڵاوەکان.";
        } else if (p.contains("چێک") || p.contains("check engine")) {
            result="چرای Check Engine دەتوانێت پەیوەندی بە سێنسەر، جەرقە، سووتاندن یان exhaust هەبێت.";
            checks="کۆدی OBD-II بخوێنەوە؛ کۆد بە تەنها بەڵگەی خراپی پارچەیەک نییە.";
        } else if (p.contains("ڕۆن") || p.contains("لیک")) {
            result="• فلتەری ڕۆن\n• گاسکێت\n• کاسەی ڕۆن\n• seal\n• پەیوەندییەکانی ڕۆن";
            checks="شوێنی لیک و ئاستی ڕۆن بپشکنە. ئەگەر چرای فشار ڕۆن هەڵکرا، مۆتۆڕ بوەستێنە.";
        } else {
            result="هۆکار بە وردی دیاری نەکرا. زانیاری زیاتر لەبارەی دەنگ، کات، چرای ئاگادارکردنەوە و شێوازی کارکردن پێویستە.";
            checks="کۆدی OBD-II بخوێنەوە و پشکنینی فنی ئەنجام بدە.";
        }
        setup("ئەنجامی شیکردنەوە");
        card(txt("نیشانەی تۆ:\n"+problem, 16, GOLD, true));
        title("هۆکارە ئەگەرییەکان"); card(txt(result, 15, WHITE, false));
        title("پشکنینی پێشنیارکراو"); card(txt(checks, 15, WHITE, false));
        card(txt("ئاگاداری:\n"+warning, 14, RED, true));
        card(txt("ئەمە شیکردنەوەی سەرەتاییە؛ ئەپەکە هێشتا بە AI یان OBD ـی ڕاستەوخۆ نەبەستراوە.", 13, GRAY, false));
        button("دووبارە پشکنین", this::showDiagnosis);
        button("بینینی پارچەکان", this::showParts);
        button("گەڕانەوە", this::showHome);
    }

    private void showObd() {
        setup("کتێبخانەی کۆدەکانی OBD-II");
        card(txt("کۆدی هەڵە بە تەنها بەڵگەی خراپی پارچەیەک نییە؛ پێویستی بە پشکنینی زیاتر هەیە.", 14, WHITE, false));
        String[][] codes = {
            {"P0300","Misfire چەند سیلێندەر","کێشەی سووتاندن یان جەرقە."},
            {"P0301","Misfire سیلێندەری 1","سپارک پلەگ، کۆیل، ئینژێکتەر یان compression."},
            {"P0302","Misfire سیلێندەری 2","سپارک پلەگ، کۆیل، ئینژێکتەر یان compression."},
            {"P0303","Misfire سیلێندەری 3","سپارک پلەگ، کۆیل، ئینژێکتەر یان compression."},
            {"P0304","Misfire سیلێندەری 4","سپارک پلەگ، کۆیل، ئینژێکتەر یان compression."},
            {"P0305","Misfire سیلێندەری 5","سپارک پلەگ، کۆیل، ئینژێکتەر یان compression."},
            {"P0306","Misfire سیلێندەری 6","سپارک پلەگ، کۆیل، ئینژێکتەر یان compression."},
            {"P0171","تێکەڵەی هەوا و سووتەمەنی لاوازە","لیک هەوا، فشار سووتەمەنی یان سێنسەر."},
            {"P0172","تێکەڵەی سووتەمەنی زۆرە","سێنسەر، ئینژێکتەر یان فشار سووتەمەنی."},
            {"P0420","کارایی کاتالیزەر","کاتالیزەر، سێنسەری ئۆکسجین یان لیکی exhaust."},
            {"P0128","پلەی گەرمی مۆتۆڕ","ترمۆستات یان سیستەمی ساردکردنەوە."},
            {"P0135","گەرماکەری O2 sensor","سێنسەر، فیوز یان وایەر."}
        };
        for (String[] c : codes) {
            LinearLayout box = new LinearLayout(this);
            box.setOrientation(LinearLayout.VERTICAL);
            box.setPadding(dp(9), dp(7), dp(9), dp(7));
            box.setBackground(shape(CARD, 13, GOLD));
            box.addView(txt(c[0], 18, GOLD, true));
            box.addView(txt(c[1], 14, WHITE, true));
            box.addView(txt(c[2], 13, GRAY, false));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
            lp.setMargins(0, dp(5), 0, dp(5));
            page.addView(box, lp);
        }
        button("گەڕانەوە", this::showHome);
    }

    private void showRepair() {
        setup("ڕێنمایی چاککردنەوە");
        card(txt("ڕێنمایی فێرکارییە. چاککردنی بریک، سووتەمەنی، کارەبا و بەشە مەترسیدارەکان بسپێرە بە پسپۆڕ.", 14, WHITE, false));
        String[][] rows = {
            {"سیستەمی ڕۆن","ئاستی ڕۆن، جۆری گونجاو و لیک بپشکنە."},
            {"سیستەمی ساردکردنەوە","مایع، ڕادیاتۆر و فەن؛ دەرپۆشی ڕادیاتۆر لە کاتی گەرمی مەکەرەوە."},
            {"سیستەمی کارەبا","باتری، شارژ و فیوز لەلایەن کەسێکی شارەزاوە بپشکنرێت."},
            {"سیستەمی جەرقە","سپارک پلەگ، کۆیل و کۆدی misfire بپشکنە."},
            {"سیستەمی سووتەمەنی","فشار و کۆدی OBD-II بە ئامێری گونجاو بپشکنە."},
            {"سیستەمی بریک","پاد، دیسک و شلەی بریک لەلایەن میکانیکی پسپۆڕ."},
            {"گیربۆکس","لیک، ڕۆن و خزمەتگوزاری بەپێی ڕێنمایی بەرهەمهێنەر."}
        };
        for (String[] r : rows) { title(r[0]); card(txt(r[1], 14, WHITE, false)); }
        button("گەڕانەوە", this::showHome);
    }

    private void showMaintenance() {
        setup("خشتەی چاودێری ئۆتۆمبێل");
        card(txt("ئەم خشتەیە بیرخستنەوەی گشتییە. ماوەی خزمەتگوزاری بەپێی کتێبی Jeep و دۆخی بەکارهێنان دیاری بکە.", 14, WHITE, false));
        String[][] rows = {
            {"ڕۆنی مۆتۆڕ","بەپێی ڕێنمایی بەرهەمهێنەر و جۆری ڕۆن."},
            {"فلتەری ڕۆن","زۆرجار لەگەڵ گۆڕینی ڕۆن."},
            {"فلتەری هەوا","پشکنین و گۆڕین کاتێک پیس یان داخراوە."},
            {"باتری","پشکنینی شارژ و سەری باتری."},
            {"تایەر","پشکنینی فشار و دۆخی تایەر."},
            {"مایعی ساردکەرەوە","پشکنینی ئاست و دۆخی مایع لە کاتی ساردبوون."},
            {"بریک","پشکنینی پاد، دیسک و شلەی بریک."},
            {"گیربۆکس","پشکنینی لیک و خزمەتگوزاری بەپێی ڕێنمایی."},
            {"belt","پشکنینی درز، خراپی و دەنگ."}
        };
        for (String[] r : rows) card(txt(r[0]+"\n"+r[1], 14, WHITE, true));
        button("گەڕانەوە", this::showHome);
    }

    private void showLearning() {
        setup("فێربوونی ئۆتۆمبێل");
        String[][] rows = {
            {"مۆتۆڕ چی دەکات؟","مۆتۆڕ وزەی سووتەمەنی دەگۆڕێت بۆ وزەی میکانیکی."},
            {"ECU چییە؟","کۆمپیوتەری کۆنترۆڵی مۆتۆڕە و زانیاری سێنسەرەکان بەکاردەهێنێت."},
            {"OBD-II چییە؟","ستانداردێکە بۆ خوێندنەوەی کۆدەکانی هەڵە و زانیاری ئۆتۆمبێل."},
            {"سیستەمی ساردکردنەوە","مایعی ساردکەرەوە گەرمی مۆتۆڕ کۆنترۆڵ دەکات."},
            {"سیستەمی جەرقە","جەرقەی پێویست بۆ سووتاندنی هەوا و بەنزین دروست دەکات."},
            {"سیستەمی سووتەمەنی","بەنزین هەڵدەگرێت و بە بڕی پێویست دەیگەیەنێت."}
        };
        for (String[] r : rows) { title(r[0]); card(txt(r[1], 14, WHITE, false)); }
        button("گەڕانەوە", this::showHome);
    }

    private void showAbout() {
        setup("دەربارەی Kurd Auto AI");
        card(txt("KURD AUTO AI", 26, GOLD, true));
        card(txt("بەرنامەیەکی کوردی بۆ فێربوون، زانیاری و چاودێری ئۆتۆمبێل.", 15, WHITE, false));
        title("تواناکانی وەشانی ئێستا");
        card(txt("• کتێبخانەی پارچەکان\n• ئەرک و شوێنی پارچەکان\n• نیشانە و هۆکارە ئەگەرییەکان\n• دەستنیشانکردنی سەرەتایی\n• کۆدەکانی OBD-II\n• ڕێنمایی چاودێری\n• فێربوونی بنەماکانی ئۆتۆمبێل", 14, WHITE, false));
        card(txt("تێبینی: وەشانی ئێستا ئۆفلاینە. پەیوەندی AI، شیکردنەوەی وێنە و خوێندنەوەی ڕاستەوخۆی OBD-II لە قۆناغی داهاتوودا پەرەی پێ دەدرێت.", 13, GRAY, false));
        button("گەڕانەوە", this::showHome);
    }
}
