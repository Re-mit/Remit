package kr.gcmath.remit;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

public final class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Uri siteUrl = Uri.parse(getString(R.string.site_url));
        startActivity(new Intent(Intent.ACTION_VIEW, siteUrl));
        finish();
    }
}
