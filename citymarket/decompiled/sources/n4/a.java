package n4;

import aa.k;
import android.os.SystemClock;
import android.webkit.CookieSyncManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.net.CookieManager;
import java.net.HttpCookie;
import java.util.List;
import n5.p;
import u3.g0;

/* loaded from: classes.dex */
public final class a extends p.a {

    /* renamed from: b, reason: collision with root package name */
    private final WebView f31537b;

    /* renamed from: c, reason: collision with root package name */
    private final String f31538c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f31539d;

    /* renamed from: e, reason: collision with root package name */
    private final WebViewClient f31540e;

    /* renamed from: f, reason: collision with root package name */
    private final CookieManager f31541f;

    /* renamed from: g, reason: collision with root package name */
    private android.webkit.CookieManager f31542g;

    /* renamed from: h, reason: collision with root package name */
    private List f31543h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(WebView webView, String str) {
        this(webView, str, false, null);
        k.f(webView, "webView");
        k.f(str, "urlToLoad");
    }

    @Override // n5.p.a
    public void i() {
        CookieSyncManager.createInstance(this.f31537b.getContext());
        android.webkit.CookieManager cookieManager = android.webkit.CookieManager.getInstance();
        k.e(cookieManager, "getInstance()");
        this.f31542g = cookieManager;
        List<HttpCookie> cookies = this.f31541f.getCookieStore().getCookies();
        k.e(cookies, "sourceCookieManager.cookieStore.cookies");
        this.f31543h = cookies;
        if (this.f31539d) {
            android.webkit.CookieManager cookieManager2 = this.f31542g;
            if (cookieManager2 == null) {
                k.s("cookieManager");
                cookieManager2 = null;
            }
            cookieManager2.removeAllCookie();
        }
    }

    @Override // n5.p.a
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public Boolean d() {
        SystemClock.sleep(1000L);
        return Boolean.FALSE;
    }

    @Override // n5.p.a
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public void h(Boolean bool) {
        List<HttpCookie> list = this.f31543h;
        if (list == null) {
            k.s("cookies");
            list = null;
        }
        for (HttpCookie httpCookie : list) {
            String str = httpCookie.getName() + '=' + httpCookie.getValue() + "; domain=" + httpCookie.getDomain();
            android.webkit.CookieManager cookieManager = this.f31542g;
            if (cookieManager == null) {
                k.s("cookieManager");
                cookieManager = null;
            }
            cookieManager.setCookie(httpCookie.getDomain(), str);
        }
        CookieSyncManager.getInstance().sync();
        if (this.f31539d) {
            WebSettings settings = this.f31537b.getSettings();
            k.e(settings, "webView.settings");
            if (g0.f34456a.get().b()) {
                settings.setJavaScriptEnabled(true);
            }
            settings.setBuiltInZoomControls(true);
        }
        WebViewClient webViewClient = this.f31540e;
        if (webViewClient != null) {
            this.f31537b.setWebViewClient(webViewClient);
        }
        this.f31537b.loadUrl(this.f31538c);
    }

    public a(WebView webView, String str, boolean z10, WebViewClient webViewClient) {
        k.f(webView, "webView");
        k.f(str, "urlToLoad");
        this.f31537b = webView;
        this.f31538c = str;
        this.f31539d = z10;
        this.f31540e = webViewClient;
        this.f31541f = g0.f34461f.k();
    }
}
