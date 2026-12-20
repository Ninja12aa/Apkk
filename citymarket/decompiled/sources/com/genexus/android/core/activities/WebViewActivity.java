package com.genexus.android.core.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.common.net.HttpHeaders;
import y3.t1;

/* loaded from: classes.dex */
public class WebViewActivity extends y {

    /* renamed from: r, reason: collision with root package name */
    private String f6564r = null;

    /* renamed from: s, reason: collision with root package name */
    private String f6565s = null;

    /* renamed from: t, reason: collision with root package name */
    private boolean f6566t = false;

    /* renamed from: u, reason: collision with root package name */
    private boolean f6567u = false;

    /* renamed from: v, reason: collision with root package name */
    private WebView f6568v = null;

    private class b extends WebChromeClient {
        private b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i10) {
            c4.a.f(WebViewActivity.this, i10 * 100);
        }
    }

    private class c extends WebViewClient {
        private c() {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            super.onReceivedError(webView, i10, str, str2);
            u3.g0.f34465j.i("errorCode " + i10, " description " + str + " failingUrl " + str2);
            if (WebViewActivity.this.f6567u) {
                x3.r b10 = x3.r.b(u3.g0.f34473r.n(i2.w.f29207z, str));
                Intent intent = new Intent();
                intent.putExtra("com.artech.android.gam.AuthBrowserHelper.EXTERNAL_LOGIN_RESULT", b10);
                WebViewActivity.this.setResult(-1, intent);
                WebViewActivity.this.finish();
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str != null) {
                if (str.endsWith(".pdf") || str.endsWith(".apk")) {
                    WebViewActivity.this.f0(str);
                } else {
                    if (str.startsWith("gxgam://")) {
                        com.genexus.android.gam.a.a(WebViewActivity.this, Uri.parse(str));
                        return true;
                    }
                    if (t1.w(WebViewActivity.this, str)) {
                        return true;
                    }
                    webView.loadUrl(str);
                }
            }
            return true;
        }
    }

    private void e0() {
        f0(this.f6564r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        d0.u(intent);
        startActivity(intent);
    }

    private void g0() {
        if (u3.g0.f34456a.get().b()) {
            this.f6568v.getSettings().setJavaScriptEnabled(true);
            this.f6568v.getSettings().setDomStorageEnabled(true);
        }
        if (u3.g0.f34456a.get().c()) {
            return;
        }
        this.f6568v.getSettings().setAllowFileAccess(false);
        this.f6568v.getSettings().setAllowContentAccess(false);
    }

    @Override // com.genexus.android.core.activities.y, androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        ActivityHelper.E(this);
        super.onCreate(bundle);
        ActivityHelper.N(this, false);
        Intent intent = getIntent();
        this.f6564r = intent.getStringExtra(HttpHeaders.LINK);
        this.f6565s = intent.getStringExtra("Html");
        this.f6566t = intent.getBooleanExtra("ShareSession", false);
        this.f6567u = intent.getBooleanExtra("com.artech.android.gam.AuthBrowserHelper.IS_EXTERNAL_LOGIN", false);
        WebView webView = new WebView(this);
        this.f6568v = webView;
        setContentView(webView);
        g0();
        this.f6568v.getSettings().setBuiltInZoomControls(true);
        this.f6568v.setWebViewClient(new c());
        this.f6568v.setWebChromeClient(new b());
        String str = this.f6564r;
        if (str != null && (str.endsWith(".pdf") || this.f6564r.endsWith(".apk") || this.f6564r.contains("www.youtube.com"))) {
            e0();
            finish();
            return;
        }
        String str2 = this.f6564r;
        if (str2 != null) {
            if (!str2.startsWith("http://") && !this.f6564r.startsWith("https://")) {
                this.f6564r = "http://" + this.f6564r;
            }
            if (this.f6566t) {
                n5.p.f(new n4.a(this.f6568v, this.f6564r, true, new c()));
            } else {
                this.f6568v.loadUrl(this.f6564r);
            }
        } else {
            String str3 = this.f6565s;
            if (str3 != null) {
                this.f6568v.loadDataWithBaseURL(null, str3, "text/html", "utf-8", "about:blank");
            }
        }
        setTitle("");
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(i2.v.f29157a, menu);
        return true;
    }

    @Override // androidx.appcompat.app.d, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        WebView webView = this.f6568v;
        if (webView == null || i10 != 4 || !webView.canGoBack()) {
            return super.onKeyDown(i10, keyEvent);
        }
        this.f6568v.goBack();
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != i2.t.f29127w0) {
            return false;
        }
        if (this.f6564r == null) {
            return true;
        }
        e0();
        return true;
    }
}
