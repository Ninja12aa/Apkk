package com.usdk.android;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;

/* JADX INFO: loaded from: classes3.dex */
public class v0 extends c0 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public WebView f26335y;

    public class a implements K.c {
        public a() {
        }

        @Override // com.usdk.android.K.c
        public final void a() {
            Log.d("com.usdk.android.z", "Code has not been received: Time out");
        }

        @Override // com.usdk.android.K.c
        public final void a(String str) {
            Log.d("com.usdk.android.z", "Code has been received");
            ((ThreeDsSdkWebView) v0.this.f26335y).a(str);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_three_ds_html, viewGroup, false);
        l(viewInflate);
        e();
        String str = this.f26135a.f26270K;
        this.f26335y = (WebView) viewInflate.findViewById(R.id.webview);
        Log.d("com.usdk.android.z", "Is used DefaultWebViewClient");
        this.f26335y.setWebViewClient(new n0(this));
        this.f26335y.loadDataWithBaseURL(null, str, "text/html", "utf-8", null);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        return viewInflate;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onDetach() {
        super.onDetach();
        K k10 = this.f26139e;
        if (k10 != null) {
            try {
                getContext().unregisterReceiver(k10);
            } catch (Exception unused) {
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onStop() {
        super.onStop();
        String str = this.f26135a.f26272M;
        if (str == null || this.f26136b.f26085n != MessageVersion.V2_1_0) {
            return;
        }
        this.f26335y.loadDataWithBaseURL(null, str, "text/html", "utf-8", null);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onViewCreated(@NonNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        K k10 = new K(new a());
        this.f26139e = k10;
        k10.a(getContext());
    }
}
