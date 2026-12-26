
package com.classicred.multi;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ScrollView;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {

    private LinearLayout layout;

    private int red = Color.rgb(255, 35, 45);
    private int black = Color.rgb(15, 15, 18);
    private int white = Color.WHITE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    private void showHome() {
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(black);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(22, 28, 22, 28);

        scroll.addView(layout);

        TextView title = new TextView(this);
        title.setText("CLASSIC RED");
        title.setTextColor(red);
        title.setTextSize(32);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("MULTI EMULATOR");
        subtitle.setTextColor(white);
        subtitle.setTextSize(16);
        subtitle.setGravity(Gravity.CENTER);
        layout.addView(subtitle);

        addSpace();

        addConsole("🎮 PLAYSTATION 1",
                "Emulador PS1");

        addConsole("🔥 PLAYSTATION 2",
                "Emulador PS2");

        addConsole("🕹️ SUPER NINTENDO",
                "Emulador SNES");

        addConsole("👾 NINTENDO NES",
                "Emulador NES");

        addSpace();

        TextView library = new TextView(this);
        library.setText("MINHA BIBLIOTECA");
        library.setTextColor(red);
        library.setTextSize(22);
        library.setTypeface(null, Typeface.BOLD);
        layout.addView(library);

        TextView info = new TextView(this);
        info.setText(
            "Adicione seus jogos para começar.\n\n" +
            "Capas 3D | Favoritos | Jogos recentes\n" +
            "Salvamento | Controles Bluetooth"
        );
        info.setTextColor(white);
        info.setTextSize(15);
        info.setPadding(8, 15, 8, 15);
        layout.addView(info);

        Button settings = new Button(this);
        settings.setText("CONFIGURAÇÕES AUTOMÁTICAS");
        settings.setOnClickListener(v ->
            Toast.makeText(this,
                "Perfil do dispositivo em desenvolvimento",
                Toast.LENGTH_LONG).show()
        );
        layout.addView(settings);

        setContentView(scroll);
    }

    private void addConsole(String name, String description) {
        Button button = new Button(this);
        button.setText(name + "\n" + description);
        button.setTextColor(white);
        button.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(red)
        );
        button.setTextSize(16);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );

        params.setMargins(0, 10, 0, 10);
        layout.addView(button, params);

        button.setOnClickListener(v ->
            Toast.makeText(this,
                "Motor de emulação: " + name +
                " ainda será integrado.",
                Toast.LENGTH_LONG).show()
        );
    }

    private void addSpace() {
        View space = new View(this);
        layout.addView(space,
            new LinearLayout.LayoutParams(
                1, 25
            )
        );
    }
}
