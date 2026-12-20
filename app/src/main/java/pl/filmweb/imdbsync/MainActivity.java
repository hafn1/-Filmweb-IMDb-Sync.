package pl.filmweb.imdbsync;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.widget.*;

public class MainActivity extends Activity {

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 60, 32, 32);
        layout.setBackgroundColor(Color.rgb(20, 20, 25));

        TextView title = new TextView(this);
        title.setText("Filmweb - IMDb Sync");
        title.setTextSize(28);
        title.setTextColor(Color.YELLOW);
        layout.addView(title);

        TextView info = new TextView(this);
        info.setText("Zarządzanie ocenami filmów i seriali");
        info.setTextColor(Color.WHITE);
        info.setTextSize(16);
        info.setPadding(0, 20, 0, 30);
        layout.addView(info);

        addButton(layout, "Otwórz Filmweb",
            "https://www.filmweb.pl/");

        addButton(layout, "Otwórz IMDb",
            "https://www.imdb.com/");

        TextView status = new TextView(this);
        status.setText("Moduł synchronizacji: niedostępny");
        status.setTextColor(Color.WHITE);
        status.setPadding(0, 30, 0, 0);
        layout.addView(status);

        setContentView(layout);
    }

    private void addButton(LinearLayout layout,
                           String label, String url) {
        Button button = new Button(this);
        button.setText(label);
        button.setOnClickListener(v -> {
            Intent intent = new Intent(
                Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        });
        layout.addView(button);
    }
}
