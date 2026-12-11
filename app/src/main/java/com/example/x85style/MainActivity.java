package com.example.x85style;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;

public class MainActivity extends Activity {
    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(android.graphics.Color.rgb(245, 247, 252));
        getWindow().setNavigationBarColor(android.graphics.Color.rgb(245, 247, 252));
        getWindow().getDecorView().setSystemUiVisibility(
            android.view.View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
            | android.view.View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
        );

        WebView web = new WebView(this);
        web.setBackgroundColor(android.graphics.Color.rgb(245, 247, 252));
        WebSettings settings = web.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        web.loadUrl("file:///android_asset/index.html");
        setContentView(web);
    }
}
