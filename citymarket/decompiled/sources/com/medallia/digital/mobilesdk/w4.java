package com.medallia.digital.mobilesdk;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.medallia.digital.mobilesdk.Broadcasts;
import java.util.ArrayList;

/* loaded from: classes3.dex */
class w4 extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    private final h2 f24718a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f24719b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList<String> f24720c;

    w4(h2 h2Var, boolean z10, ArrayList<String> arrayList) {
        this.f24718a = h2Var;
        this.f24719b = z10;
        this.f24720c = arrayList;
    }

    private WebResourceResponse a(String str) {
        z3.b("Url was blocked from WebView = " + str);
        return new WebResourceResponse("text/plain", "UTF-8", null);
    }

    private void b(String str) {
        Broadcasts.d.a(Broadcasts.d.a.formBlockedUrl, this.f24718a.getFormId(), this.f24718a.getFormType(), str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        z3.b("Form showed onPageFinished");
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return (webResourceRequest == null || webResourceRequest.getUrl() == null || !o2.a(webResourceRequest.getUrl().toString(), this.f24719b, this.f24720c, this.f24718a.getFormId(), this.f24718a.getFormType())) ? super.shouldInterceptRequest(webView, webResourceRequest) : a(webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
        if (o2.a(webResourceRequest.getUrl().toString(), this.f24719b, this.f24720c, this.f24718a.getFormId(), this.f24718a.getFormType())) {
            b(webResourceRequest.getUrl().toString());
            return true;
        }
        a(webView.getContext(), webResourceRequest.getUrl().toString());
        return true;
    }

    private void a(Context context, String str) {
        if (str != null) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                intent.setFlags(268435456);
                context.startActivity(intent);
            } catch (Exception e10) {
                z3.c(e10.getMessage());
            }
        }
    }
}
