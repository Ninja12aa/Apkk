package M1;

import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.regex.Pattern;
import p5.C1554h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class X extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2035a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2036b;

    public /* synthetic */ X(int i6, Object obj) {
        this.f2035a = i6;
        this.f2036b = obj;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        ProgressDialog progressDialog;
        switch (this.f2035a) {
            case 0:
                G5.i.f("view", webView);
                G5.i.f("url", str);
                super.onPageFinished(webView, str);
                d0 d0Var = (d0) this.f2036b;
                if (!d0Var.f2069c0 && (progressDialog = d0Var.f2064X) != null) {
                    progressDialog.dismiss();
                }
                FrameLayout frameLayout = d0Var.f2066Z;
                if (frameLayout != null) {
                    frameLayout.setBackgroundColor(0);
                }
                c0 c0Var = d0Var.f2063Q;
                if (c0Var != null) {
                    c0Var.setVisibility(0);
                }
                ImageView imageView = d0Var.f2065Y;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                d0Var.f2070d0 = true;
                return;
            default:
                super.onPageFinished(webView, str);
                return;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        ProgressDialog progressDialog;
        switch (this.f2035a) {
            case 0:
                G5.i.f("view", webView);
                G5.i.f("url", str);
                t1.s sVar = t1.s.f12996a;
                super.onPageStarted(webView, str, bitmap);
                d0 d0Var = (d0) this.f2036b;
                if (!d0Var.f2069c0 && (progressDialog = d0Var.f2064X) != null) {
                    progressDialog.show();
                    return;
                }
                return;
            default:
                super.onPageStarted(webView, str, bitmap);
                return;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i6, String str, String str2) {
        switch (this.f2035a) {
            case 0:
                G5.i.f("view", webView);
                G5.i.f("description", str);
                G5.i.f("failingUrl", str2);
                super.onReceivedError(webView, i6, str, str2);
                ((d0) this.f2036b).e(new t1.m(str, i6, str2));
                return;
            default:
                super.onReceivedError(webView, i6, str, str2);
                return;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        switch (this.f2035a) {
            case 0:
                G5.i.f("view", webView);
                G5.i.f("handler", sslErrorHandler);
                G5.i.f("error", sslError);
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                sslErrorHandler.cancel();
                ((d0) this.f2036b).e(new t1.m(null, -11, null));
                return;
            default:
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                return;
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.f2035a) {
            case 1:
                ((C1554h) this.f2036b).f12375a.f8356M.loadUrl(webResourceRequest.getUrl().toString());
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b8  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        int i6;
        switch (this.f2035a) {
            case 0:
                d0 d0Var = (d0) this.f2036b;
                G5.i.f("view", webView);
                G5.i.f("url", str);
                t1.s sVar = t1.s.f12996a;
                Uri parse = Uri.parse(str);
                boolean z3 = parse.getPath() != null && Pattern.matches("^/(v\\d+\\.\\d+/)??dialog/.*", parse.getPath());
                if (O5.p.g(str, d0Var.f2061L)) {
                    Bundle c6 = d0Var.c(str);
                    String string = c6.getString("error");
                    if (string == null) {
                        string = c6.getString("error_type");
                    }
                    String string2 = c6.getString("error_msg");
                    if (string2 == null) {
                        string2 = c6.getString("error_message");
                    }
                    if (string2 == null) {
                        string2 = c6.getString("error_description");
                    }
                    String string3 = c6.getString("error_code");
                    if (string3 != null && !T.y(string3)) {
                        try {
                            i6 = Integer.parseInt(string3);
                        } catch (NumberFormatException unused) {
                        }
                        if (!T.y(string) && T.y(string2) && i6 == -1) {
                            Y y2 = d0Var.f2062M;
                            if (y2 == null || d0Var.f2068b0) {
                                return true;
                            }
                            d0Var.f2068b0 = true;
                            y2.a(c6, null);
                            d0Var.dismiss();
                            return true;
                        }
                        if (string == null && (string.equals("access_denied") || string.equals("OAuthAccessDeniedException"))) {
                            d0Var.cancel();
                            return true;
                        }
                        if (i6 != 4201) {
                            d0Var.cancel();
                            return true;
                        }
                        d0Var.e(new t1.u(new t1.r(string, i6, string2), string2));
                        return true;
                    }
                    i6 = -1;
                    if (!T.y(string)) {
                    }
                    if (string == null) {
                    }
                    if (i6 != 4201) {
                    }
                } else {
                    if (O5.p.g(str, "fbconnect://cancel")) {
                        d0Var.cancel();
                        return true;
                    }
                    if (!z3 && !O5.h.h(str, "touch", false)) {
                        try {
                            d0Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                            return true;
                        } catch (ActivityNotFoundException unused2) {
                        }
                    }
                    return false;
                }
                break;
            default:
                return super.shouldOverrideUrlLoading(webView, str);
        }
    }
}
