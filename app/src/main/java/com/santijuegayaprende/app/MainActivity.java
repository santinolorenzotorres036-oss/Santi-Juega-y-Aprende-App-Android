package com.santijuegayaprende.app;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.BLACK);
        layout.setPadding(40, 40, 40, 40);

        // Título del canal visible arriba
        TextView titulo = new TextView(this);
        titulo.setText("SANTI JUEGA Y APRENDE OFICIAL");
        titulo.setTextColor(Color.WHITE);
        titulo.setTextSize(24);
        titulo.setGravity(Gravity.CENTER);
        titulo.setPadding(0, 0, 0, 40);
        layout.addView(titulo);

        // Botón Short más popular
        Button btnShort = new Button(this);
        btnShort.setText("VER SHORT MÁS POPULAR");
        btnShort.setTextColor(Color.WHITE);
        btnShort.setBackgroundColor(Color.RED);
        btnShort.setPadding(0, 30, 0, 30);
        btnShort.setOnClickListener(v -> abrirLink("https://youtube.com/shorts/j5_OG0iJcBA"));
        layout.addView(btnShort);

        // Botón Todos tus Shorts
        Button btnShortsAll = new Button(this);
        btnShortsAll.setText("VER TODOS MIS SHORTS");
        btnShortsAll.setTextColor(Color.WHITE);
        btnShortsAll.setBackgroundColor(Color.RED);
        btnShortsAll.setPadding(0, 30, 0, 30);
        btnShortsAll.setOnClickListener(v -> abrirLink("https://youtube.com/@santijuegayaprendeoficialyt/shorts"));
        layout.addView(btnShortsAll);

        // Botón Video largo más popular
        Button btnPop = new Button(this);
        btnPop.setText("VIDEO MÁS POPULAR");
        btnPop.setTextColor(Color.WHITE);
        btnPop.setBackgroundColor(Color.RED);
        btnPop.setPadding(0, 30, 0, 30);
        btnPop.setOnClickListener(v -> abrirLink("https://youtu.be/1kaorzgkY_A"));
        layout.addView(btnPop);

        // Botón canal de YouTube
        Button            btnYT.setText("IR A MI CANAL DE YOUTUBE");
        btnYT.setTextColor(Color.WHITE);
        btnYT.setBackgroundColor(Color.RED);
        btnYT.setPadding(0, 30, 0, 30);
        btnYT.setOnClickListener(v -> abrirLink("https://youtube.com/@SantiJuegayAprendeOficialYT"));
        layout.addView(btnYT);

        // Botón Copiar URL del canal
        Button btnCopy = new Button(this);
        btnCopy.setText("COPIAR URL DEL CANAL");
        btnCopy.setTextColor(Color.WHITE);
        btnCopy.setBackgroundColor(Color.DKGRAY);
        btnCopy.setPadding(0, 30, 0, 30);
        btnCopy.setOnClickListener(v -> {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("URL Canal", "https://youtube.com/@SantiJuegayAprendeOficialYT");
            clipboard.setPrimaryClip(clip);
            Toast.makeText(MainActivity.this, "URL copiada al portapapeles", Toast.LENGTH_SHORT).show();
        });
        layout.addView(btnCopy);

        // Botón canal de Kick
        Button btnKick = new Button(this);
        btnKick.setText("IR A MI CANAL EN KICK");
        btnKick.setTextColor(Color.BLACK);
        btnKick.setBackgroundColor(Color.parseColor("#00E701"));
        btnKick.setPadding(0, 30, 0, 30);
        btnKick.setOnClickListener(v -> abrirLink("https://kick.com/santi-juega-y-aprende"));
        layout.addView(btnKick);

        setContentView(layout);
    }

    private void abrirLink(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(url));
        startActivity(intent);
    }
}
