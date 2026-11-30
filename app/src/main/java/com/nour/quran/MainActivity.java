package com.nour.quran;
import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.WindowManager;
import android.webkit.*;
import java.io.*;
public class MainActivity extends Activity {
  WebView w;
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
    if (android.os.Build.VERSION.SDK_INT >= 23 && checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED)
      requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION}, 1);
    w = new WebView(this);
    WebSettings s = w.getSettings();
    s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true);
    s.setGeolocationEnabled(true); s.setMediaPlaybackRequiresUserGesture(false);
    w.setWebViewClient(new WebViewClient());
    w.setWebChromeClient(new WebChromeClient() {
      @Override public void onGeolocationPermissionsShowPrompt(String o, GeolocationPermissions.Callback c) { c.invoke(o, true, false); }
    });
    setContentView(w); w.requestFocus();
    try {
      InputStream i = getAssets().open("index.html");
      ByteArrayOutputStream o = new ByteArrayOutputStream();
      byte[] bf = new byte[8192]; int n;
      while ((n = i.read(bf)) > 0) o.write(bf, 0, n);
      w.loadDataWithBaseURL("https://noorquran.app/", o.toString("UTF-8"), "text/html", "UTF-8", null);
    } catch (IOException e) {}
  }
}
