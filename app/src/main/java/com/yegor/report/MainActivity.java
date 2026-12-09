package com.yegor.report;

import android.app.*;
import android.os.*;
import android.content.*;
import android.graphics.Color;
import android.view.*;
import android.widget.*;

public class MainActivity extends Activity {
    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(25,25,25,25);
        root.setBackgroundColor(Color.rgb(25,25,35));

        TextView title = new TextView(this);
        title.setText("ROBLOX REPORT");
        title.setTextColor(Color.WHITE);
        title.setTextSize(24);
        root.addView(title);

        EditText nick = new EditText(this);
        nick.setHint("Ник игрока");
        nick.setSingleLine(true);
        root.addView(nick);

        Spinner reasons = new Spinner(this);
        String[] items = {
            "Читерство", "Оскорбления",
            "Спам", "Обман", "Другое"
        };
        reasons.setAdapter(new ArrayAdapter<String>(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            items
        ));
        root.addView(reasons);

        EditText description = new EditText(this);
        description.setHint("Описание нарушения");
        root.addView(description);

        Button report = new Button(this);
        report.setText("ОТКРЫТЬ ЖАЛОБУ ROBLOX");
        root.addView(report);

        report.setOnClickListener(v -> {
            String player = nick.getText().toString().trim();

            if (player.isEmpty()) {
                Toast.makeText(this, "Введи ник игрока",
                    Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(
                Intent.ACTION_VIEW,
                android.net.Uri.parse(
                    "https://www.roblox.com/report-abuse"
                )
            );
            startActivity(intent);
        });

        setContentView(root);
    }
              }
