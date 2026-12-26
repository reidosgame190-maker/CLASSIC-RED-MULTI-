
package com.classicred.multi;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.content.Intent;
import android.net.Uri;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ScrollView;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {

    private LinearLayout layout;

    private final int red = Color.rgb(255, 35, 45);
    private final int black = Color.rgb(15, 15, 18);
    private final int white = Color.WHITE;

    private static final int PICK_PS1_GAME = 1001;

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

        addConsole("🎮 PLAYSTATION 1", "Emulador PS1", true);
        addConsole("🔥 PLAYSTATION 2", "Emulador PS2", false);
        addConsole("🕹️ SUPER NINTENDO", "Emulador SNES", false);
        addConsole("👾 NINTENDO NES", "Emulador NES", false);

        addSpace();

        TextView library = new TextView(this);
        library.setText("MINHA BIBLIOTECA");
        library.setTextColor(red);
        library.setTextSize(22);
        library.setTypeface(null, Typeface.BOLD);
        layout.addView(library);

        TextView info = new TextView(this);
        info.setText(
            "Selecione seus jogos para começar.\n\n" +
            "Capas 3D | Favoritos | Jogos recentes\n" +
            "Salvamento | Controles Bluetooth"
        );
        info.setTextColor(white);
        info.setTextSize(15);
        info.setPadding(8, 15, 8, 15);
        layout.addView(info);

        setContentView(scroll);
    }

    private void addConsole(String name, String description,
                            boolean ps1) {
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

        button.setOnClickListener(v -> {
            if (ps1) {
                openPs1Game();
            } else {
                Toast.makeText(this,
                    "Este emulador ainda será integrado.",
                    Toast.LENGTH_LONG).show();
            }
        });
    }

    private void openPs1Game() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("*/*");
        intent.addCategory(Intent.CATEGORY_OPENABLE);

        try {
            startActivityForResult(intent, PICK_PS1_GAME);
        } catch (Exception e) {
            Toast.makeText(this,
                "Não foi possível abrir os arquivos.",
                Toast.LENGTH_LONG).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode,
            int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_PS1_GAME &&
                resultCode == RESULT_OK && data != null) {

            Uri gameUri = data.getData();

            if (gameUri != null) {
                Toast.makeText(this,
                    "Jogo selecionado. O núcleo PS1 ainda precisa ser conectado.",
                    Toast.LENGTH_LONG).show();
            }
        }
    }

    private void addSpace() {
        View space = new View(this);
        layout.addView(space,
            new LinearLayout.LayoutParams(1, 25));
    }
}
