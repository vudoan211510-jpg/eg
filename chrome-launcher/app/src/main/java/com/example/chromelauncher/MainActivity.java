package com.example.chromelauncher;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Intent intent = getPackageManager().getLaunchIntentForPackage("com.android.chrome");
        if (intent == null) {
            // Chrome chưa cài: mở bằng trình duyệt mặc định
            intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"));
        }
        startActivity(intent);
        finish();
    }
}
