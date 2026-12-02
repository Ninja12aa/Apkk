package com.freshchat.consumer.sdk.activity;

import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.util.DeepLinkUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class bi extends WebViewClient {
    final /* synthetic */ BotFaqDetailsActivity jk;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bi(BotFaqDetailsActivity botFaqDetailsActivity) {
        this.jk = botFaqDetailsActivity;
    }

    private String t() {
        return "javascript:(function(){ document.body.style.paddingBottom = '" + ((int) this.jk.getResources().getDimension(R.dimen.freshchat_faq_content_padding_bottom)) + "px'})();";
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        c cVar;
        super.onPageFinished(webView, str);
        cVar = this.jk.pH;
        cVar.postDelayed(new bj(this), 500L);
        webView.loadUrl(t());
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
                com.freshchat.consumer.sdk.b.i.a(this.jk, com.freshchat.consumer.sdk.b.c.LINKED_CONTENT_NOT_FOUND);
                return false;
            }
            if (DeepLinkUtils.c(uri) || DeepLinkUtils.d(uri)) {
                DeepLinkUtils.b(this.jk.getContext(), uri, null);
                return true;
            }
            if (DeepLinkUtils.b(uri.toString())) {
                return false;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("LAUNCHED_FROM_FAQ", true);
            return DeepLinkUtils.c(this.jk.getContext(), uri, bundle);
        }
        uri = null;
        if (uri != null) {
        }
    }
}
