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

        btnShort.setOnClickListener(v -> abrirLink("https://youtube.com/shorts/j5_OG0iJcBA"));

        // Botón Shorts
        Button btnShortsAll = new Button(this);
        btnShortsAll.setText("VER TODOS MIS SHORTS");
        btnShortsAll.setTextColor(Color.WHITE);
        btnShortsAll.setBackgroundColor(Color.RED);
        btnShortsAll.setPadding(0, 30, 0, 30);

        btnShortsAll.setOnClickListener(v -> abrirLink("https://youtube.com/@santijuegayaprendeoficialyt/shorts"));

        // Botón video largo más popular        Button btnPop = new Button(this);
        btnPop.setText("VIDEO MÁS POPULAR");
        btnPop.setTextColor(Color.WHITE);
        btnPop.setBackgroundColor(Color.RED);
        btnPop.setPadding(0, 30, 0, 30);
        btnPop.setOnClickListener(v -> abrirLink("https://youtu.be/1kaorzgkY_A"));

        // Botón canal de YouTube
        Button btnYT = new Button(this);
        btnYT.setText("IR A MI CANAL DE YOUTUBE");
        btnYT.setTextColor(Color.WHITE);
        btnYT.setBackgroundColor(Color.RED);
        btnYT.setPadding(0, 30, 0, 30);
        btnYT.setOnClickListener(v Clubs,5, 40,
