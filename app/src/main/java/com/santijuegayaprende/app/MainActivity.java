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
        layout.setPadding(60, 60, 60, 60);
        layout.setBackgroundColor(Color.parseColor("#121212"));

        TextView titulo = new TextView(this);
        titulo.setText("Santi Juega y Aprende!");
        titulo.setTextSize(26);
        titulo.setTextColor(Color.WHITE);
        titulo.setGravity(Gravity.CENTER);
        titulo.setPadding(0, 0, 0, 60);

        // Botón 1: Short más popular
        Button btnShort = new Button(this);
        btnShort.setText("Ver Short más popular");
        btnShort.setTextColor(Color.WHITE);
        btnShort.setBackgroundColor(Color.parseColor("#FF0000"));
        btnShort.setPadding(40, 30, 40, 30);
        btnShort.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                abrirLink("https://www.youtube.com/shorts/j5_OG0iJcBA");
            }
        });

        // Espacio entre botones
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 40);
        btnShort.setLayoutParams(params);

        // Botón 2: Canal de Kick
        Button btnKick = new Button(this);
        btnKick.setText("Ir a mi canal en Kick");
        btnKick.setTextColor(Color.BLACK);
        btnKick.setBackgroundColor(Color.parseColor("#53FC18"));
        btnKick.setPadding(40, 30, 40, 30);
        btnKick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                abrirLink("https://kick.com/santi-juega-y-aprende");
            }
        });
        btnKick.setLayoutParams(params);

        layout.addView(titulo);
        layout.addView(btnShort);
        layout.addView(btnKick);

        setContentView(layout);
    }

    private void abrirLink(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(url));
        startActivity(intent);
    }
}
