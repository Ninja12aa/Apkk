package com.usdk.android;

import android.annotation.TargetApi;
import android.util.Log;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 extends h0 {

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WebView f26246a;

        public a(n0 n0Var, WebView webView) {
            this.f26246a = webView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f26246a.stopLoading();
        }
    }

    public n0(v0 v0Var) {
        super(v0Var);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        String lowerCase = webResourceRequest.getUrl().toString().toLowerCase();
        if (lowerCase.startsWith("https://emv3ds/challenge")) {
            this.f26203a.getActivity().runOnUiThread(new a(this, webView));
            a(lowerCase);
            return h0.b(lowerCase);
        }
        if ("GET".equalsIgnoreCase(webResourceRequest.getMethod())) {
            return h0.b(lowerCase);
        }
        return null;
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String string = webResourceRequest.getUrl().toString();
        if (string.toLowerCase().startsWith("https://emv3ds/challenge")) {
            a(string);
            return true;
        }
        Log.d("q", "*************SKIPPED LOADING URL****************");
        Log.d("q", string);
        return true;
    }
}
