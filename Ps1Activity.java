
package com.classicred.multi;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.FrameLayout;
import android.widget.Toast;

import com.swordfish.libretrodroid.GLRetroView;
import com.swordfish.libretrodroid.GLRetroViewData;
import com.swordfish.libretrodroid.ShaderConfig;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

public class Ps1Activity extends Activity {

    private GLRetroView retroView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        String gamePath = getIntent().getStringExtra("GAME_PATH");

        if (gamePath == null) {
            Toast.makeText(this,
                    "Nenhum jogo selecionado.",
                    Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        try {
            File core = new File(
                    getApplicationInfo().nativeLibraryDir,
                    "libpcsx_rearmed_libretro_android.so"
            );

            if (!core.exists()) {
                throw new Exception("Núcleo PS1 não encontrado.");
            }

            GLRetroViewData data = new GLRetroViewData(this);
            data.coreFilePath = core.getAbsolutePath();
            data.gameFilePath = gamePath;
            data.systemDirectory = getFilesDir().getAbsolutePath();
            data.savesDirectory = getFilesDir().getAbsolutePath();
            data.shader = ShaderConfig.Default;

            retroView = new GLRetroView(this, data);
            getLifecycle().addObserver(retroView);

            FrameLayout frame = new FrameLayout(this);
            frame.setBackgroundColor(Color.BLACK);

            frame.addView(retroView,
                    new FrameLayout.LayoutParams(
                            FrameLayout.LayoutParams.MATCH_PARENT,
                            FrameLayout.LayoutParams.MATCH_PARENT,
                            Gravity.CENTER
                    ));

            setContentView(frame);

        } catch (Exception e) {
            Toast.makeText(this,
                    "Erro ao abrir PS1: " + e.getMessage(),
                    Toast.LENGTH_LONG).show();
            finish();
        }
    }
}
