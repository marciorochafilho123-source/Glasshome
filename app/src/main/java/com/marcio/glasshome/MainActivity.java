package com.marcio.glasshome;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(245, 248, 255));
        getWindow().setNavigationBarColor(Color.WHITE);
        getWindow().getDecorView().setSystemUiVisibility(
            android.view.View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR |
            android.view.View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
        );

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 35, 24, 20);

        GradientDrawable bg = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{
                Color.WHITE,
                Color.rgb(225, 237, 250),
                Color.rgb(245, 245, 255)
            }
        );
        layout.setBackground(bg);

        TextView clock = new TextView(this);
        clock.setText("09:41");
        clock.setTextSize(48);
        clock.setTextColor(Color.rgb(65, 85, 110));
        clock.setGravity(Gravity.CENTER);
        clock.setTypeface(null, Typeface.BOLD);
        layout.addView(clock);

        TextView title = new TextView(this);
        title.setText("GLASSHOME");
        title.setTextSize(20);
        title.setTextColor(Color.rgb(100, 120, 145));
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Seu Android. Seu estilo.");
        subtitle.setTextSize(14);
        subtitle.setTextColor(Color.GRAY);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 8, 0, 35);
        layout.addView(subtitle);

        String[] apps = {
            "Telefone", "Mensagens",
            "Câmera", "Galeria",
            "Internet", "Música",
            "Configurações", "Temas"
        };

        for (int i = 0; i < apps.length; i += 2) {
            LinearLayout row = new LinearLayout(this);
            row.setGravity(Gravity.CENTER);
            row.setOrientation(LinearLayout.HORIZONTAL);

            for (int j = i; j < i + 2; j++) {
                TextView app = new TextView(this);
                app.setText("◇\n" + apps[j]);
                app.setTextSize(17);
                app.setTextColor(Color.rgb(75, 100, 130));
                app.setGravity(Gravity.CENTER);

                GradientDrawable glass = new GradientDrawable();
                glass.setColor(0xCCFFFFFF);
                glass.setCornerRadius(28);
                glass.setStroke(2, 0xFFDCE8F5);
                app.setBackground(glass);

                LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(0, 110, 1);
                params.setMargins(7, 8, 7, 8);
                row.addView(app, params);
            }

            layout.addView(row);
        }

        TextView dock = new TextView(this);
        dock.setText("⌂       ◉       ▦       ⚙");
        dock.setTextSize(27);
        dock.setTextColor(Color.rgb(90, 115, 145));
        dock.setGravity(Gravity.CENTER);

        GradientDrawable dockBg = new GradientDrawable();
        dockBg.setColor(0xDDFFFFFF);
        dockBg.setCornerRadius(35);
        dockBg.setStroke(2, 0xFFE1EAF5);
        dock.setBackground(dockBg);

        LinearLayout.LayoutParams dockParams =
            new LinearLayout.LayoutParams(
                -1, 75
            );
        dockParams.setMargins(0, 35, 0, 0);
        layout.addView(dock, dockParams);

        setContentView(layout);
    }
}
