package J2;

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
import q7.C1180h;

/* loaded from: classes.dex */
public final class S extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3516a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3517b;

    public /* synthetic */ S(Object obj, int i9) {
        this.f3516a = i9;
        this.f3517b = obj;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        ProgressDialog progressDialog;
        switch (this.f3516a) {
            case 0:
                kotlin.jvm.internal.k.f(view, "view");
                kotlin.jvm.internal.k.f(url, "url");
                super.onPageFinished(view, url);
                Y y8 = (Y) this.f3517b;
                if (!y8.f3537w && (progressDialog = y8.f3532e) != null) {
                    progressDialog.dismiss();
                }
                FrameLayout frameLayout = y8.f3534t;
                if (frameLayout != null) {
                    frameLayout.setBackgroundColor(0);
                }
                X x8 = y8.f3531d;
                if (x8 != null) {
                    x8.setVisibility(0);
                }
                ImageView imageView = y8.f3533f;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                y8.f3538x = true;
                break;
            default:
                super.onPageFinished(view, url);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap bitmap) {
        ProgressDialog progressDialog;
        switch (this.f3516a) {
            case 0:
                kotlin.jvm.internal.k.f(view, "view");
                kotlin.jvm.internal.k.f(url, "url");
                q2.s sVar = q2.s.f15565a;
                super.onPageStarted(view, url, bitmap);
                Y y8 = (Y) this.f3517b;
                if (!y8.f3537w && (progressDialog = y8.f3532e) != null) {
                    progressDialog.show();
                    break;
                }
                break;
            default:
                super.onPageStarted(view, url, bitmap);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, int i9, String description, String failingUrl) {
        switch (this.f3516a) {
            case 0:
                kotlin.jvm.internal.k.f(view, "view");
                kotlin.jvm.internal.k.f(description, "description");
                kotlin.jvm.internal.k.f(failingUrl, "failingUrl");
                super.onReceivedError(view, i9, description, failingUrl);
                ((Y) this.f3517b).e(new q2.l(description, i9, failingUrl));
                break;
            default:
                super.onReceivedError(view, i9, description, failingUrl);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
        switch (this.f3516a) {
            case 0:
                kotlin.jvm.internal.k.f(view, "view");
                kotlin.jvm.internal.k.f(handler, "handler");
                kotlin.jvm.internal.k.f(error, "error");
                super.onReceivedSslError(view, handler, error);
                handler.cancel();
                ((Y) this.f3517b).e(new q2.l(null, -11, null));
                break;
            default:
                super.onReceivedSslError(view, handler, error);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.f3516a) {
            case 1:
                ((C1180h) this.f3517b).f15643a.f12878c.loadUrl(webResourceRequest.getUrl().toString());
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
    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        int i9;
        switch (this.f3516a) {
            case 0:
                kotlin.jvm.internal.k.f(view, "view");
                kotlin.jvm.internal.k.f(url, "url");
                q2.s sVar = q2.s.f15565a;
                Uri parse = Uri.parse(url);
                boolean z8 = parse.getPath() != null && Pattern.matches("^/(v\\d+\\.\\d+/)??dialog/.*", parse.getPath());
                Y y8 = (Y) this.f3517b;
                if (!P7.p.D(url, y8.f3529b)) {
                    if (P7.p.D(url, "fbconnect://cancel")) {
                        y8.cancel();
                        return true;
                    }
                    if (!z8 && !P7.h.E(url, "touch")) {
                        try {
                            y8.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
                            return true;
                        } catch (ActivityNotFoundException unused) {
                        }
                    }
                    return false;
                }
                Bundle c3 = y8.c(url);
                String string = c3.getString("error");
                if (string == null) {
                    string = c3.getString("error_type");
                }
                String string2 = c3.getString("error_msg");
                if (string2 == null) {
                    string2 = c3.getString("error_message");
                }
                if (string2 == null) {
                    string2 = c3.getString("error_description");
                }
                String string3 = c3.getString("error_code");
                if (string3 != null && !N.C(string3)) {
                    try {
                        i9 = Integer.parseInt(string3);
                    } catch (NumberFormatException unused2) {
                    }
                    if (!N.C(string) && N.C(string2) && i9 == -1) {
                        T t5 = y8.f3530c;
                        if (t5 == null || y8.f3536v) {
                            return true;
                        }
                        y8.f3536v = true;
                        t5.a(c3, null);
                        y8.dismiss();
                        return true;
                    }
                    if (string == null && (string.equals("access_denied") || string.equals("OAuthAccessDeniedException"))) {
                        y8.cancel();
                        return true;
                    }
                    if (i9 != 4201) {
                        y8.cancel();
                        return true;
                    }
                    y8.e(new q2.u(new q2.p(string, i9, string2), string2));
                    return true;
                }
                i9 = -1;
                if (!N.C(string)) {
                }
                if (string == null) {
                }
                if (i9 != 4201) {
                }
                break;
            default:
                return super.shouldOverrideUrlLoading(view, url);
        }
    }
}
