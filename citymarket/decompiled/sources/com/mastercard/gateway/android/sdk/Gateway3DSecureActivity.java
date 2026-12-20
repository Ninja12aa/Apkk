package com.mastercard.gateway.android.sdk;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.widget.Toolbar;

/* loaded from: classes3.dex */
public class Gateway3DSecureActivity extends androidx.appcompat.app.d {

    /* renamed from: o, reason: collision with root package name */
    Toolbar f22741o;

    /* renamed from: p, reason: collision with root package name */
    WebView f22742p;

    class a extends WebViewClient {
        a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Gateway3DSecureActivity.this.p0(Uri.parse(str));
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(View view) {
        onBackPressed();
    }

    void X() {
        String h02 = h0();
        if (h02 == null) {
            onBackPressed();
            return;
        }
        o0(h02);
        String g02 = g0();
        String i02 = i0();
        if (i02 != null) {
            g02 = i02;
        }
        n0(g02);
    }

    WebViewClient c0() {
        return new a();
    }

    void d0(String str) {
        e0(str, new Intent());
    }

    void e0(String str, Intent intent) {
        intent.putExtra("com.mastercard.gateway.android.ACS_RESULT", str);
        setResult(-1, intent);
        finish();
    }

    String f0(Uri uri) {
        String str = null;
        for (String str2 : uri.getQueryParameterNames()) {
            if ("acsResult".equalsIgnoreCase(str2)) {
                str = uri.getQueryParameter(str2);
            }
        }
        return str;
    }

    String g0() {
        return getString(o.f22762a);
    }

    String h0() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            return extras.getString("com.mastercard.gateway.android.HTML");
        }
        return null;
    }

    String i0() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            return extras.getString("com.mastercard.gateway.android.TITLE");
        }
        return null;
    }

    void j0(Uri uri) {
        k0(uri, new Intent("android.intent.action.SENDTO"));
    }

    void k0(Uri uri, Intent intent) {
        intent.setFlags(268435456);
        intent.setData(uri);
        startActivity(intent);
    }

    void m0(Uri uri) {
        this.f22742p.loadUrl(uri.toString());
    }

    void n0(String str) {
        this.f22741o.setTitle(str);
    }

    void o0(String str) {
        this.f22742p.loadData(Base64.encodeToString(str.getBytes(), 3), "text/html", "base64");
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(n.f22761a);
        Toolbar toolbar = (Toolbar) findViewById(m.f22759a);
        this.f22741o = toolbar;
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.mastercard.gateway.android.sdk.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Gateway3DSecureActivity.this.l0(view);
            }
        });
        WebView webView = (WebView) findViewById(m.f22760b);
        this.f22742p = webView;
        webView.setWebChromeClient(new WebChromeClient());
        this.f22742p.getSettings().setDomStorageEnabled(true);
        this.f22742p.getSettings().setJavaScriptEnabled(true);
        this.f22742p.setWebViewClient(c0());
        X();
    }

    void p0(Uri uri) {
        String scheme = uri.getScheme();
        if ("gatewaysdk".equalsIgnoreCase(scheme)) {
            d0(f0(uri));
        } else if ("mailto".equalsIgnoreCase(scheme)) {
            j0(uri);
        } else {
            m0(uri);
        }
    }
}
