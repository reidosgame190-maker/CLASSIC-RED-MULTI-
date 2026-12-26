
package com.classicred.multi;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.FrameLayout;
import android.widget.Toast;

import com.swordfish.libretrodroid.GLRetroView;
import com.swordfish.libretrodroid.GLRetroViewData;
import com.swordfish.libretrodroid.ShaderConfig;

import java.io.File;

public class Ps1Activity extends Activity {

    private GLRetroView retroView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        String gamePath = getIntent().getStringExtra("GAME_PATH");

        if (gamePath == null || gamePath.isEmpty()) {
            Toast.makeText(this,
                    "Nenhum jogo selecionado",
                    Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        try {
            File saves = new File(getFilesDir(), "saves");
            File system = new File(getFilesDir(), "system");

            if (!saves.exists()) {
                saves.mkdirs();
            }

            if (!system.exists()) {
                system.mkdirs();
            }

            GLRetroViewData data = new GLRetroViewData(this);

            data.coreFilePath =
                    "libpcsx_rearmed_libretro_android.so";

            data.gameFilePath = gamePath;
            data.systemDirectory = system.getAbsolutePath();
            data.savesDirectory = saves.getAbsolutePath();
            data.shader = ShaderConfig.Default;

            retroView = new GLRetroView(this, data);

            FrameLayout frame = new FrameLayout(this);
            frame.setBackgroundColor(0xFF000000);

            FrameLayout.LayoutParams params =
                    new FrameLayout.LayoutParams(
                            FrameLayout.LayoutParams.MATCH_PARENT,
                            FrameLayout.LayoutParams.MATCH_PARENT,
                            Gravity.CENTER
                    );

            frame.addView(retroView, params);

            setContentView(frame);

            getLifecycle().addObserver(retroView);

        } catch (Exception e) {
            Toast.makeText(this,
                    "Erro ao iniciar PS1: " + e.getMessage(),
                    Toast.LENGTH_LONG).show();

            finish();
        }
    }
}
