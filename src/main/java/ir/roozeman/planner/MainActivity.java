package ir.roozeman.planner;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebChromeClient;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle b){super.onCreate(b);WebView w=new WebView(this);w.setWebChromeClient(new WebChromeClient());w.getSettings().setJavaScriptEnabled(true);w.getSettings().setDomStorageEnabled(true);w.getSettings().setBlockNetworkLoads(true);setContentView(w);w.loadUrl("file:///android_asset/index.html");}
}
