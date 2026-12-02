package com.freshchat.consumer.sdk.activity;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.util.DeepLinkUtils;
import java.io.InputStream;
import java.net.URLConnection;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class v extends WebViewClient {
    final /* synthetic */ ArticleDetailActivity F;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(ArticleDetailActivity articleDetailActivity) {
        this.F = articleDetailActivity;
    }

    private String t() {
        return "javascript:(function(){ document.body.style.paddingBottom = '" + ((int) this.F.getResources().getDimension(R.dimen.freshchat_faq_content_padding_bottom)) + "px'})();";
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        View view;
        View view2;
        c cVar;
        super.onPageFinished(webView, str);
        Context context = this.F.getContext();
        view = this.F.j;
        view2 = this.F.i;
        com.freshchat.consumer.sdk.b.i.a(context, view, view2);
        cVar = this.F.k;
        cVar.postDelayed(new w(this), 500L);
        webView.loadUrl(t());
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        int indexOf = str.indexOf("freshchat_assets");
        if (indexOf <= 0) {
            return null;
        }
        InputStream resourceAsStream = getClass().getResourceAsStream(str.substring(indexOf - 1, str.length()));
        String guessContentTypeFromName = URLConnection.guessContentTypeFromName(str);
        if (resourceAsStream != null) {
            return new WebResourceResponse(guessContentTypeFromName, "utf-8", resourceAsStream);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Uri uri;
        try {
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
        if (com.freshchat.consumer.sdk.j.as.a(str)) {
            uri = Uri.parse(str);
            if (uri != null) {
                com.freshchat.consumer.sdk.b.i.a(this.F, com.freshchat.consumer.sdk.b.c.LINKED_CONTENT_NOT_FOUND);
                return false;
            }
            if (DeepLinkUtils.c(uri) || DeepLinkUtils.d(uri)) {
                DeepLinkUtils.b(this.F.getContext(), uri, null);
                return true;
            }
            if (DeepLinkUtils.b(uri.toString())) {
                return false;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("LAUNCHED_FROM_FAQ", true);
            return DeepLinkUtils.c(this.F.getContext(), uri, bundle);
        }
        uri = null;
        if (uri != null) {
        }
    }
}
