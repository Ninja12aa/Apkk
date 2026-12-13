package io.flutter.plugins.urllauncher;

import J.d;
import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.WebView;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import q7.C1179g;
import q7.C1180h;
import v6.k;

/* loaded from: classes.dex */
public class WebViewActivity extends Activity {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f12875e = 0;

    /* renamed from: c, reason: collision with root package name */
    public WebView f12878c;

    /* renamed from: a, reason: collision with root package name */
    public final k f12876a = new k(this, 5);

    /* renamed from: b, reason: collision with root package name */
    public final C1179g f12877b = new C1179g();

    /* renamed from: d, reason: collision with root package name */
    public final IntentFilter f12879d = new IntentFilter("close action");

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Map<String, String> map;
        super.onCreate(bundle);
        WebView webView = new WebView(this);
        this.f12878c = webView;
        setContentView(webView);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("url");
        boolean booleanExtra = intent.getBooleanExtra("enableJavaScript", false);
        boolean booleanExtra2 = intent.getBooleanExtra("enableDomStorage", false);
        Bundle bundleExtra = intent.getBundleExtra("com.android.browser.headers");
        if (bundleExtra == null) {
            map = Collections.EMPTY_MAP;
        } else {
            HashMap hashMap = new HashMap();
            for (String str : bundleExtra.keySet()) {
                hashMap.put(str, bundleExtra.getString(str));
            }
            map = hashMap;
        }
        this.f12878c.loadUrl(stringExtra, map);
        this.f12878c.getSettings().setJavaScriptEnabled(booleanExtra);
        this.f12878c.getSettings().setDomStorageEnabled(booleanExtra2);
        this.f12878c.setWebViewClient(this.f12877b);
        this.f12878c.getSettings().setSupportMultipleWindows(true);
        this.f12878c.setWebChromeClient(new C1180h(this));
        d.d(this, this.f12876a, this.f12879d);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.f12876a);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i9, KeyEvent keyEvent) {
        if (i9 != 4 || !this.f12878c.canGoBack()) {
            return super.onKeyDown(i9, keyEvent);
        }
        this.f12878c.goBack();
        return true;
    }
}
