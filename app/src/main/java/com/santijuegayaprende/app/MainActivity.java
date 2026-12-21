package com.santijuegayaprende.app;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.BLACK);
        layout.setPadding(40, 40, 40, 40);

        TextView titulo = new TextView(this);
        titulo.setText("Santi Juega y Aprende!");
        titulo.setTextColor(Color.WHITE);
        titulo.setTextSize(24);
        titulo.setGravity(Gravity.CENTER);
        titulo.setPadding(0, 0, 0, 60);

        // Botón Short más popular
        Button btnShort = new Button(this);
        btnShort.setText("VER SHORT MÁS POPULAR");
        btnShort.setTextColor(Color.WHITE);
        btnShort.setBackgroundColor(Color.RED);
        btnShort.setPadding(0, 30, 0, 30);
        btnShort.setOnClickListener(v -> abrirlink("https://youtube.com/shorts/j5_OG0iJcBA"));

        // Botón Shorts
        Button btnShortsAll = new Button(this);
        btnShortsAll.setText("VER TODOS MIS SHORTS");
        btnShortsAll.setTextColor(Color.WHITE);—
