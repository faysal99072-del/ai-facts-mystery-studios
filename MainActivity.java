package com.mythrix.aifactsmystery;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    int bg = Color.rgb(16,24,39), panel = Color.rgb(29,41,59), gold = Color.rgb(214,168,79);
    EditText topic;
    Spinner language, category, format, duration;

    TextView text(String s, int size, int color, boolean bold) {
        TextView v = new TextView(this);
        v.setText(s); v.setTextSize(size); v.setTextColor(color);
        if (bold) v.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return v;
    }

    Spinner spinner(String[] values) {
        Spinner s = new Spinner(this);
        ArrayAdapter<String> a = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, values);
        a.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        s.setAdapter(a);
        return s;
    }

    LinearLayout section(String title, View child) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(16,12,16,12);
        box.setBackgroundColor(panel);
        TextView label = text(title, 14, gold, true);
        box.addView(label);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = 8;
        box.addView(child, p);
        return box;
    }

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20,24,20,24);
        root.setBackgroundColor(bg);
        scroll.addView(root);

        TextView brand = text("AI FACTS & MYSTERY", 24, Color.WHITE, true);
        root.addView(brand);
        TextView sub = text("STUDIO  •  SMART BALANCED PRODUCTION", 11, gold, true);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1,-2);
        sp.topMargin = 6; sp.bottomMargin = 20;
        root.addView(sub, sp);

        topic = new EditText(this);
        topic.setTextColor(Color.WHITE);
        topic.setHintTextColor(Color.LTGRAY);
        topic.setHint("Example: The mystery of black holes");
        topic.setTextSize(15);
        topic.setMinLines(2);
        topic.setGravity(Gravity.TOP);
        topic.setPadding(12,12,12,12);
        topic.setBackgroundColor(Color.rgb(42,55,74));
        root.addView(section("WHAT SHOULD THE VIDEO BE ABOUT?", topic), gap());

        language = spinner(new String[]{"English", "Hindi", "বাংলা"});
        root.addView(section("VIDEO LANGUAGE", language), gap());

        category = spinner(new String[]{"Facts", "Mystery", "Technology", "Science", "History"});
        root.addView(section("CATEGORY", category), gap());

        format = spinner(new String[]{"YouTube Shorts (30–60 seconds)", "Long Video"});
        root.addView(section("VIDEO FORMAT", format), gap());

        duration = spinner(new String[]{"5 minutes", "8 minutes", "10 minutes", "15 minutes", "20 minutes", "25 minutes", "30 minutes"});
        root.addView(section("LONG VIDEO DURATION", duration), gap());

        TextView note = text("Stock footage only • Multiple permitted sources • Automatic script, narration, subtitles and editing are planned features.", 12, Color.LTGRAY, false);
        note.setPadding(4,8,4,16);
        root.addView(note);

        Button start = new Button(this);
        start.setText("CREATE VIDEO");
        start.setTextColor(Color.rgb(16,24,39));
        start.setBackgroundTintList(android.content.res.ColorStateList.valueOf(gold));
        start.setOnClickListener(v -> {
            String t = topic.getText().toString().trim();
            if (t.isEmpty()) {
                topic.setError("Enter a video topic first");
                return;
            }
            new AlertDialog.Builder(this)
                .setTitle("Project setup saved")
                .setMessage("Topic: " + t +
                    "\nLanguage: " + language.getSelectedItem() +
                    "\nCategory: " + category.getSelectedItem() +
                    "\nFormat: " + format.getSelectedItem() +
                    "\nDuration: " + (format.getSelectedItemPosition()==0 ? "30–60 seconds" : duration.getSelectedItem()) +
                    "\n\nThis starter build contains the project setup screen. Online research, stock-footage providers, AI voice and video rendering still need backend/API integration.")
                .setPositiveButton("OK", null).show();
        });
        root.addView(start, gap());
        TextView footer = text("Version 0.1.0  |  Android 6.0+", 11, Color.GRAY, false);
        footer.setGravity(Gravity.CENTER);
        root.addView(footer);
        setContentView(scroll);
    }

    LinearLayout.LayoutParams gap() {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1,-2);
        p.bottomMargin = 12;
        return p;
    }
}
