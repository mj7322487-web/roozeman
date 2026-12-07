package ir.roozeman.planner;
import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(Color.rgb(8,14,25));getWindow().setNavigationBarColor(Color.rgb(8,14,25));getWindow().getDecorView().setSystemUiVisibility(0);WebView w=new WebView(this);w.setBackgroundColor(Color.rgb(8,14,25));w.setOverScrollMode(View.OVER_SCROLL_NEVER);w.setWebChromeClient(new WebChromeClient());WebSettings s=w.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setBlockNetworkLoads(true);setContentView(w);w.loadUrl("file:///android_asset/index.html");}
}
