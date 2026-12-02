package io.flutter.plugins.urllauncher;

import M1.C0132d;
import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import d0.c;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p5.C1553g;
import p5.C1554h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class WebViewActivity extends Activity {

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ int f8353X = 0;

    /* renamed from: M, reason: collision with root package name */
    public WebView f8356M;

    /* renamed from: H, reason: collision with root package name */
    public final C0132d f8354H = new C0132d(this, 1);

    /* renamed from: L, reason: collision with root package name */
    public final C1553g f8355L = new WebViewClient();

    /* renamed from: Q, reason: collision with root package name */
    public final IntentFilter f8357Q = new IntentFilter("close action");

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Map<String, String> map;
        super.onCreate(bundle);
        WebView webView = new WebView(this);
        this.f8356M = webView;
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
        this.f8356M.loadUrl(stringExtra, map);
        this.f8356M.getSettings().setJavaScriptEnabled(booleanExtra);
        this.f8356M.getSettings().setDomStorageEnabled(booleanExtra2);
        this.f8356M.setWebViewClient(this.f8355L);
        this.f8356M.getSettings().setSupportMultipleWindows(true);
        this.f8356M.setWebChromeClient(new C1554h(this));
        c.c(this, this.f8354H, this.f8357Q);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.f8354H);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (i6 == 4 && this.f8356M.canGoBack()) {
            this.f8356M.goBack();
            return true;
        }
        return super.onKeyDown(i6, keyEvent);
    }
}
