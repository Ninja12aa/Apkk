package com.genexus.android.core.controls;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.genexus.android.core.controls.v0;
import com.genexus.android.core.externalobjects.WebBrowserAPI;
import java.util.Arrays;
import java.util.List;
import x2.n0;

/* loaded from: classes.dex */
public class v0 extends WebView implements c1, d3.g {

    /* renamed from: m, reason: collision with root package name */
    private static final Object f7054m = new Object();

    /* renamed from: n, reason: collision with root package name */
    private static boolean f7055n = false;

    /* renamed from: a, reason: collision with root package name */
    private String f7056a;

    /* renamed from: b, reason: collision with root package name */
    private p3.j f7057b;

    /* renamed from: c, reason: collision with root package name */
    private d5.c f7058c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f7059d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f7060e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f7061f;

    /* renamed from: g, reason: collision with root package name */
    private int f7062g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7063h;

    /* renamed from: i, reason: collision with root package name */
    private final GestureDetector f7064i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f7065j;

    /* renamed from: k, reason: collision with root package name */
    private String f7066k;

    /* renamed from: l, reason: collision with root package name */
    private ValueCallback f7067l;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ WebView f7068a;

        a(WebView webView) {
            this.f7068a = webView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7068a.requestLayout();
        }
    }

    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (v0.this.f7056a == null || v0.this.f7056a.length() <= 0) {
                return super.onDoubleTap(motionEvent);
            }
            u3.g0.f34465j.v("onDoubleTap", "Url: " + v0.this.f7056a);
            if (!v0.this.f7056a.contains("www.youtube.com")) {
                return super.onDoubleTap(motionEvent);
            }
            v0 v0Var = v0.this;
            v0Var.J(v0Var.f7056a);
            return true;
        }
    }

    public class c extends WebChromeClient implements d3.j {
        public c() {
        }

        @Override // d3.j
        public boolean k(int i10, int i11, Intent intent) {
            if (i10 != 751) {
                return false;
            }
            if (i11 == -1) {
                u3.g0.f34465j.b("handleOnActivityResult REQUEST_SELECT_FILE OK");
                v0.this.f7067l.onReceiveValue(new Uri[]{Uri.parse(intent.getDataString())});
            } else {
                u3.g0.f34465j.b("handleOnActivityResult REQUEST_SELECT_FILE Result not ok");
                v0.this.f7067l.onReceiveValue(new Uri[0]);
            }
            v0.this.f7067l = null;
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onPermissionRequest(PermissionRequest permissionRequest) {
            permissionRequest.grant(permissionRequest.getResources());
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i10) {
            if (v0.this.getContext() instanceof Activity) {
                c4.a.f((Activity) v0.this.getContext(), i10 * 100);
            }
            synchronized (v0.f7054m) {
                boolean unused = v0.f7055n = i10 < 100;
            }
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            if (v0.this.f7067l != null) {
                v0.this.f7067l.onReceiveValue(null);
            }
            v0.this.f7067l = valueCallback;
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("*/*");
            Intent intent2 = new Intent("android.intent.action.CHOOSER");
            intent2.putExtra("android.intent.extra.INTENT", intent);
            if (!(v0.this.getContext() instanceof Activity)) {
                return true;
            }
            Activity activity = (Activity) v0.this.getContext();
            com.genexus.android.core.activities.b f10 = v0.this.f7058c.p().f();
            if (f10 == null) {
                return true;
            }
            u3.g0.f34465j.b("onShowFileChooser call ACTION_GET_CONTENT for result");
            f10.T(this);
            activity.startActivityForResult(intent2, 751);
            return true;
        }
    }

    public class d extends WebViewClient {

        /* renamed from: a, reason: collision with root package name */
        private boolean f7072a = false;

        /* renamed from: b, reason: collision with root package name */
        private boolean f7073b = false;

        /* renamed from: c, reason: collision with root package name */
        private String f7074c = null;

        public d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(WebView webView, String str, boolean z10, List list) {
            if (list.size() > 1 && (list.get(1) instanceof String) && u3.g0.f34473r.y((String) list.get(1), false)) {
                return;
            }
            c(webView, str);
        }

        private boolean c(WebView webView, String str) {
            if (y3.t1.w(v0.this.getContext(), str)) {
                return true;
            }
            if (str.endsWith(".pdf") || str.endsWith(".apk")) {
                v0.this.G(str);
                return true;
            }
            if (!this.f7072a) {
                this.f7073b = true;
            } else if (v0.this.f7060e && x3.v.d(str) && !str.equalsIgnoreCase(v0.this.f7056a)) {
                com.genexus.android.core.activities.k.A(v0.this.getContext(), str);
                return true;
            }
            this.f7072a = false;
            webView.loadUrl(str);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void doUpdateVisitedHistory(WebView webView, String str, boolean z10) {
            String str2 = this.f7074c;
            if (str2 == null) {
                this.f7074c = str;
            } else {
                if (str2.equals(str)) {
                    return;
                }
                this.f7074c = str;
                new x2.n0(WebBrowserAPI.OBJECT_NAME, "BeforeNavigate").e(Arrays.asList(str, Boolean.FALSE), v0.this.f7058c, null);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            boolean z10 = this.f7073b;
            if (!z10) {
                this.f7072a = true;
            }
            if (!this.f7072a || z10) {
                this.f7073b = false;
                return;
            }
            u3.g0.f34465j.v("onPageFinished", "Url: " + str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            this.f7072a = false;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(final WebView webView, final String str) {
            this.f7074c = str;
            if (str == null) {
                return false;
            }
            if (new x2.n0(WebBrowserAPI.OBJECT_NAME, "BeforeNavigate").e(Arrays.asList(str, Boolean.FALSE), v0.this.f7058c, new n0.a() { // from class: com.genexus.android.core.controls.w0
                @Override // x2.n0.a
                public final void a(boolean z10, List list) {
                    v0.d.this.b(webView, str, z10, list);
                }
            })) {
                return true;
            }
            return c(webView, str);
        }
    }

    public v0(Context context) {
        super(context);
        this.f7061f = false;
        this.f7062g = 0;
        this.f7063h = false;
        this.f7064i = new GestureDetector(getContext(), new b());
        this.f7065j = true;
        this.f7066k = "";
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        com.genexus.android.core.activities.d0.u(intent);
        getContext().startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(String str) {
        String queryParameter = Uri.parse(str).getQueryParameter("v");
        if (!u3.g0.f34473r.i(queryParameter)) {
            queryParameter = Uri.parse(str).getLastPathSegment();
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("vnd.youtube:" + queryParameter));
        if (new y3.w(getContext()).d(intent, 65536L).size() == 0) {
            G(str);
        } else {
            getContext().startActivity(intent);
        }
    }

    private void s() {
        getSettings().setBuiltInZoomControls(true);
        getSettings().setDisplayZoomControls(false);
    }

    private String t(p3.j jVar) {
        String V0 = jVar.V0();
        return (V0 != null && V0.contains("#") && V0.length() == 9) ? V0.substring(0, 7) : V0;
    }

    private String u(p3.j jVar) {
        return jVar.k1().b();
    }

    private String w(p3.j jVar) {
        Integer f10 = jVar.k1().f();
        if (f10 == null || f10.intValue() == 0) {
            return null;
        }
        return String.valueOf(u3.g0.f34458c.k(f10.intValue()));
    }

    private String y(p3.j jVar) {
        String c12 = jVar.c1();
        return (c12 != null && c12.contains("#") && c12.length() == 9) ? c12.substring(0, 7) : c12;
    }

    private void z() {
        this.f7060e = true;
        if (u3.g0.f34456a.get().b()) {
            getSettings().setJavaScriptEnabled(true);
            getSettings().setDomStorageEnabled(true);
        }
        if (!u3.g0.f34456a.get().c()) {
            getSettings().setAllowFileAccess(false);
            getSettings().setAllowContentAccess(false);
        }
        getSettings().setUserAgentString(getSettings().getUserAgentString() + " GeneXusSD/15 (Android)");
        s();
        setBackgroundColor(0);
    }

    public void A(String str) {
        B(str, this.f7057b);
    }

    public void B(String str, p3.j jVar) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        if (jVar != null) {
            str2 = t(jVar);
            str4 = y(jVar);
            str5 = w(jVar);
            str3 = u(jVar);
        } else {
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
        }
        if (str4 == null || str4.length() == 0) {
            str4 = n5.t.q(getContext(), R.attr.textColorPrimary);
        }
        String str10 = "";
        if (u3.g0.f34473r.i(str2)) {
            str6 = "background-color: " + str2 + "; ";
        } else {
            str6 = "";
        }
        if (u3.g0.f34473r.i(str4)) {
            str7 = " color: " + str4 + ";";
        } else {
            str7 = "";
        }
        if (u3.g0.f34473r.i(str5)) {
            str8 = " font-size: " + str5 + "px;";
        } else {
            str8 = "";
        }
        if (u3.g0.f34473r.i(str3)) {
            str10 = " @font-face { font-family: " + str3 + "; src: url('file:///android_asset/fonts/" + str3 + ".ttf'); }";
            str9 = " font-family: " + str3 + ";";
        } else {
            str9 = "";
        }
        if (str != null && !x3.v.i(str).startsWith("<html>") && !x3.v.i(str).startsWith("<!doctype")) {
            str = "<html> <head><style type=\"text/css\">" + str10 + " body {" + str9 + str6 + str7 + str8 + " } a { color: #ddf; }</style></head><body>" + str + "</body></html>";
        }
        setWebViewClient(new d());
        setWebChromeClient(new c());
        loadDataWithBaseURL(u3.g0.f34456a.get().d(), str, "text/html", "utf-8", "about:blank");
        if (str2 == null || str2.length() == 0) {
            setBackgroundColor(16777216);
        }
        this.f7059d = true;
    }

    @Override // d3.g
    public void C(p3.j jVar) {
        this.f7057b = jVar;
        if (this.f7065j && this.f7059d && x3.v.d(this.f7066k)) {
            B(this.f7066k, jVar);
        }
    }

    public void E(String str) {
        if (!x3.v.h(str, "http:") && !x3.v.h(str, "https:") && !x3.v.h(str, "file:")) {
            str = u3.g0.f34456a.get().f0(str);
        }
        String url = getUrl();
        if (url == null || !url.equalsIgnoreCase(str)) {
            this.f7056a = str;
            setWebViewClient(new d());
            setWebChromeClient(new c());
            getSettings().setLoadWithOverviewMode(true);
            getSettings().setUseWideViewPort(true);
            if (u3.g0.f34456a.get().c() || !x3.v.h(str, "file:")) {
                if (u3.g0.f34456a.get().D()) {
                    n5.p.f(new n4.a(this, this.f7056a));
                } else {
                    super.loadUrl(str);
                }
                if (u3.g0.f34473r.i(this.f7056a) && this.f7056a.contains("www.youtube.com")) {
                    u3.g0.f34468m.a(getContext(), i2.w.Y);
                }
            }
        }
    }

    @Override // android.webkit.WebView
    public void destroy() {
        synchronized (f7054m) {
            f7055n = false;
        }
        setWebChromeClient(null);
        super.destroy();
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getEditControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxTag() {
        return (String) getTag();
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxValue() {
        return this.f7066k;
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return this;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (!this.f7061f || getContentHeight() <= 0 || getContentHeight() == this.f7062g) {
            return;
        }
        this.f7062g = getContentHeight();
        u3.g0.f34465j.v("invalidate", "has new size " + String.valueOf(this.f7062g) + " " + this.f7056a);
        u3.q qVar = u3.g0.f34465j;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("requestLayout ");
        sb2.append(this.f7056a);
        qVar.v("invalidate", sb2.toString());
        requestLayout();
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return false;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f7061f || this.f7063h) {
            return;
        }
        u3.g0.f34465j.v("onAttachedToWindow", "requestLayout " + this.f7056a);
        postDelayed(new a(this), 300L);
        this.f7063h = true;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        d5.c cVar = this.f7058c;
        if (cVar != null && cVar.w(this, u0.a())) {
            return false;
        }
        if (this.f7064i.onTouchEvent(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(true);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        String str2;
        this.f7066k = str;
        if (str == null || str.length() <= 0) {
            if (!this.f7065j) {
                return;
            } else {
                str2 = "";
            }
        } else {
            if (!this.f7065j) {
                E(this.f7066k);
                return;
            }
            str2 = this.f7066k;
        }
        A(str2);
    }

    public void setMode(boolean z10) {
        this.f7065j = z10;
    }

    public void setOpenLinksInNewWindow(boolean z10) {
        this.f7060e = z10;
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }

    public v0(Context context, d5.c cVar, k3.w wVar) {
        super(context);
        boolean z10 = false;
        this.f7061f = false;
        this.f7062g = 0;
        this.f7063h = false;
        this.f7064i = new GestureDetector(getContext(), new b());
        this.f7065j = true;
        this.f7066k = "";
        this.f7058c = cVar;
        z();
        if (wVar != null && wVar.w1()) {
            z10 = true;
        }
        this.f7061f = z10;
    }
}
