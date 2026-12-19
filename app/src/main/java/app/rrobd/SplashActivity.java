package app.rrobd;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

/** Shows the Polegato Bros. Garage logo for 5 seconds at launch, then opens the dashboard. */
public class SplashActivity extends Activity {

    private static final long SPLASH_MS = 5000;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable openMain = () -> {
        startActivity(new Intent(this, MainActivity.class));
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        finish();
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(0xFF0D1013);

        ImageView logo = new ImageView(this);
        logo.setImageResource(R.drawable.splash_logo);
        logo.setAdjustViewBounds(true);
        logo.setScaleType(ImageView.ScaleType.FIT_CENTER);
        logo.setContentDescription("Polegato Bros. Garage");

        // Logo takes up to 80% of the shorter screen side, centred, in portrait or landscape.
        int w = getResources().getDisplayMetrics().widthPixels;
        int h = getResources().getDisplayMetrics().heightPixels;
        int size = (int) (Math.min(w, h) * 0.8f);
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(size, ViewGroup.LayoutParams.WRAP_CONTENT, Gravity.CENTER);
        root.addView(logo, lp);
        setContentView(root);

        logo.setAlpha(0f);
        logo.animate().alpha(1f).setDuration(700).start();

        handler.postDelayed(openMain, SPLASH_MS);
    }

    @Override
    protected void onDestroy() {
        // If the user backs out during the splash, don't open the dashboard behind their back.
        handler.removeCallbacks(openMain);
        super.onDestroy();
    }
}
