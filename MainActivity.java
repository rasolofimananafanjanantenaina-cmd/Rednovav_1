package com.rednova.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.text.InputType;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MainActivity extends Activity {
    private final int BG = Color.rgb(12,12,15);
    private final int RED = Color.rgb(230,25,45);
    private TextView status;
    private EditText token;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 36, 24, 24);
        root.setBackgroundColor(BG);

        TextView logo = new TextView(this);
        logo.setText("REDNOVA");
        logo.setTextColor(RED);
        logo.setTextSize(32);
        logo.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        logo.setGravity(Gravity.CENTER);
        root.addView(logo, new LinearLayout.LayoutParams(-1, -2));

        TextView subtitle = new TextView(this);
        subtitle.setText("NEXT-GEN TASK COMPANION");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 4, 0, 28);
        root.addView(subtitle);

        TextView heading = new TextView(this);
        heading.setText("Connexion PR.Social");
        heading.setTextColor(Color.WHITE);
        heading.setTextSize(20);
        heading.setTypeface(null, Typeface.BOLD);
        root.addView(heading);

        token = new EditText(this);
        token.setSingleLine(true);
        token.setHint("Clé API (ne la partage jamais)");
        token.setHintTextColor(Color.GRAY);
        token.setTextColor(Color.WHITE);
        token.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        token.setPadding(16, 12, 16, 12);
        token.setBackgroundTintList(android.content.res.ColorStateList.valueOf(RED));
        root.addView(token, new LinearLayout.LayoutParams(-1, -2));

        Button check = new Button(this);
        check.setText("TESTER LA CONNEXION");
        check.setTextColor(Color.WHITE);
        check.setBackgroundTintList(android.content.res.ColorStateList.valueOf(RED));
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1, -2);
        bp.topMargin = 18;
        root.addView(check, bp);

        status = new TextView(this);
        status.setText("État : non connecté");
        status.setTextColor(Color.LTGRAY);
        status.setTextSize(15);
        status.setPadding(0, 22, 0, 12);
        root.addView(status);

        TextView note = new TextView(this);
        note.setText("Version de démarrage : test de l'endpoint Services uniquement. La récupération et l'exécution des tâches seront ajoutées après validation du contrat API officiel. Les actions sur les réseaux restent manuelles.");
        note.setTextColor(Color.LTGRAY);
        note.setTextSize(13);
        root.addView(note);

        check.setOnClickListener(v -> testApi());
        setContentView(root);
    }

    private void testApi() {
        String key = token.getText().toString().trim();
        if (key.isEmpty()) {
            status.setText("État : entre une clé API valide.");
            return;
        }
        status.setText("État : connexion en cours…");
        new Thread(() -> {
            HttpURLConnection conn = null;
            try {
                String url = "https://api.pr.social/api/v1/services?api_token=" +
                    URLEncoder.encode(key, "UTF-8");
                conn = (HttpURLConnection) new URL(url).openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(12000);
                conn.setReadTimeout(12000);
                int code = conn.getResponseCode();
                BufferedReader reader = new BufferedReader(new InputStreamReader(
                    code >= 200 && code < 400 ? conn.getInputStream() : conn.getErrorStream()));
                StringBuilder body = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) body.append(line).append('\n');
                reader.close();
                final String result = "Réponse HTTP " + code + "\n" +
                    body.toString().substring(0, Math.min(body.length(), 1200));
                runOnUiThread(() -> status.setText(result));
            } catch (Exception e) {
                runOnUiThread(() -> status.setText("Échec de connexion : " + e.getMessage()));
            } finally {
                if (conn != null) conn.disconnect();
            }
        }).start();
    }
}
