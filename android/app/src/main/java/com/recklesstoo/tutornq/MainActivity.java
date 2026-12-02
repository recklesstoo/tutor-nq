package com.recklesstoo.tutornq;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

// Abre la app publicada dentro de una ventana nativa: siempre ves la versión nueva y los datos actualizados.
public class MainActivity extends Activity {
    private static final String APP_URL = "https://recklesstoo.github.io/tutor-nq/";
    private static final String ORIGIN = "https://recklesstoo.github.io";
    private WebView web;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        web = new WebView(this);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setCacheMode(WebSettings.LOAD_DEFAULT);
        // Vista de celular real: respeta el viewport de la página y no reduce todo a escala de escritorio.
        s.setUseWideViewPort(true);
        s.setLoadWithOverviewMode(true);
        s.setSupportZoom(false);
        s.setBuiltInZoomControls(false);
        s.setDisplayZoomControls(false);
        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String url = request.getUrl().toString();
                // Lo que no es de la app (por ejemplo, la página de claves de OpenRouter) se abre fuera.
                if (url.startsWith(ORIGIN)) return false;
                startActivity(new android.content.Intent(android.content.Intent.ACTION_VIEW, request.getUrl()));
                return true;
            }
        });
        setContentView(web);
        web.loadUrl(APP_URL);
    }

    @Override
    public void onBackPressed() {
        if (web.canGoBack()) web.goBack(); else super.onBackPressed();
    }
}
