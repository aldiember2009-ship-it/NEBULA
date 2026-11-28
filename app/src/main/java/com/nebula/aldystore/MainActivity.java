package com.nebula.aldystore;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.widget.TextView;
import android.widget.LinearLayout;
import android.view.Gravity;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(10, 10, 25));

        TextView title = new TextView(this);
        title.setText("NEBULA");
        title.setTextSize(36);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);

        TextView developer = new TextView(this);
        developer.setText("DEVELOPER: ALDYSTORE");
        developer.setTextSize(14);
        developer.setTextColor(Color.CYAN);
        developer.setGravity(Gravity.CENTER);

        layout.addView(title);
        layout.addView(developer);

        setContentView(layout);
    }
}
