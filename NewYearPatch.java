package com.yourgame;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.Toast;
import java.util.Calendar;

public class NewYearPatch {

    private static final String UPDATE_URL = "https://invite.viber.com/?g2=AQACcYV0hxswlFeYkjWG9KIciG7cjMkUC8rivxmQEKKu6OSDN8Ww%2FrFNL6pVaKOU";

    public static void apply(Activity activity) {
        checkUpdateDate(activity);
        attachSnowOverlay(activity);
    }

    public static void checkUpdateDate(Activity activity) {
        Calendar targetDate = Calendar.getInstance();
        targetDate.set(2027, Calendar.JANUARY, 5, 0, 0, 0);

        Calendar currentDate = Calendar.getInstance();

        if (!currentDate.before(targetDate)) {
            new AlertDialog.Builder(activity)
                .setTitle("🎄 Доступно новое обновление!")
                .setMessage("Новогодний ивент завершён! Нужно скачать новое обновление игры.")
                .setCancelable(false)
                .setPositiveButton("Скачать обновление", (dialog, which) -> {
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(UPDATE_URL));
                    activity.startActivity(intent);
                    activity.finish();
                })
                .show();
        }
    }

    public static void attachSnowOverlay(Activity activity) {
        ViewGroup rootView = activity.findViewById(android.R.id.content);
        if (rootView != null) {
            SnowView snowView = new SnowView(activity);
            rootView.addView(snowView, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            ));
        }
    }

    public static void selectNewYearSkin1(Context context) {
        saveSkin(context, "skin_ny_lololoshka", "🎅 Новогодний Лололошка");
    }

    public static void selectNewYearSkin2(Context context) {
        saveSkin(context, "skin_ny_fixplay", "⛄ Зимний Фиксплей");
    }

    private static void saveSkin(Context context, String skinId, String skinTitle) {
        SharedPreferences prefs = context.getSharedPreferences("GamePrefs", Context.MODE_PRIVATE);
        prefs.edit().putString("selected_skin", skinId).apply();
        Toast.makeText(context, "Выбран скин: " + skinTitle, Toast.LENGTH_SHORT).show();
    }
}
