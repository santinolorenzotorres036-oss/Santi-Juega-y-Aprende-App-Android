package com.example.santijuega;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebSettings;
    
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WebView webView = new WebView(this);
        setContentView(webView);

        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);

        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl("https://santinlorenzotorres036.github.io/Santi-Juega-y-Aprende-App-Android/");
    }
}
