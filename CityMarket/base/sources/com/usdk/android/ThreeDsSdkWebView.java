package com.usdk.android;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebSettings;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
final class ThreeDsSdkWebView extends WebView {
    public ThreeDsSdkWebView(Context context) {
        this(context, null);
    }

    public ThreeDsSdkWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.getSettings().setJavaScriptEnabled(false);
        super.getSettings().setAllowContentAccess(false);
        super.getSettings().setCacheMode(2);
    }

    public final void a(String str) {
        try {
            super.getSettings().setJavaScriptEnabled(true);
            evaluateJavascript("if (!!document.getElementsByTagName('input').item(0) && document.getElementsByTagName('input').item(0).getAttribute('autocomplete') === 'one-time-code') {\n    document.getElementsByTagName('input').item(0).value = '" + str + "';\n}", null);
        } finally {
            super.getSettings().setJavaScriptEnabled(false);
        }
    }

    @Override // android.webkit.WebView
    public final void addJavascriptInterface(Object obj, String str) {
    }

    @Override // android.webkit.WebView
    public final WebSettings getSettings() {
        return null;
    }
}
