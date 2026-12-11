package N1;

import H1.C0159p;
import android.app.ProgressDialog;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class O extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V f2604a;

    public O(V v3) {
        this.f2604a = v3;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView view, String url) {
        ProgressDialog progressDialog;
        kotlin.jvm.internal.l.f(view, "view");
        kotlin.jvm.internal.l.f(url, "url");
        super.onPageFinished(view, url);
        V v3 = this.f2604a;
        if (!v3.f2624b0 && (progressDialog = v3.f2619W) != null) {
            progressDialog.dismiss();
        }
        FrameLayout frameLayout = v3.f2621Y;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(0);
        }
        U u3 = v3.f2618V;
        if (u3 != null) {
            u3.setVisibility(0);
        }
        ImageView imageView = v3.f2620X;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        v3.f2625c0 = true;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView view, String url, Bitmap bitmap) {
        ProgressDialog progressDialog;
        kotlin.jvm.internal.l.f(view, "view");
        kotlin.jvm.internal.l.f(url, "url");
        H1.w wVar = H1.w.f1987a;
        super.onPageStarted(view, url, bitmap);
        V v3 = this.f2604a;
        if (v3.f2624b0 || (progressDialog = v3.f2619W) == null) {
            return;
        }
        progressDialog.show();
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView view, int i5, String description, String failingUrl) {
        kotlin.jvm.internal.l.f(view, "view");
        kotlin.jvm.internal.l.f(description, "description");
        kotlin.jvm.internal.l.f(failingUrl, "failingUrl");
        super.onReceivedError(view, i5, description, failingUrl);
        this.f2604a.e(new C0159p(description, i5, failingUrl));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
        kotlin.jvm.internal.l.f(view, "view");
        kotlin.jvm.internal.l.f(handler, "handler");
        kotlin.jvm.internal.l.f(error, "error");
        super.onReceivedSslError(view, handler, error);
        handler.cancel();
        this.f2604a.e(new C0159p(null, -11, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean shouldOverrideUrlLoading(android.webkit.WebView r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.f(r7, r0)
            java.lang.String r7 = "url"
            kotlin.jvm.internal.l.f(r8, r7)
            H1.w r7 = H1.w.f1987a
            android.net.Uri r7 = android.net.Uri.parse(r8)
            java.lang.String r0 = r7.getPath()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L26
            java.lang.String r0 = "^/(v\\d+\\.\\d+/)??dialog/.*"
            java.lang.String r7 = r7.getPath()
            boolean r7 = java.util.regex.Pattern.matches(r0, r7)
            if (r7 == 0) goto L26
            r7 = r1
            goto L27
        L26:
            r7 = r2
        L27:
            N1.V r0 = r6.f2604a
            java.lang.String r3 = r0.f2616T
            boolean r3 = a5.o.o(r8, r3)
            if (r3 == 0) goto Lba
            android.os.Bundle r7 = r0.c(r8)
            java.lang.String r8 = "error"
            java.lang.String r8 = r7.getString(r8)
            if (r8 != 0) goto L43
            java.lang.String r8 = "error_type"
            java.lang.String r8 = r7.getString(r8)
        L43:
            java.lang.String r2 = "error_msg"
            java.lang.String r2 = r7.getString(r2)
            if (r2 != 0) goto L51
            java.lang.String r2 = "error_message"
            java.lang.String r2 = r7.getString(r2)
        L51:
            if (r2 != 0) goto L59
            java.lang.String r2 = "error_description"
            java.lang.String r2 = r7.getString(r2)
        L59:
            java.lang.String r3 = "error_code"
            java.lang.String r3 = r7.getString(r3)
            r4 = -1
            if (r3 == 0) goto L6d
            boolean r5 = N1.K.y(r3)
            if (r5 != 0) goto L6d
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L6d
            goto L6e
        L6d:
            r3 = r4
        L6e:
            boolean r5 = N1.K.y(r8)
            if (r5 == 0) goto L8e
            boolean r5 = N1.K.y(r2)
            if (r5 == 0) goto L8e
            if (r3 != r4) goto L8e
            N1.P r8 = r0.f2617U
            if (r8 == 0) goto Lb9
            boolean r2 = r0.f2623a0
            if (r2 != 0) goto Lb9
            r0.f2623a0 = r1
            r2 = 0
            r8.a(r7, r2)
            r0.dismiss()
            goto Lb9
        L8e:
            if (r8 == 0) goto La4
            java.lang.String r7 = "access_denied"
            boolean r7 = r8.equals(r7)
            if (r7 != 0) goto La0
            java.lang.String r7 = "OAuthAccessDeniedException"
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto La4
        La0:
            r0.cancel()
            goto Lb9
        La4:
            r7 = 4201(0x1069, float:5.887E-42)
            if (r3 != r7) goto Lac
            r0.cancel()
            goto Lb9
        Lac:
            H1.t r7 = new H1.t
            r7.<init>(r3, r8, r2)
            H1.y r8 = new H1.y
            r8.<init>(r7, r2)
            r0.e(r8)
        Lb9:
            return r1
        Lba:
            java.lang.String r3 = "fbconnect://cancel"
            boolean r3 = a5.o.o(r8, r3)
            if (r3 == 0) goto Lc6
            r0.cancel()
            return r1
        Lc6:
            if (r7 != 0) goto Le4
            java.lang.String r7 = "touch"
            boolean r7 = a5.o.c(r8, r7)
            if (r7 == 0) goto Ld1
            goto Le4
        Ld1:
            android.content.Context r7 = r0.getContext()     // Catch: android.content.ActivityNotFoundException -> Le4
            android.content.Intent r0 = new android.content.Intent     // Catch: android.content.ActivityNotFoundException -> Le4
            java.lang.String r3 = "android.intent.action.VIEW"
            android.net.Uri r8 = android.net.Uri.parse(r8)     // Catch: android.content.ActivityNotFoundException -> Le4
            r0.<init>(r3, r8)     // Catch: android.content.ActivityNotFoundException -> Le4
            r7.startActivity(r0)     // Catch: android.content.ActivityNotFoundException -> Le4
            return r1
        Le4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: N1.O.shouldOverrideUrlLoading(android.webkit.WebView, java.lang.String):boolean");
    }
}
