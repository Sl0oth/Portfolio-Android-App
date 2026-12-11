package com.example.portfolio;

import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CreditsActivity extends AppCompatActivity {
    Button backBTN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_credits);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        backBTN = findViewById(R.id.backBTN);
        backBTN.setOnClickListener(v -> finish());

        // Each link opens the website inside the app.
        setLink(R.id.siteLink, "https://olivermhead.com");
        setLink(R.id.photoLink, "https://commons.wikimedia.org/wiki/File:First_robotics_competition.jpg");
        setLink(R.id.interLink, "https://fonts.google.com/specimen/Inter");
        setLink(R.id.groteskLink, "https://fonts.google.com/specimen/Space+Grotesk");
        setLink(R.id.iconsLink, "https://fonts.google.com/icons");
        setLink(R.id.navLink, "https://developer.android.com/guide/navigation");
        setLink(R.id.shapeLink, "https://developer.android.com/develop/ui/views/graphics/drawables");
        setLink(R.id.prefsLink, "https://developer.android.com/training/data-storage/shared-preferences");
        setLink(R.id.webLink, "https://developer.android.com/develop/ui/views/layout/webapps/webview");
    }

    // Underline the link and open it in WebViewActivity when tapped.
    public void setLink(int id, String url) {
        TextView link = findViewById(id);
        link.setPaintFlags(link.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);
        link.setOnClickListener(v -> {
            Intent intent = new Intent(this, WebViewActivity.class);
            intent.putExtra("url", url);
            startActivity(intent);
        });
    }
}
