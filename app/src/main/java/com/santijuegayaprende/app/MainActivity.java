package com.example.santijuega;

import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        WebView webView = new WebView(this);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewClient());
        setContentView(webView);

        // Reemplaza con tu URL de GitHub Pages
        webView.loadUrl("https://santinlorenzotorres036.github.io/Santi-Juega-y-Aprende-App-Android/");
    }
}
