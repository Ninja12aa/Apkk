package com.medallia.digital.mobilesdk;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.q2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2591q2 extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O0 f25252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f25253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<String> f25254c;

    public C2591q2(O0 o10, boolean z10, ArrayList<String> arrayList) {
        this.f25252a = o10;
        this.f25253b = z10;
        this.f25254c = arrayList;
    }

    private WebResourceResponse a(String str) {
        J1.b(B.l.k("Url was blocked from WebView = ", str));
        return new WebResourceResponse("text/plain", "UTF-8", null);
    }

    private void a(Context context, String str) {
        if (str != null) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                intent.setFlags(268435456);
                intent.addCategory("android.intent.category.BROWSABLE");
                context.startActivity(intent);
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }
    }

    private void b(String str) {
        Broadcasts.e.a(Broadcasts.e.a.formBlockedUrl, this.f25252a.getFormId(), this.f25252a.getFormType(), str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        J1.b("Form showed onPageFinished");
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return (webResourceRequest == null || webResourceRequest.getUrl() == null || !W0.a(webResourceRequest.getUrl().toString(), this.f25253b, this.f25254c, this.f25252a.getFormId(), this.f25252a.getFormType())) ? super.shouldInterceptRequest(webView, webResourceRequest) : a(webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
        if (W0.a(webResourceRequest.getUrl().toString(), this.f25253b, this.f25254c, this.f25252a.getFormId(), this.f25252a.getFormType())) {
            b(webResourceRequest.getUrl().toString());
            return true;
        }
        a(webView.getContext(), webResourceRequest.getUrl().toString());
        return true;
    }
}
