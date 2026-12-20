package com.usdk.android;

import android.util.Log;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;

/* JADX INFO: renamed from: com.usdk.android.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2658e extends h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f26172b = h0.class.getSimpleName();

    /* JADX INFO: renamed from: com.usdk.android.e$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WebView f26173a;

        public a(C2658e c2658e, WebView webView) {
            this.f26173a = webView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f26173a.stopLoading();
        }
    }

    public C2658e(v0 v0Var) {
        super(v0Var);
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        String lowerCase = str.toLowerCase();
        if (lowerCase.startsWith("https://emv3ds/challenge")) {
            this.f26203a.getActivity().runOnUiThread(new a(this, webView));
            a(str);
            return h0.b(str);
        }
        if (lowerCase.startsWith("data:text/html") || lowerCase.startsWith("data:image/")) {
            return null;
        }
        return h0.b(str);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (str.toLowerCase().startsWith("https://emv3ds/challenge")) {
            a(str);
            return true;
        }
        String str2 = f26172b;
        Log.d(str2, "*************SKIPPED LOADING URL****************");
        Log.d(str2, str);
        return true;
    }
}
