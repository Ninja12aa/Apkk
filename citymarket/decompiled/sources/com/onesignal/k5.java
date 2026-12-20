package com.onesignal;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.onesignal.a;
import com.onesignal.b0;
import com.onesignal.w3;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class k5 extends a.b {

    /* renamed from: k, reason: collision with root package name */
    private static final String f25312k = "com.onesignal.k5";

    /* renamed from: l, reason: collision with root package name */
    private static final int f25313l = s3.b(24);

    /* renamed from: m, reason: collision with root package name */
    protected static k5 f25314m = null;

    /* renamed from: b, reason: collision with root package name */
    private t3 f25316b;

    /* renamed from: c, reason: collision with root package name */
    private b0 f25317c;

    /* renamed from: d, reason: collision with root package name */
    private Activity f25318d;

    /* renamed from: e, reason: collision with root package name */
    private s1 f25319e;

    /* renamed from: f, reason: collision with root package name */
    private p1 f25320f;

    /* renamed from: a, reason: collision with root package name */
    private final Object f25315a = new b();

    /* renamed from: g, reason: collision with root package name */
    private String f25321g = null;

    /* renamed from: h, reason: collision with root package name */
    private Integer f25322h = null;

    /* renamed from: i, reason: collision with root package name */
    private boolean f25323i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean f25324j = false;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25325a;

        static {
            int[] iArr = new int[m.values().length];
            f25325a = iArr;
            try {
                iArr[m.TOP_BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25325a[m.BOTTOM_BANNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    class b {
        b() {
        }
    }

    class c implements l {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f25327a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ s1 f25328b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ p1 f25329c;

        c(Activity activity, s1 s1Var, p1 p1Var) {
            this.f25327a = activity;
            this.f25328b = s1Var;
            this.f25329c = p1Var;
        }

        @Override // com.onesignal.k5.l
        public void onComplete() {
            k5.f25314m = null;
            k5.B(this.f25327a, this.f25328b, this.f25329c);
        }
    }

    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ s1 f25330a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ p1 f25331b;

        d(s1 s1Var, p1 p1Var) {
            this.f25330a = s1Var;
            this.f25331b = p1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            k5.I(this.f25330a, this.f25331b);
        }
    }

    class e implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f25333b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25334c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ p1 f25335d;

        e(Activity activity, String str, p1 p1Var) {
            this.f25333b = activity;
            this.f25334c = str;
            this.f25335d = p1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                k5.this.H(this.f25333b, this.f25334c, this.f25335d.g());
            } catch (Exception e10) {
                if (e10.getMessage() == null || !e10.getMessage().contains("No WebView installed")) {
                    throw e10;
                }
                w3.b(w3.w.ERROR, "Error setting up WebView: ", e10);
            }
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] c10 = s3.c(k5.this.f25318d);
            k5.this.f25316b.evaluateJavascript(String.format("setSafeAreaInsets(%s)", String.format("{\n   top: %d,\n   bottom: %d,\n   right: %d,\n   left: %d,\n}", Integer.valueOf(c10[0]), Integer.valueOf(c10[1]), Integer.valueOf(c10[2]), Integer.valueOf(c10[3]))), null);
        }
    }

    class g implements Runnable {

        class a implements ValueCallback {
            a() {
            }

            @Override // android.webkit.ValueCallback
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onReceiveValue(String str) {
                try {
                    k5 k5Var = k5.this;
                    k5.this.J(Integer.valueOf(k5Var.C(k5Var.f25318d, new JSONObject(str))));
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
        }

        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k5 k5Var = k5.this;
            k5Var.G(k5Var.f25318d);
            if (k5.this.f25320f.g()) {
                k5.this.K();
            }
            k5.this.f25316b.evaluateJavascript("getPageMetaData()", new a());
        }
    }

    class h implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f25339a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25340b;

        h(Activity activity, String str) {
            this.f25339a = activity;
            this.f25340b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            k5.this.G(this.f25339a);
            k5.this.f25316b.loadData(this.f25340b, "text/html; charset=utf-8", "base64");
        }
    }

    class i implements b0.j {
        i() {
        }

        @Override // com.onesignal.b0.j
        public void a() {
            w3.e0().X(k5.this.f25319e);
            k5.this.D();
        }

        @Override // com.onesignal.b0.j
        public void b() {
            w3.e0().d0(k5.this.f25319e);
        }

        @Override // com.onesignal.b0.j
        public void c() {
            w3.e0().e0(k5.this.f25319e);
        }
    }

    class j implements l {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f25343a;

        j(l lVar) {
            this.f25343a = lVar;
        }

        @Override // com.onesignal.k5.l
        public void onComplete() {
            k5.this.f25323i = false;
            k5.this.F(null);
            l lVar = this.f25343a;
            if (lVar != null) {
                lVar.onComplete();
            }
        }
    }

    class k {
        k() {
        }

        private m a(JSONObject jSONObject) {
            m mVar = m.FULL_SCREEN;
            try {
                return (!jSONObject.has("displayLocation") || jSONObject.get("displayLocation").equals("")) ? mVar : m.valueOf(jSONObject.optString("displayLocation", "FULL_SCREEN").toUpperCase());
            } catch (JSONException e10) {
                e10.printStackTrace();
                return mVar;
            }
        }

        private boolean b(JSONObject jSONObject) {
            try {
                return jSONObject.getBoolean("dragToDismissDisabled");
            } catch (JSONException unused) {
                return false;
            }
        }

        private int c(JSONObject jSONObject) {
            try {
                k5 k5Var = k5.this;
                return k5Var.C(k5Var.f25318d, jSONObject.getJSONObject("pageMetaData"));
            } catch (JSONException unused) {
                return -1;
            }
        }

        private void d(JSONObject jSONObject) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("body");
            String optString = jSONObject2.optString("id", null);
            k5.this.f25324j = jSONObject2.getBoolean("close");
            if (k5.this.f25319e.f25565k) {
                w3.e0().a0(k5.this.f25319e, jSONObject2);
            } else if (optString != null) {
                w3.e0().Z(k5.this.f25319e, jSONObject2);
            }
            if (k5.this.f25324j) {
                k5.this.w(null);
            }
        }

        private void e(JSONObject jSONObject) {
            w3.e0().g0(k5.this.f25319e, jSONObject);
        }

        private void f(JSONObject jSONObject) {
            m a10 = a(jSONObject);
            int c10 = a10 == m.FULL_SCREEN ? -1 : c(jSONObject);
            boolean b10 = b(jSONObject);
            k5.this.f25320f.i(a10);
            k5.this.f25320f.j(c10);
            k5.this.v(b10);
        }

        @JavascriptInterface
        public void postMessage(String str) {
            char c10;
            try {
                w3.g1(w3.w.DEBUG, "OSJavaScriptInterface:postMessage: " + str);
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("type");
                switch (string.hashCode()) {
                    case -1484226720:
                        if (string.equals("page_change")) {
                            c10 = 3;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -934437708:
                        if (string.equals("resize")) {
                            c10 = 2;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 42998156:
                        if (string.equals("rendering_complete")) {
                            c10 = 0;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1851145598:
                        if (string.equals("action_taken")) {
                            c10 = 1;
                            break;
                        }
                        c10 = 65535;
                        break;
                    default:
                        c10 = 65535;
                        break;
                }
                if (c10 == 0) {
                    f(jSONObject);
                    return;
                }
                if (c10 != 1) {
                    if (c10 != 3) {
                        return;
                    }
                    e(jSONObject);
                } else {
                    if (k5.this.f25317c.O()) {
                        return;
                    }
                    d(jSONObject);
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
    }

    interface l {
        void onComplete();
    }

    enum m {
        TOP_BANNER,
        BOTTOM_BANNER,
        CENTER_MODAL,
        FULL_SCREEN;

        boolean a() {
            int i10 = a.f25325a[ordinal()];
            return i10 == 1 || i10 == 2;
        }
    }

    protected k5(s1 s1Var, Activity activity, p1 p1Var) {
        this.f25319e = s1Var;
        this.f25318d = activity;
        this.f25320f = p1Var;
    }

    private int A(Activity activity) {
        return s3.f(activity) - (this.f25320f.g() ? 0 : f25313l * 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void B(Activity activity, s1 s1Var, p1 p1Var) {
        if (p1Var.g()) {
            E(p1Var, activity);
        }
        try {
            String encodeToString = Base64.encodeToString(p1Var.a().getBytes("UTF-8"), 2);
            k5 k5Var = new k5(s1Var, activity, p1Var);
            f25314m = k5Var;
            OSUtils.S(k5Var.new e(activity, encodeToString, p1Var));
        } catch (UnsupportedEncodingException e10) {
            w3.b(w3.w.ERROR, "Catch on initInAppMessage: ", e10);
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int C(Activity activity, JSONObject jSONObject) {
        try {
            int b10 = s3.b(jSONObject.getJSONObject("rect").getInt("height"));
            w3.w wVar = w3.w.DEBUG;
            w3.g1(wVar, "getPageHeightData:pxHeight: " + b10);
            int A = A(activity);
            if (b10 <= A) {
                return b10;
            }
            w3.a(wVar, "getPageHeightData:pxHeight is over screen max: " + A);
            return A;
        } catch (JSONException e10) {
            w3.b(w3.w.ERROR, "pageRectToViewHeight could not get page height", e10);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        com.onesignal.a b10 = com.onesignal.b.b();
        if (b10 != null) {
            b10.q(f25312k + this.f25319e.f25392a);
        }
    }

    private static void E(p1 p1Var, Activity activity) {
        String a10 = p1Var.a();
        int[] c10 = s3.c(activity);
        p1Var.h(a10 + String.format("\n\n<script>\n    setSafeAreaInsets(%s);\n</script>", String.format("{\n   top: %d,\n   bottom: %d,\n   right: %d,\n   left: %d,\n}", Integer.valueOf(c10[0]), Integer.valueOf(c10[1]), Integer.valueOf(c10[2]), Integer.valueOf(c10[3]))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(b0 b0Var) {
        synchronized (this.f25315a) {
            this.f25317c = b0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(Activity activity) {
        this.f25316b.layout(0, 0, z(activity), A(activity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(Activity activity, String str, boolean z10) {
        y();
        t3 t3Var = new t3(activity);
        this.f25316b = t3Var;
        t3Var.setOverScrollMode(2);
        this.f25316b.setVerticalScrollBarEnabled(false);
        this.f25316b.setHorizontalScrollBarEnabled(false);
        this.f25316b.getSettings().setJavaScriptEnabled(true);
        this.f25316b.addJavascriptInterface(new k(), "OSAndroid");
        if (z10) {
            this.f25316b.setSystemUiVisibility(3074);
            if (Build.VERSION.SDK_INT >= 30) {
                this.f25316b.setFitsSystemWindows(false);
            }
        }
        t(this.f25316b);
        s3.a(activity, new h(activity, str));
    }

    static void I(s1 s1Var, p1 p1Var) {
        Activity R = w3.R();
        w3.g1(w3.w.DEBUG, "in app message showMessageContent on currentActivity: " + R);
        if (R == null) {
            Looper.prepare();
            new Handler().postDelayed(new d(s1Var, p1Var), 200L);
            return;
        }
        k5 k5Var = f25314m;
        if (k5Var == null || !s1Var.f25565k) {
            B(R, s1Var, p1Var);
        } else {
            k5Var.w(new c(R, s1Var, p1Var));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(Integer num) {
        synchronized (this.f25315a) {
            try {
                if (this.f25317c == null) {
                    w3.a(w3.w.WARN, "No messageView found to update a with a new height.");
                    return;
                }
                w3.a(w3.w.DEBUG, "In app message, showing first one with height: " + num);
                this.f25317c.U(this.f25316b);
                if (num != null) {
                    this.f25322h = num;
                    this.f25317c.Z(num.intValue());
                }
                this.f25317c.X(this.f25318d);
                this.f25317c.B();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        OSUtils.S(new f());
    }

    private void t(WebView webView) {
    }

    private void u() {
        b0 b0Var = this.f25317c;
        if (b0Var == null) {
            return;
        }
        if (b0Var.M() == m.FULL_SCREEN && !this.f25320f.g()) {
            J(null);
        } else {
            w3.a(w3.w.DEBUG, "In app message new activity, calculate height and show ");
            s3.a(this.f25318d, new g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(boolean z10) {
        this.f25322h = Integer.valueOf(this.f25320f.d());
        F(new b0(this.f25316b, this.f25320f, z10));
        this.f25317c.R(new i());
        com.onesignal.a b10 = com.onesignal.b.b();
        if (b10 != null) {
            b10.b(f25312k + this.f25319e.f25392a, this);
        }
    }

    static void x() {
        w3.g1(w3.w.DEBUG, "WebViewManager IAM dismissAndAwaitNextMessage lastInstance: " + f25314m);
        k5 k5Var = f25314m;
        if (k5Var != null) {
            k5Var.w(null);
        }
    }

    private static void y() {
        if (w3.C(w3.w.DEBUG)) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
    }

    private int z(Activity activity) {
        if (this.f25320f.g()) {
            return s3.e(activity);
        }
        return s3.j(activity) - (f25313l * 2);
    }

    @Override // com.onesignal.a.b
    void a(Activity activity) {
        Integer num;
        String str = this.f25321g;
        this.f25318d = activity;
        this.f25321g = activity.getLocalClassName();
        w3.a(w3.w.DEBUG, "In app message activity available currentActivityName: " + this.f25321g + " lastActivityName: " + str);
        if (str == null) {
            num = null;
        } else if (str.equals(this.f25321g)) {
            u();
            return;
        } else {
            if (this.f25324j) {
                return;
            }
            b0 b0Var = this.f25317c;
            if (b0Var != null) {
                b0Var.P();
            }
            num = this.f25322h;
        }
        J(num);
    }

    @Override // com.onesignal.a.b
    void b(Activity activity) {
        w3.a(w3.w.DEBUG, "In app message activity stopped, cleaning views, currentActivityName: " + this.f25321g + "\nactivity: " + this.f25318d + "\nmessageView: " + this.f25317c);
        if (this.f25317c == null || !activity.getLocalClassName().equals(this.f25321g)) {
            return;
        }
        this.f25317c.P();
    }

    protected void w(l lVar) {
        b0 b0Var = this.f25317c;
        if (b0Var == null || this.f25323i) {
            if (lVar != null) {
                lVar.onComplete();
            }
        } else {
            if (this.f25319e != null && b0Var != null) {
                w3.e0().e0(this.f25319e);
            }
            this.f25317c.K(new j(lVar));
            this.f25323i = true;
        }
    }
}
