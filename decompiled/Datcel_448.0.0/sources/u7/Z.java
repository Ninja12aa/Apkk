package u7;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class Z extends WebView implements io.flutter.plugin.platform.f {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f16644d = 0;

    /* renamed from: a, reason: collision with root package name */
    public final C1326p f16645a;

    /* renamed from: b, reason: collision with root package name */
    public WebViewClient f16646b;

    /* renamed from: c, reason: collision with root package name */
    public C1307O f16647c;

    public Z(C1326p c1326p) {
        super((Context) c1326p.f16692a.f1099d);
        this.f16645a = c1326p;
        this.f16646b = new WebViewClient();
        this.f16647c = new C1307O();
        setWebViewClient(this.f16646b);
        setWebChromeClient(this.f16647c);
    }

    @Override // android.webkit.WebView
    public WebChromeClient getWebChromeClient() {
        return this.f16647c;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        O6.v vVar;
        super.onAttachedToWindow();
        this.f16645a.f16692a.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            ViewParent viewParent = this;
            while (true) {
                if (viewParent.getParent() == null) {
                    vVar = null;
                    break;
                }
                viewParent = viewParent.getParent();
                if (viewParent instanceof O6.v) {
                    vVar = (O6.v) viewParent;
                    break;
                }
            }
            if (vVar != null) {
                vVar.setImportantForAutofill(1);
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onScrollChanged(final int i9, final int i10, final int i11, final int i12) {
        super.onScrollChanged(i9, i10, i11, i12);
        this.f16645a.f16692a.v(new Runnable() { // from class: u7.Y
            @Override // java.lang.Runnable
            public final void run() {
                long j9 = i9;
                long j10 = i10;
                long j11 = i11;
                long j12 = i12;
                O7.k kVar = new O7.k(4);
                Z z8 = Z.this;
                C1326p c1326p = z8.f16645a;
                c1326p.getClass();
                C4.k kVar2 = c1326p.f16692a;
                kVar2.getClass();
                if (!((C1313c) kVar2.f1097b).d(z8)) {
                    h.e.n("missing-instance-error", "Callback to `WebView.onScrollChanged` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
                } else {
                    new J5.B(kVar2.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebView.onScrollChanged", (Object) kVar2.n(), (Object) null, 16).E(y7.h.K(z8, Long.valueOf(j9), Long.valueOf(j10), Long.valueOf(j11), Long.valueOf(j12)), new C1336z(kVar, 17));
                }
            }
        });
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        super.setWebChromeClient(webChromeClient);
        if (!(webChromeClient instanceof C1307O)) {
            throw new AssertionError("Client must be a SecureWebChromeClient.");
        }
        C1307O c1307o = (C1307O) webChromeClient;
        this.f16647c = c1307o;
        c1307o.f16610a = this.f16646b;
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        this.f16646b = webViewClient;
        this.f16647c.f16610a = webViewClient;
    }

    @Override // io.flutter.plugin.platform.f
    public final void a() {
    }

    @Override // io.flutter.plugin.platform.f
    public View getView() {
        return this;
    }
}
