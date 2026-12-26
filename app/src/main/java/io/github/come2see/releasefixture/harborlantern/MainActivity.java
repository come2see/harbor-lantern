package io.github.come2see.releasefixture.harborlantern;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

/** A native 2D release fixture with no network, service, or runtime permission. Used for the US release regression flow. */
public final class MainActivity extends Activity {
    private int count;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        count = savedInstanceState == null ? 0 : savedInstanceState.getInt("count", 0);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        int pad = (int) (32 * getResources().getDisplayMetrics().density);
        root.setPadding(pad, pad, pad, pad);
        root.setBackgroundColor(0xFFF4F7FA);
        root.setFitsSystemWindows(true);

        TextView title = new TextView(this);
        title.setText(R.string.app_name);
        title.setTextColor(0xFF12647C);
        title.setTextSize(26);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView version = new TextView(this);
        version.setText(getString(R.string.version_label, BuildConfig.VERSION_NAME, BuildConfig.VERSION_CODE));
        version.setTextSize(18);
        version.setGravity(Gravity.CENTER);
        root.addView(version);

        TextView status = new TextView(this);
        status.setAccessibilityLiveRegion(android.view.View.ACCESSIBILITY_LIVE_REGION_POLITE);
        status.setTextSize(22);
        status.setGravity(Gravity.CENTER);
        status.setPadding(0, pad, 0, pad);
        status.setText(getString(R.string.count_label, count));
        root.addView(status);

        Button button = new Button(this);
        button.setText(getString(R.string.add_label, BuildConfig.COUNTER_STEP));
        button.setOnClickListener(v -> {
            count += BuildConfig.COUNTER_STEP;
            status.setText(getString(R.string.count_label, count));
        });
        root.addView(button);
        setContentView(root);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt("count", count);
        super.onSaveInstanceState(outState);
    }
}
