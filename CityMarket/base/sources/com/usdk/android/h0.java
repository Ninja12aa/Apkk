package com.usdk.android;

import android.net.Uri;
import android.util.Log;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.ByteArrayInputStream;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h0 extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v0 f26203a;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Uri f26204a;

        public a(Uri uri) {
            this.f26204a = uri;
        }

        @Override // java.lang.Runnable
        public final void run() {
            k0.a aVar = h0.this.f26203a.f26137c;
            c0.b bVar = new c0.b();
            Uri uri = this.f26204a;
            bVar.f26162a = uri.getQuery() != null ? uri.getQuery() : "";
            aVar.b(bVar);
        }
    }

    public h0(v0 v0Var) {
        this.f26203a = v0Var;
    }

    public static WebResourceResponse b(String str) {
        Log.d("k", "*************SKIPPED INTERCEPTED URL****************");
        Log.d("k", str);
        return new WebResourceResponse("text/html", "utf-8", new ByteArrayInputStream(new byte[0]));
    }

    public final void a(String str) {
        this.f26203a.getActivity().runOnUiThread(new a(Uri.parse(str)));
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        Log.d("k", "Skipped onLoadResource");
    }
}
