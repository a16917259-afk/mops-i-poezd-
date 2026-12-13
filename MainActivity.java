package com.yourgame;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView skinPreviewText;
    private TextView currentSkinLabel;
    private int score = 0;
    private TextView scoreText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(0xFF0B1E36);

        ScrollView scroll = new ScrollView(this);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);
        layout.setPadding(40, 60, 40, 60);

        TextView title = new TextView(this);
        title.setText("🎄 МОПС И ПОЕЗД: НОВЫЙ ГОД 🎄");
        title.setTextColor(0xFFFFD166);
        title.setTextSize(22f);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        skinPreviewText = new TextView(this);
        skinPreviewText.setText("🐶🧣");
        skinPreviewText.setTextSize(64f);
        skinPreviewText.setGravity(Gravity.CENTER);
        skinPreviewText.setPadding(0, 30, 0, 10);
        layout.addView(skinPreviewText);

        currentSkinLabel = new TextView(this);
        currentSkinLabel.setText("Скин: Лололошка");
        currentSkinLabel.setTextColor(0xFFFFFFFF);
        currentSkinLabel.setTextSize(18f);
        currentSkinLabel.setGravity(Gravity.CENTER);
        layout.addView(currentSkinLabel);

        scoreText = new TextView(this);
        scoreText.setText("Подарков собрано: 0");
        scoreText.setTextColor(0xFFA8DADC);
        scoreText.setTextSize(16f);
        scoreText.setGravity(Gravity.CENTER);
        scoreText.setPadding(0, 15, 0, 30);
        layout.addView(scoreText);

        Button playBtn = new Button(this);
        playBtn.setText("🚂 ПОЕХАЛИ! (+1 ПОДАРОК)");
        playBtn.setBackgroundColor(0xFF06D6A0);
        playBtn.setTextColor(0xFF0B1E36);
        playBtn.setOnClickListener(v -> {
            score++;
            scoreText.setText("Подарков собрано: " + score);
        });
        layout.addView(playBtn);

        TextView oldSkinsTitle = new TextView(this);
        oldSkinsTitle.setText("\nПерсонажи:");
        oldSkinsTitle.setTextColor(0xFFA8DADC);
        oldSkinsTitle.setGravity(Gravity.CENTER);
        layout.addView(oldSkinsTitle);

        addSkinButton(layout, "🧣 Лололошка", "🐶🧣", "Лололошка", 0xFF457B9D);
        addSkinButton(layout, "📄 А4", "🐶📄", "А4", 0xFF457B9D);
        addSkinButton(layout, "🎮 Фиксплей", "🐶🎮", "Фиксплей", 0xFF457B9D);

        View nyPanel = getLayoutInflater().inflate(R.layout.new_year_skins_panel, layout, false);
        layout.addView(nyPanel);

        Button btnNy1 = nyPanel.findViewById(R.id.btnSkinNewYear1);
        if (btnNy1 != null) {
            btnNy1.setOnClickListener(v -> {
                NewYearPatch.selectNewYearSkin1(this);
                skinPreviewText.setText("🐶🎅");
                currentSkinLabel.setText("Скин: Новогодний Лололошка");
            });
        }

        Button btnNy2 = nyPanel.findViewById(R.id.btnSkinNewYear2);
        if (btnNy2 != null) {
            btnNy2.setOnClickListener(v -> {
                NewYearPatch.selectNewYearSkin2(this);
                skinPreviewText.setText("🐶⛄");
                currentSkinLabel.setText("Скин: Зимний Фиксплей");
            });
        }

        scroll.addView(layout);
        root.addView(scroll);
        setContentView(root);

        NewYearPatch.apply(this);
    }

    private void addSkinButton(LinearLayout parent, String btnText, String emoji, String name, int color) {
        Button btn = new Button(this);
        btn.setText(btnText);
        btn.setBackgroundColor(color);
        btn.setTextColor(0xFFFFFFFF);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 10, 0, 0);
        btn.setLayoutParams(params);
        btn.setOnClickListener(v -> {
            SharedPreferences prefs = getSharedPreferences("GamePrefs", MODE_PRIVATE);
            prefs.edit().putString("selected_skin", name).apply();
            skinPreviewText.setText(emoji);
            currentSkinLabel.setText("Скин: " + name);
            Toast.makeText(this, "Выбран: " + name, Toast.LENGTH_SHORT).show();
        });
        parent.addView(btn);
    }
}
