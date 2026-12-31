package br.com.colosso87.workflows;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebResourceRequest;
import android.webkit.WebViewClient;
import java.util.HashMap;
import java.util.Map;

/**
 * Casca nativa fina: abre o PWA servido pelo próprio n8n do usuário.
 * A chave de API fica no localStorage da WebView, só neste aparelho.
 */
public class MainActivity extends Activity {

    private static final String APP_URL =
            "https://everybody-dominoes-uninsured.ngrok-free.dev/webhook/app-workflows";

    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        webView = new WebView(this);
        setContentView(webView);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);

        // Pula a tela de aviso do ngrok gratuito em toda navegação.
        final Map<String, String> headers = new HashMap<>();
        headers.put("ngrok-skip-browser-warning", "1");
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                view.loadUrl(request.getUrl().toString(), headers);
                return true;
            }
        });
        if (savedInstanceState != null) {
            webView.restoreState(savedInstanceState);
        } else {
            webView.loadUrl(APP_URL, headers);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        webView.saveState(outState);
    }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
