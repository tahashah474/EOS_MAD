package com.example.campuslostfound;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.ProgressBar;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

public class WebViewActivity extends AppCompatActivity {

    WebView webViewPortal;
    ProgressBar progressBarWeb;
    Button btnRefreshWeb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web_view);

        getWindow().setStatusBarColor(Color.rgb(23, 77, 54));
        getWindow().setNavigationBarColor(Color.rgb(255, 249, 233));

        webViewPortal = findViewById(R.id.webViewPortal);
        progressBarWeb = findViewById(R.id.progressBarWeb);
        btnRefreshWeb = findViewById(R.id.btnRefreshWeb);

        WebSettings webSettings = webViewPortal.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);

        webViewPortal.setWebViewClient(new WebViewClient());

        webViewPortal.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                if (newProgress == 100) {
                    progressBarWeb.setVisibility(View.GONE);
                } else {
                    progressBarWeb.setVisibility(View.VISIBLE);
                    progressBarWeb.setProgress(newProgress);
                }
            }
        });

        // Load PMAS-Arid Agriculture University official website
        webViewPortal.loadUrl("https://www.uaar.edu.pk");

        btnRefreshWeb.setOnClickListener(v -> webViewPortal.reload());

        // Modern OnBackPressedDispatcher
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (webViewPortal.canGoBack()) {
                    webViewPortal.goBack();
                } else {
                    finish();
                }
            }
        });
    }
}
