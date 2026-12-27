package de.aurelio.pokemonabenteuer;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/**
 * AuriMon final shutdown release (2.0.1).
 * No WebView, game code, assets, save files, or network feature is ever loaded.
 * Android itself must confirm uninstallation; applications cannot uninstall
 * themselves or other installed copies without user/device-admin consent.
 */
public final class MainActivity extends Activity {
    private static final int BACKGROUND = Color.rgb(9, 25, 39);
    private static final int TEXT = Color.rgb(236, 243, 244);
    private static final int MUTED = Color.rgb(173, 191, 196);
    private static final int GOLD = Color.rgb(245, 200, 125);

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BACKGROUND);

        LinearLayout outer = new LinearLayout(this);
        outer.setOrientation(LinearLayout.VERTICAL);
        outer.setGravity(Gravity.CENTER);
        outer.setPadding(dp(24), dp(28), dp(24), dp(28));

        TextView title = text("AuriMon", 36, GOLD, true);
        title.setGravity(Gravity.CENTER);
        outer.addView(title);

        TextView heading = text("Dieses Spiel wurde dauerhaft eingestellt.", 23, TEXT, true);
        heading.setGravity(Gravity.CENTER);
        heading.setPadding(0, dp(18), 0, 0);
        outer.addView(heading);

        TextView message = text(
            "AuriMon ist beendet. Die Spielwelt und alle Spielfunktionen stehen nicht mehr zur Verfügung.\n\n"
          + "Vielen Dank für deine Zeit, deine Abenteuer und die gemeinsamen Erinnerungen. ❤️\n\n"
          + "Du kannst die App jetzt von deinem Gerät entfernen.", 16, MUTED, false);
        message.setGravity(Gravity.CENTER);
        message.setMaxWidth(dp(620));
        message.setPadding(0, dp(12), 0, dp(22));
        outer.addView(message);

        Button uninstall = new Button(this);
        uninstall.setText("App deinstallieren");
        uninstall.setAllCaps(false);
        uninstall.setTextSize(15);
        uninstall.setTextColor(BACKGROUND);
        GradientDrawable button = new GradientDrawable();
        button.setColor(GOLD);
        button.setCornerRadius(dp(14));
        uninstall.setBackground(button);
        uninstall.setPadding(dp(22), dp(8), dp(22), dp(8));
        uninstall.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DELETE);
            intent.setData(Uri.parse("package:" + getPackageName()));
            try {
                startActivity(intent);
            } catch (Exception ex) {
                uninstall.setEnabled(false);
                uninstall.setText("Bitte in Android-Einstellungen deinstallieren");
            }
        });
        LinearLayout.LayoutParams buttons = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT);
        buttons.gravity = Gravity.CENTER;
        outer.addView(uninstall, buttons);

        TextView footer = text("AuriMon · Abschaltversion 2.0.1", 11, MUTED, false);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, dp(22), 0, 0);
        outer.addView(footer);

        scroll.addView(outer);
        setContentView(scroll);
    }

    private TextView text(String content, float size, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(content);
        view.setTextColor(color);
        view.setTextSize(size);
        if (bold) view.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return view;
    }

    // Legacy updater bridge compatibility; intentionally never launches the game.
    public void requestMandatoryCheck() { }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
