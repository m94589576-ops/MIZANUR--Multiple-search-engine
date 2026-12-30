package com.mizanur.nexus;

import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.view.KeyEvent;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private WebView webView;
    private EditText searchBar;
    private Spinner searchEngineSpinner;
    private Button searchButton;

    private final String[] engines = {
        "Google",
        "Bing",
        "Firefox Search",
        "DuckDuckGo",
        "Brave",
        "Yahoo",
        "Ecosia",
        "Startpage",
        "Yandex"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        searchBar = findViewById(R.id.searchBar);
        searchEngineSpinner = findViewById(R.id.searchEngineSpinner);
        searchButton = findViewById(R.id.searchButton);

        webView = new WebView(this);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(new WebChromeClient());

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            engines
        );

        searchEngineSpinner.setAdapter(adapter);

        searchButton.setOnClickListener(v -> performSearch());

        searchBar.setOnEditorActionListener((v, actionId, event) -> {
            performSearch();
            return true;
        });
    }

    private void performSearch() {
        String query = searchBar.getText().toString().trim();

        if (query.isEmpty()) return;

        String url;

        if (query.startsWith("http://") ||
            query.startsWith("https://")) {
            url = query;
        } else if (query.matches(
            "^[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}(/.*)?$")) {
            url = "https://" + query;
        } else {
            String encoded = android.net.Uri.encode(query);
            int selected = searchEngineSpinner.getSelectedItemPosition();

            switch (selected) {
                case 1:
                    url = "https://www.bing.com/search?q=" + encoded;
                    break;
                case 2:
                    url = "https://www.google.com/search?q=" + encoded;
                    break;
                case 3:
                    url = "https://duckduckgo.com/?q=" + encoded;
                    break;
                case 4:
                    url = "https://search.brave.com/search?q=" + encoded;
                    break;
                case 5:
                    url = "https://search.yahoo.com/search?p=" + encoded;
                    break;
                case 6:
                    url = "https://www.ecosia.org/search?q=" + encoded;
                    break;
                case 7:
                    url = "https://www.startpage.com/sp/search?query=" + encoded;
                    break;
                case 8:
                    url = "https://yandex.com/search/?text=" + encoded;
                    break;
                default:
                    url = "https://www.google.com/search?q=" + encoded;
                    break;
            }
        }

        webView.loadUrl(url);
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
