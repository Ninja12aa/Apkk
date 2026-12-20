package com.onesignal;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Api;
import com.onesignal.f0;
import com.onesignal.g2;
import com.onesignal.i2;
import com.onesignal.i4;
import com.onesignal.j4;
import com.onesignal.j5;
import com.onesignal.n4;
import com.onesignal.q4;
import com.onesignal.z2;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class w3 {
    private static a3 D;
    private static e7.f E;
    private static z2 F;
    private static s2 G;
    private static h7.d H;
    private static i2 I;
    private static final Object J;
    public static String K;
    private static String L;
    private static OSUtils M;
    private static boolean N;
    private static boolean O;
    private static boolean P;
    private static boolean Q;
    private static boolean R;
    private static f0.d S;
    private static Collection T;
    private static HashSet U;
    private static final ArrayList V;
    private static com.onesignal.p W;
    private static t2 X;
    static t2 Y;
    private static q2 Z;

    /* renamed from: a0, reason: collision with root package name */
    private static OSSubscriptionState f25637a0;

    /* renamed from: b, reason: collision with root package name */
    static Context f25638b;

    /* renamed from: b0, reason: collision with root package name */
    static OSSubscriptionState f25639b0;

    /* renamed from: c, reason: collision with root package name */
    static WeakReference f25640c;

    /* renamed from: c0, reason: collision with root package name */
    private static q2 f25641c0;

    /* renamed from: d, reason: collision with root package name */
    static String f25642d;

    /* renamed from: d0, reason: collision with root package name */
    private static k1 f25643d0;

    /* renamed from: e, reason: collision with root package name */
    static String f25644e;

    /* renamed from: e0, reason: collision with root package name */
    static k1 f25645e0;

    /* renamed from: f0, reason: collision with root package name */
    private static q2 f25647f0;

    /* renamed from: g0, reason: collision with root package name */
    private static x2 f25649g0;

    /* renamed from: h0, reason: collision with root package name */
    static x2 f25651h0;

    /* renamed from: i0, reason: collision with root package name */
    private static q2 f25653i0;

    /* renamed from: j0, reason: collision with root package name */
    private static v f25655j0;

    /* renamed from: k0, reason: collision with root package name */
    private static n4 f25657k0;

    /* renamed from: m, reason: collision with root package name */
    static a0 f25659m;

    /* renamed from: n, reason: collision with root package name */
    static y f25660n;

    /* renamed from: o, reason: collision with root package name */
    private static boolean f25661o;

    /* renamed from: p, reason: collision with root package name */
    private static boolean f25662p;

    /* renamed from: r, reason: collision with root package name */
    private static a5 f25664r;

    /* renamed from: s, reason: collision with root package name */
    private static y4 f25665s;

    /* renamed from: t, reason: collision with root package name */
    private static z4 f25666t;

    /* renamed from: v, reason: collision with root package name */
    private static com.onesignal.r f25668v;

    /* renamed from: a, reason: collision with root package name */
    private static List f25636a = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private static w f25646f = w.NONE;

    /* renamed from: g, reason: collision with root package name */
    private static w f25648g = w.WARN;

    /* renamed from: h, reason: collision with root package name */
    private static String f25650h = null;

    /* renamed from: i, reason: collision with root package name */
    private static String f25652i = null;

    /* renamed from: j, reason: collision with root package name */
    private static String f25654j = null;

    /* renamed from: k, reason: collision with root package name */
    private static int f25656k = Api.BaseClientBuilder.API_PRIORITY_OTHER;

    /* renamed from: l, reason: collision with root package name */
    static g7.a f25658l = null;

    /* renamed from: q, reason: collision with root package name */
    private static s f25663q = s.APP_CLOSE;

    /* renamed from: u, reason: collision with root package name */
    private static e2 f25667u = new d2();

    /* renamed from: w, reason: collision with root package name */
    private static z2.b f25669w = new c();

    /* renamed from: x, reason: collision with root package name */
    private static r1 f25670x = new r1();

    /* renamed from: y, reason: collision with root package name */
    private static j3 f25671y = new k3();

    /* renamed from: z, reason: collision with root package name */
    private static w2 f25672z = new w2();
    private static g3 A = new g3(f25667u);
    private static h3 B = new h3(f25672z, f25667u);
    private static x3 C = new k4();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                w3.p1();
            } catch (JSONException e10) {
                w3.b(w.FATAL, "FATAL Error registering device!", e10);
            }
        }
    }

    public interface a0 {
        void remoteNotificationReceived(Context context, p2 p2Var);
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f25673a;

        b(JSONObject jSONObject, t tVar) {
            this.f25673a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            w3.f25667u.b("Running sendTags() operation from pending task queue.");
            w3.D1(this.f25673a, null);
        }
    }

    public interface b0 {
        void a(r2 r2Var);
    }

    class c implements z2.b {
        c() {
        }

        @Override // com.onesignal.z2.b
        public void a(List list) {
            if (w3.G == null) {
                w3.a(w.WARN, "OneSignal onSessionEnding called before init!");
            }
            if (w3.G != null) {
                w3.G.e();
            }
            w3.d0().g(list);
        }
    }

    enum c0 {
        PERMISSION_GRANTED,
        PERMISSION_DENIED,
        LOCATION_PERMISSIONS_MISSING_MANIFEST,
        ERROR
    }

    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f25679a;

        d(JSONObject jSONObject, t tVar) {
            this.f25679a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object opt;
            if (this.f25679a == null) {
                w3.f25667u.c("Attempted to send null tags");
                return;
            }
            JSONObject jSONObject = m4.h(false).f25289b;
            JSONObject jSONObject2 = new JSONObject();
            Iterator<String> keys = this.f25679a.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    opt = this.f25679a.opt(next);
                } catch (Throwable unused) {
                }
                if (!(opt instanceof JSONArray) && !(opt instanceof JSONObject)) {
                    if (!this.f25679a.isNull(next) && !"".equals(opt)) {
                        jSONObject2.put(next, opt.toString());
                    }
                    if (jSONObject != null && jSONObject.has(next)) {
                        jSONObject2.put(next, "");
                    }
                }
                w3.a(w.ERROR, "Omitting key '" + next + "'! sendTags DO NOT supported nested values!");
            }
            if (jSONObject2.toString().equals("{}")) {
                w3.f25667u.b("Send tags ended successfully");
                return;
            }
            w3.f25667u.b("Available tags to send: " + jSONObject2.toString());
            m4.q(jSONObject2, null);
        }
    }

    public interface d0 {
        void a(boolean z10);
    }

    class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f25680a;

        e(x xVar) {
            this.f25680a = xVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            w3.f25667u.b("Running getTags() operation from pending queue.");
            w3.y0(this.f25680a);
        }
    }

    public static class e0 {

        /* renamed from: a, reason: collision with root package name */
        private String f25681a;

        /* renamed from: b, reason: collision with root package name */
        private int f25682b;

        e0(int i10, String str) {
            this.f25681a = str;
            this.f25682b = i10;
        }
    }

    class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f25683a;

        f(x xVar) {
            this.f25683a = xVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (w3.V) {
                try {
                    w3.V.add(this.f25683a);
                    if (w3.V.size() > 1) {
                        return;
                    }
                    w3.t1();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObject;
            j5.e h10 = m4.h(!w3.P);
            if (h10.f25288a) {
                boolean unused = w3.P = true;
            }
            synchronized (w3.V) {
                try {
                    Iterator it = w3.V.iterator();
                    while (it.hasNext()) {
                        x xVar = (x) it.next();
                        if (h10.f25289b != null && !h10.toString().equals("{}")) {
                            jSONObject = h10.f25289b;
                            xVar.a(jSONObject);
                        }
                        jSONObject = null;
                        xVar.a(jSONObject);
                    }
                    w3.V.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    class h implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ o2 f25684a;

        h(o2 o2Var) {
            this.f25684a = o2Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            w3.f25660n.a(this.f25684a);
        }
    }

    class i extends j4.g {
        i() {
        }

        @Override // com.onesignal.j4.g
        void a(int i10, String str, Throwable th) {
            w3.X0("sending Notification Opened Failed", i10, th, str);
        }
    }

    class j implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ z f25685a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f25686b;

        j(z zVar, boolean z10) {
            this.f25685a = zVar;
            this.f25686b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            w3.f25667u.b("Running promptLocation() operation from pending queue.");
            w3.j1(this.f25685a, this.f25686b);
        }
    }

    class k {
        k() {
        }
    }

    class l extends f0.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ z f25687a;

        l(z zVar) {
            this.f25687a = zVar;
        }

        @Override // com.onesignal.f0.b
        public void a(f0.d dVar) {
            if (w3.P1("promptLocation()") || dVar == null) {
                return;
            }
            m4.w(dVar);
        }

        @Override // com.onesignal.f0.e
        void b(c0 c0Var) {
            super.b(c0Var);
            z zVar = this.f25687a;
            if (zVar != null) {
                zVar.a(c0Var);
            }
        }

        @Override // com.onesignal.f0.b
        public f0.f getType() {
            return f0.f.PROMPT_LOCATION;
        }
    }

    class m implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f25688a;

        m(int i10) {
            this.f25688a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            w3.f25667u.b("Running removeNotification() operation from pending queue.");
            w3.r1(this.f25688a);
        }
    }

    class n implements f0.b {
        n() {
        }

        @Override // com.onesignal.f0.b
        public void a(f0.d dVar) {
            f0.d unused = w3.S = dVar;
            boolean unused2 = w3.O = true;
            w3.o1();
        }

        @Override // com.onesignal.f0.b
        public f0.f getType() {
            return f0.f.STARTUP;
        }
    }

    class o implements n4.a {
        o() {
        }

        @Override // com.onesignal.n4.a
        public void a(String str, int i10) {
            w3.f25667u.b("registerForPushToken completed with id: " + str + " status: " + i10);
            if (i10 >= 1 ? w3.k1(w3.f25656k) : !(m4.e() != null || (w3.f25656k != 1 && !w3.k1(w3.f25656k)))) {
                int unused = w3.f25656k = i10;
            }
            String unused2 = w3.L = str;
            boolean unused3 = w3.N = true;
            w3.V(w3.f25638b).i(str);
            w3.o1();
        }
    }

    class p implements i4.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f25689a;

        p(boolean z10) {
            this.f25689a = z10;
        }

        @Override // com.onesignal.i4.c
        public void a(i4.f fVar) {
            boolean unused = w3.R = false;
            String str = fVar.f25209a;
            if (str != null) {
                w3.f25644e = str;
            }
            w3.f25672z.q(fVar, w3.E, w3.D, w3.f25667u);
            w3.f1();
            y0.f(w3.f25638b, fVar.f25213e);
            if (this.f25689a) {
                w3.n1();
            }
        }
    }

    class q implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f25690a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25691b;

        q(w wVar, String str) {
            this.f25690a = wVar;
            this.f25691b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (w3.R() != null) {
                new AlertDialog.Builder(w3.R()).setTitle(this.f25690a.toString()).setMessage(this.f25691b).show();
            }
        }
    }

    class r implements Runnable {
        r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w3.f25667u.b("Running onAppLostFocus() operation from a pending task queue.");
            w3.D();
        }
    }

    public enum s {
        NOTIFICATION_CLICK,
        APP_OPEN,
        APP_CLOSE;

        public boolean a() {
            return equals(APP_CLOSE);
        }

        public boolean b() {
            return equals(APP_OPEN);
        }

        public boolean c() {
            return equals(NOTIFICATION_CLICK);
        }
    }

    public interface t {
        void a(e0 e0Var);
    }

    interface u {
        void a(s sVar);
    }

    private static class v {

        /* renamed from: a, reason: collision with root package name */
        JSONArray f25696a;

        /* renamed from: b, reason: collision with root package name */
        boolean f25697b;

        /* renamed from: c, reason: collision with root package name */
        j4.g f25698c;

        v(JSONArray jSONArray) {
            this.f25696a = jSONArray;
        }
    }

    public enum w {
        NONE,
        FATAL,
        ERROR,
        WARN,
        INFO,
        DEBUG,
        VERBOSE
    }

    public interface x {
        void a(JSONObject jSONObject);
    }

    public interface y {
        void a(o2 o2Var);
    }

    interface z {
        void a(c0 c0Var);
    }

    static {
        b3 b3Var = new b3();
        D = b3Var;
        e7.f fVar = new e7.f(b3Var, f25667u, f25671y);
        E = fVar;
        F = new z2(f25669w, fVar, f25667u);
        J = new k();
        K = "native";
        M = new OSUtils();
        T = new ArrayList();
        U = new HashSet();
        V = new ArrayList();
    }

    static void A(String str) {
        s sVar = s.NOTIFICATION_CLICK;
        f25663q = sVar;
        F.j(sVar, str);
    }

    private static String A0() {
        ZoneId systemDefault;
        String id2;
        if (Build.VERSION.SDK_INT < 26) {
            return TimeZone.getDefault().getID();
        }
        systemDefault = ZoneId.systemDefault();
        id2 = systemDefault.getId();
        return id2;
    }

    static void A1(List list) {
        s2 s2Var = G;
        if (s2Var == null || f25642d == null) {
            a(w.ERROR, "Make sure OneSignal.init is called first");
        } else {
            s2Var.m(list);
        }
    }

    static boolean B() {
        if (f25672z.t()) {
            return OSUtils.a(f25638b);
        }
        return true;
    }

    private static int B0() {
        TimeZone timeZone = Calendar.getInstance().getTimeZone();
        int rawOffset = timeZone.getRawOffset();
        if (timeZone.inDaylightTime(new Date())) {
            rawOffset += timeZone.getDSTSavings();
        }
        return rawOffset / 1000;
    }

    static void B1(JSONArray jSONArray, boolean z10, j4.g gVar) {
        if (P1("sendPurchases()")) {
            return;
        }
        if (C0() == null) {
            v vVar = new v(jSONArray);
            f25655j0 = vVar;
            vVar.f25697b = z10;
            vVar.f25698c = gVar;
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("app_id", r0());
            if (z10) {
                jSONObject.put("existing", true);
            }
            jSONObject.put("purchases", jSONArray);
            m4.p(jSONObject, gVar);
        } catch (Throwable th) {
            b(w.ERROR, "Failed to generate JSON for sendPurchases.", th);
        }
    }

    static boolean C(w wVar) {
        return wVar.compareTo(f25646f) < 1 || wVar.compareTo(f25648g) < 1;
    }

    static String C0() {
        Context context;
        if (f25650h == null && (context = f25638b) != null) {
            f25650h = t0(context);
        }
        return f25650h;
    }

    public static void C1(JSONObject jSONObject) {
        D1(jSONObject, null);
    }

    static void D() {
        if (f25662p) {
            return;
        }
        y4 y4Var = f25665s;
        if (y4Var != null) {
            y4Var.c();
        }
        d0().a();
        z1();
    }

    private static void D0(Context context) {
        com.onesignal.a b10 = com.onesignal.b.b();
        boolean z10 = context instanceof Activity;
        boolean z11 = R() == null;
        F1(!z11 || z10);
        f25667u.b("OneSignal handleActivityLifecycleHandler inForeground: " + f25662p);
        if (!f25662p) {
            if (b10 != null) {
                b10.s(true);
                return;
            }
            return;
        }
        if (z11 && z10 && b10 != null) {
            b10.r((Activity) context);
            b10.s(true);
        }
        OSNotificationRestoreWorkManager.c(context, false);
        d0().b();
    }

    public static void D1(JSONObject jSONObject, t tVar) {
        if (B.g("sendTags()")) {
            f25667u.c("Waiting for remote params. Moving sendTags() operation to a pending task queue.");
            B.c(new b(jSONObject, tVar));
        } else {
            if (P1("sendTags()")) {
                return;
            }
            d dVar = new d(jSONObject, tVar);
            if (!B.e()) {
                dVar.run();
            } else {
                f25667u.b("Sending sendTags() operation to pending task queue.");
                B.c(dVar);
            }
        }
    }

    static void E(s sVar) {
        Iterator it = new ArrayList(f25636a).iterator();
        while (it.hasNext()) {
            ((u) it.next()).a(sVar);
        }
    }

    private static void E0() {
        try {
            Class.forName("com.amazon.device.iap.PurchasingListener");
            f25665s = new y4(f25638b);
        } catch (ClassNotFoundException unused) {
        }
    }

    public static void E1(String str) {
        if (str == null || str.isEmpty()) {
            f25667u.d("setAppId called with id: " + str + ", ignoring!");
            return;
        }
        if (!str.equals(f25642d)) {
            f25661o = false;
            f25667u.h("setAppId called with id: " + str + " changing id from: " + f25642d);
        }
        f25642d = str;
        if (f25638b == null) {
            f25667u.d("appId set, but please call initWithContext(appContext) with Application context to complete OneSignal init!");
        } else {
            WeakReference weakReference = f25640c;
            N0((weakReference == null || weakReference.get() == null) ? f25638b : (Context) f25640c.get());
        }
    }

    public static void F(JSONArray jSONArray, t tVar) {
        if (P1("deleteTags()")) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                jSONObject.put(jSONArray.getString(i10), "");
            }
            D1(jSONObject, tVar);
        } catch (Throwable th) {
            b(w.ERROR, "Failed to generate JSON for deleteTags.", th);
        }
    }

    private static void F0() {
        String r02 = r0();
        if (r02 == null) {
            a(w.DEBUG, "App id set for first time:  " + f25642d);
            com.onesignal.j.d(0, f25638b);
            v1(f25642d);
            return;
        }
        if (r02.equals(f25642d)) {
            return;
        }
        a(w.DEBUG, "App id has changed:\nFrom: " + r02 + "\n To: " + f25642d + "\nClearing the user id, app state, and remoteParams as they are no longer valid");
        v1(f25642d);
        m4.o();
        f25672z.a();
    }

    static void F1(boolean z10) {
        f25662p = z10;
    }

    private static void G() {
        if (Q1()) {
            f25667u.b("Starting new session with appEntryState: " + P());
            m4.r();
            j0().e();
            F.m(P());
            e0().n0();
            G1(f25671y.getCurrentTimeMillis());
        } else if (R0()) {
            f25667u.b("Continue on same session with appEntryState: " + P());
            F.c(P());
        }
        e0().T();
        if (!f25662p && M0()) {
            f25667u.b("doSessionInit on background with already registered user");
        }
        T1();
    }

    static void G0() {
    }

    static void G1(long j10) {
        f25667u.b("Last session time set to: " + j10);
        h4.l(h4.f25168a, "OS_LAST_SESSION_TIME", j10);
    }

    private static void H() {
        Iterator it = T.iterator();
        while (it.hasNext()) {
            u1((JSONArray) it.next());
        }
        T.clear();
    }

    static void H0(Activity activity, JSONArray jSONArray, String str) {
        if (P1(null)) {
            return;
        }
        a1(activity, jSONArray);
        if (f25666t != null && c0()) {
            f25666t.g(O(jSONArray));
        }
        if (O1(activity, jSONArray)) {
            A(str);
        }
        h1(activity, jSONArray);
        u1(jSONArray);
    }

    public static void H1(w wVar, w wVar2) {
        f25648g = wVar;
        f25646f = wVar2;
    }

    static void I() {
    }

    static void I0(k2 k2Var) {
        try {
            JSONObject jSONObject = new JSONObject(k2Var.e().toString());
            jSONObject.put("androidNotificationId", k2Var.a());
            o2 O2 = O(j0.g(jSONObject));
            if (f25666t == null || !c0()) {
                return;
            }
            f25666t.h(O2);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public static void I1(y yVar) {
        f25660n = yVar;
        if (!f25661o || yVar == null) {
            return;
        }
        H();
    }

    static void J() {
    }

    static void J0() {
    }

    static void J1(a0 a0Var) {
        if (f25659m == null) {
            f25659m = a0Var;
        }
    }

    static void K(h2 h2Var) {
        g1(w.INFO, "Fire notificationWillShowInForegroundHandler");
        p2 c10 = h2Var.c();
        try {
            throw null;
        } catch (Throwable th) {
            g1(w.ERROR, "Exception thrown while notification was being processed for display by notificationWillShowInForegroundHandler, showing notification in foreground!");
            c10.b(c10.c());
            throw th;
        }
    }

    static boolean K0() {
        return !TextUtils.isEmpty(f25652i);
    }

    public static void K1(boolean z10) {
        if (n0().f()) {
            f25667u.d("setRequiresUserPrivacyConsent already called by remote params!, ignoring user set");
        } else if (!s1() || z10) {
            n0().o(z10);
        } else {
            a(w.ERROR, "Cannot change requiresUserPrivacyConsent() from TRUE to FALSE");
        }
    }

    private static void L(o2 o2Var) {
        OSUtils.S(new h(o2Var));
    }

    static boolean L0() {
        return !TextUtils.isEmpty(f25654j);
    }

    private static void L1(boolean z10) {
        com.onesignal.b.c((Application) f25638b);
        if (z10) {
            f25658l = new g7.a(D);
            h4.o();
            d4 W2 = W();
            i2 i2Var = new i2(W2, f25667u);
            I = i2Var;
            i2Var.h();
            e0().D();
            if (H == null) {
                H = new h7.d(f25667u, C, W2, D);
            }
            F.g();
            j0().d();
        }
    }

    static void M() {
    }

    static boolean M0() {
        return C0() != null;
    }

    private static void M1(Context context) {
        try {
            String string = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString("com.onesignal.PrivacyConsent");
            if (string != null) {
                K1("ENABLE".equalsIgnoreCase(string));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    static void N(JSONObject jSONObject) {
    }

    private static synchronized void N0(Context context) {
        e2 e2Var;
        String str;
        synchronized (w3.class) {
            try {
                f25667u.h("Starting OneSignal initialization!");
                h2.h(f25638b);
                if (!s1() && f25672z.k()) {
                    int i10 = f25656k;
                    if (i10 == Integer.MAX_VALUE) {
                        i10 = M.A(f25638b, f25642d);
                    }
                    f25656k = i10;
                    if (V0()) {
                        return;
                    }
                    if (f25661o) {
                        if (f25660n != null) {
                            H();
                        }
                        f25667u.b("OneSignal SDK initialization already completed.");
                        return;
                    }
                    D0(context);
                    f25640c = null;
                    m4.k();
                    F0();
                    E0();
                    OSPermissionChangedInternalObserver.b(T(f25638b));
                    G();
                    if (f25660n != null) {
                        H();
                    }
                    if (a5.a(f25638b)) {
                        f25664r = new a5(f25638b);
                    }
                    if (z4.a()) {
                        f25666t = new z4(f25638b);
                    }
                    f25661o = true;
                    a(w.VERBOSE, "OneSignal SDK initialization done.");
                    j0().q();
                    B.f();
                    return;
                }
                if (f25672z.k()) {
                    e2Var = f25667u;
                    str = "OneSignal SDK initialization delayed, waiting for privacy consent to be set.";
                } else {
                    e2Var = f25667u;
                    str = "OneSignal SDK initialization delayed, waiting for remote params.";
                }
                e2Var.h(str);
                W = new com.onesignal.p(f25638b, f25642d);
                String str2 = f25642d;
                f25642d = null;
                if (str2 != null && context != null) {
                    Y0(str2, C0(), false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static boolean N1(k2 k2Var) {
        w wVar;
        String str;
        if (R0()) {
            wVar = w.INFO;
            str = "No NotificationWillShowInForegroundHandler setup, show notification";
        } else {
            wVar = w.INFO;
            str = "App is in background, show notification";
        }
        g1(wVar, str);
        return false;
    }

    private static o2 O(JSONArray jSONArray) {
        int length = jSONArray.length();
        int optInt = jSONArray.optJSONObject(0).optInt("androidNotificationId");
        ArrayList arrayList = new ArrayList();
        boolean z10 = true;
        String str = null;
        JSONObject jSONObject = null;
        for (int i10 = 0; i10 < length; i10++) {
            try {
                jSONObject = jSONArray.getJSONObject(i10);
                if (str == null && jSONObject.has("actionId")) {
                    str = jSONObject.optString("actionId", null);
                }
                if (z10) {
                    z10 = false;
                } else {
                    arrayList.add(new f2(jSONObject));
                }
            } catch (Throwable th) {
                b(w.ERROR, "Error parsing JSON item " + i10 + com.medallia.digital.mobilesdk.o2.f23978c + length + " for callback.", th);
            }
        }
        return new o2(new f2(arrayList, jSONObject, optInt), new g2(str != null ? g2.a.ActionTaken : g2.a.Opened, str));
    }

    public static void O0(Context context) {
        if (context == null) {
            f25667u.d("initWithContext called with null context, ignoring!");
            return;
        }
        if (context instanceof Activity) {
            f25640c = new WeakReference((Activity) context);
        }
        boolean z10 = f25638b == null;
        f25638b = context.getApplicationContext();
        L1(z10);
        M1(f25638b);
        if (f25642d != null) {
            f25667u.h("initWithContext called with: " + context);
            N0(context);
            return;
        }
        String r02 = r0();
        if (r02 == null) {
            f25667u.d("appContext set, but please call setAppId(appId) with a valid appId to complete OneSignal init!");
            return;
        }
        f25667u.h("appContext set and cached app id found, calling setAppId with: " + r02);
        E1(r02);
    }

    private static boolean O1(Activity activity, JSONArray jSONArray) {
        if (f25662p) {
            return false;
        }
        try {
            return new n2(activity, jSONArray.getJSONObject(0)).a();
        } catch (JSONException e10) {
            e10.printStackTrace();
            return true;
        }
    }

    static s P() {
        return f25663q;
    }

    private static void P0() {
        ArrayList arrayList = V;
        synchronized (arrayList) {
            try {
                if (arrayList.size() == 0) {
                    return;
                }
                new Thread(new g(), "OS_GETTAGS_CALLBACK").start();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static boolean P1(String str) {
        if (!s1()) {
            return false;
        }
        if (str == null) {
            return true;
        }
        a(w.WARN, "Method " + str + " was called before the user provided privacy consent. Your application is set to require the user's privacy consent before the OneSignal SDK can be initialized. Please ensure the user has provided consent before calling this method. You can check the latest OneSignal consent status by calling OneSignal.userProvidedPrivacyConsent()");
        return true;
    }

    static boolean Q() {
        return f25672z.b();
    }

    static boolean Q0() {
        return f25661o && R0();
    }

    private static boolean Q1() {
        return R0() && U0();
    }

    static Activity R() {
        com.onesignal.a b10 = com.onesignal.b.b();
        if (b10 != null) {
            return b10.d();
        }
        return null;
    }

    static boolean R0() {
        return f25662p;
    }

    static void R1(boolean z10) {
        f25667u.b("OneSignal startLocationShared: " + z10);
        n0().n(z10);
        if (z10) {
            return;
        }
        f25667u.b("OneSignal is shareLocation set false, clearing last location!");
        m4.a();
    }

    private static k1 S(Context context) {
        if (context == null) {
            return null;
        }
        if (f25643d0 == null) {
            k1 k1Var = new k1(false);
            f25643d0 = k1Var;
            k1Var.c().b(new OSEmailSubscriptionChangedInternalObserver());
        }
        return f25643d0;
    }

    static boolean S0() {
        return f25661o;
    }

    private static void S1() {
        f0.g(f25638b, false, false, new n());
    }

    private static t2 T(Context context) {
        if (context == null) {
            return null;
        }
        if (X == null) {
            t2 t2Var = new t2(false);
            X = t2Var;
            t2Var.b().b(new OSPermissionChangedInternalObserver());
        }
        return X;
    }

    public static boolean T0() {
        return f25672z.h();
    }

    private static void T1() {
        if (Q) {
            return;
        }
        Q = true;
        if (f25662p && m4.g()) {
            O = false;
        }
        S1();
        N = false;
        if (o0() != null) {
            n1();
        } else {
            Y0(f25642d, C0(), true);
        }
    }

    private static x2 U(Context context) {
        if (context == null) {
            return null;
        }
        if (f25649g0 == null) {
            x2 x2Var = new x2(false);
            f25649g0 = x2Var;
            x2Var.a().b(new OSSMSSubscriptionChangedInternalObserver());
        }
        return f25649g0;
    }

    private static boolean U0() {
        long currentTimeMillis = z0().getCurrentTimeMillis();
        long f02 = f0();
        long j10 = currentTimeMillis - f02;
        f25667u.b("isPastOnSessionTime currentTimeMillis: " + currentTimeMillis + " lastSessionTime: " + f02 + " difference: " + j10);
        return j10 >= 30000;
    }

    static void U1(String str) {
        w1(str);
        S(f25638b).f(str);
        try {
            m4.x(new JSONObject().put("parent_player_id", str));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static OSSubscriptionState V(Context context) {
        if (context == null) {
            return null;
        }
        if (f25637a0 == null) {
            f25637a0 = new OSSubscriptionState(false, T(context).a());
            T(context).b().a(f25637a0);
            f25637a0.b().b(new OSSubscriptionChangedInternalObserver());
        }
        return f25637a0;
    }

    private static boolean V0() {
        return f25656k == -999;
    }

    static void V1(String str) {
        x1(str);
        U(f25638b).f(str);
    }

    static d4 W() {
        return d4.g(f25638b);
    }

    static boolean W0() {
        return f25672z.i();
    }

    static void W1(String str) {
        y1(str);
        P0();
        V(f25638b).j(str);
        v vVar = f25655j0;
        if (vVar != null) {
            B1(vVar.f25696a, vVar.f25697b, vVar.f25698c);
            f25655j0 = null;
        }
        m4.n();
    }

    static d4 X(Context context) {
        return d4.g(context);
    }

    static void X0(String str, int i10, Throwable th, String str2) {
        String str3;
        if (str2 == null || !C(w.INFO)) {
            str3 = "";
        } else {
            str3 = IOUtils.LINE_SEPARATOR_UNIX + str2 + IOUtils.LINE_SEPARATOR_UNIX;
        }
        b(w.WARN, "HTTP code: " + i10 + " " + str + str3, th);
    }

    public static boolean X1() {
        return f25672z.e();
    }

    public static h1 Y() {
        Context context = f25638b;
        if (context != null) {
            return new h1(V(context), T(f25638b), S(f25638b), U(f25638b));
        }
        f25667u.c("OneSignal.initWithContext has not been called. Could not get OSDeviceState");
        return null;
    }

    private static void Y0(String str, String str2, boolean z10) {
        if (o0() != null || R) {
            return;
        }
        R = true;
        i4.e(str, str2, new p(z10));
    }

    static boolean Z() {
        return f25672z.g();
    }

    static void Z0(Context context, JSONObject jSONObject, i2.d dVar) {
        if (I == null) {
            I = new i2(X(context), f25667u);
        }
        I.j(jSONObject, dVar);
    }

    static void a(w wVar, String str) {
        b(wVar, str, null);
    }

    static String a0() {
        if (f25652i == null && f25638b != null) {
            f25652i = h4.f(h4.f25168a, "OS_EMAIL_ID", null);
        }
        if (TextUtils.isEmpty(f25652i)) {
            return null;
        }
        return f25652i;
    }

    private static void a1(Context context, JSONArray jSONArray) {
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                String optString = new JSONObject(jSONArray.getJSONObject(i10).optString("custom", null)).optString("i", null);
                if (!U.contains(optString)) {
                    U.add(optString);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("app_id", s0(context));
                    jSONObject.put("player_id", t0(context));
                    jSONObject.put("opened", true);
                    jSONObject.put("device_type", M.e());
                    j4.l("notifications/" + optString, jSONObject, new i());
                }
            } catch (Throwable th) {
                b(w.ERROR, "Failed to generate JSON to send notification opened.", th);
            }
        }
    }

    static void b(w wVar, String str, Throwable th) {
        if (wVar.compareTo(f25648g) < 1) {
            if (wVar == w.VERBOSE) {
                Log.v("OneSignal", str, th);
            } else if (wVar == w.DEBUG) {
                Log.d("OneSignal", str, th);
            } else if (wVar == w.INFO) {
                Log.i("OneSignal", str, th);
            } else if (wVar == w.WARN) {
                Log.w("OneSignal", str, th);
            } else if (wVar == w.ERROR || wVar == w.FATAL) {
                Log.e("OneSignal", str, th);
            }
        }
        if (wVar.compareTo(f25646f) >= 1 || R() == null) {
            return;
        }
        try {
            String str2 = str + IOUtils.LINE_SEPARATOR_UNIX;
            if (th != null) {
                String str3 = str2 + th.getMessage();
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                str2 = str3 + stringWriter.toString();
            }
            OSUtils.S(new q(wVar, str2));
        } catch (Throwable th2) {
            Log.e("OneSignal", "Error showing logging message.", th2);
        }
    }

    static q2 b0() {
        if (f25647f0 == null) {
            f25647f0 = new q2("onOSEmailSubscriptionChanged", true);
        }
        return f25647f0;
    }

    static void b1() {
        w wVar = w.DEBUG;
        a(wVar, "Application on focus");
        F1(true);
        s sVar = f25663q;
        s sVar2 = s.NOTIFICATION_CLICK;
        if (!sVar.equals(sVar2)) {
            E(f25663q);
            if (!f25663q.equals(sVar2)) {
                f25663q = s.APP_OPEN;
            }
        }
        f0.l();
        d1.f25032d.g();
        if (OSUtils.T(f25642d)) {
            return;
        }
        if (f25672z.k()) {
            c1();
        } else {
            a(wVar, "Delay onAppFocus logic due to missing remote params");
            Y0(f25642d, C0(), false);
        }
    }

    static boolean c0() {
        return f25672z.c();
    }

    private static void c1() {
        if (P1("onAppFocus")) {
            return;
        }
        d0().b();
        G();
        a5 a5Var = f25664r;
        if (a5Var != null) {
            a5Var.u();
        }
        OSNotificationRestoreWorkManager.c(f25638b, false);
        m1();
        if (f25666t != null && c0()) {
            f25666t.f();
        }
        e3.q().p(f25638b);
    }

    static com.onesignal.r d0() {
        if (f25668v == null) {
            f25668v = new com.onesignal.r(new m1(), f25667u);
        }
        return f25668v;
    }

    static void d1() {
        a(w.DEBUG, "Application lost focus initDone: " + f25661o);
        F1(false);
        f25663q = s.APP_CLOSE;
        G1(z0().getCurrentTimeMillis());
        f0.l();
        if (f25661o) {
            D();
        } else if (B.g("onAppLostFocus()")) {
            f25667u.c("Waiting for remote params. Moving onAppLostFocus() operation to a pending task queue.");
            B.c(new r());
        }
    }

    static q1 e0() {
        return f25670x.a(W(), A, h0(), w0(), f25658l);
    }

    static void e1() {
        m1();
    }

    private static long f0() {
        return h4.d(h4.f25168a, "OS_LAST_SESSION_TIME", -31000L);
    }

    static void f1() {
        if (l1() || !f25662p) {
            return;
        }
        c1();
    }

    private static OSSubscriptionState g0(Context context) {
        if (context == null) {
            return null;
        }
        if (f25639b0 == null) {
            f25639b0 = new OSSubscriptionState(true, false);
        }
        return f25639b0;
    }

    public static void g1(w wVar, String str) {
        a(wVar, str);
    }

    static e2 h0() {
        return f25667u;
    }

    static void h1(Activity activity, JSONArray jSONArray) {
        try {
            Intent b10 = com.onesignal.w.f25633a.a(activity, jSONArray.getJSONObject(0)).b();
            if (b10 != null) {
                f25667u.g("SDK running startActivity with Intent: " + b10);
                activity.startActivity(b10);
            } else {
                f25667u.g("SDK not showing an Activity automatically due to it's settings.");
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    static String i0(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return null;
        }
        try {
            jSONObject2 = new JSONObject(jSONObject.getString("custom"));
        } catch (JSONException unused) {
            f25667u.b("Not a OneSignal formatted FCM message. No 'custom' field in the JSONObject.");
        }
        if (jSONObject2.has("i")) {
            return jSONObject2.optString("i", null);
        }
        f25667u.b("Not a OneSignal formatted FCM message. No 'i' field in custom.");
        return null;
    }

    public static void i1(boolean z10, d0 d0Var) {
        d1.f25032d.h(z10, d0Var);
    }

    static s2 j0() {
        if (G == null) {
            synchronized (J) {
                try {
                    if (G == null) {
                        if (H == null) {
                            H = new h7.d(f25667u, C, W(), D);
                        }
                        G = new s2(F, H);
                    }
                } finally {
                }
            }
        }
        return G;
    }

    static void j1(z zVar, boolean z10) {
        if (B.g("promptLocation()")) {
            f25667u.c("Waiting for remote params. Moving promptLocation() operation to a pending queue.");
            B.c(new j(zVar, z10));
        } else {
            if (P1("promptLocation()")) {
                return;
            }
            f0.g(f25638b, true, z10, new l(zVar));
        }
    }

    static q2 k0() {
        if (Z == null) {
            Z = new q2("onOSPermissionChanged", true);
        }
        return Z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean k1(int i10) {
        return i10 < -6;
    }

    private static n4 l0() {
        n4 r4Var;
        n4 n4Var = f25657k0;
        if (n4Var != null) {
            return n4Var;
        }
        if (OSUtils.C()) {
            r4Var = new o4();
        } else {
            if (OSUtils.B()) {
                if (OSUtils.r()) {
                    r4Var = m0();
                }
                return f25657k0;
            }
            r4Var = new r4();
        }
        f25657k0 = r4Var;
        return f25657k0;
    }

    private static boolean l1() {
        String a10;
        Context b10;
        if (f25661o) {
            return false;
        }
        com.onesignal.p pVar = W;
        if (pVar == null) {
            a10 = r0();
            b10 = f25638b;
            f25667u.c("Trying to continue OneSignal with null delayed params");
        } else {
            a10 = pVar.a();
            b10 = W.b();
        }
        f25667u.b("reassignDelayedInitParams with appContext: " + f25638b);
        W = null;
        E1(a10);
        if (f25661o) {
            return true;
        }
        if (b10 == null) {
            f25667u.c("Trying to continue OneSignal with null delayed params context");
            return false;
        }
        O0(b10);
        return true;
    }

    private static q4 m0() {
        i4.d dVar = f25672z.d().f25223o;
        return new q4(f25638b, dVar != null ? new q4.a(dVar.f25198a, dVar.f25199b, dVar.f25200c) : null);
    }

    static void m1() {
        T(f25638b).d();
    }

    static w2 n0() {
        return f25672z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n1() {
        l0().a(f25638b, f25644e, new o());
    }

    static i4.f o0() {
        return f25672z.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o1() {
        f25667u.b("registerUser:registerForPushFired:" + N + ", locationFired: " + O + ", remoteParams: " + o0() + ", appId: " + f25642d);
        if (!N || !O || o0() == null || f25642d == null) {
            f25667u.b("registerUser not possible");
        } else {
            new Thread(new a(), "OS_REG_USER").start();
        }
    }

    static String p0() {
        if (f25654j == null && f25638b != null) {
            f25654j = h4.f(h4.f25168a, "PREFS_OS_SMS_ID", null);
        }
        if (TextUtils.isEmpty(f25654j)) {
            return null;
        }
        return f25654j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void p1() {
        f0.d dVar;
        String packageName = f25638b.getPackageName();
        PackageManager packageManager = f25638b.getPackageManager();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("app_id", r0());
        jSONObject.put("device_os", Build.VERSION.RELEASE);
        jSONObject.put("timezone", B0());
        jSONObject.put("timezone_id", A0());
        jSONObject.put("language", f25658l.b());
        jSONObject.put("sdk", "040802");
        jSONObject.put("sdk_type", K);
        jSONObject.put("android_package", packageName);
        jSONObject.put("device_model", Build.MODEL);
        try {
            jSONObject.put("game_version", packageManager.getPackageInfo(packageName, 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        jSONObject.put("net_type", M.i());
        jSONObject.put("carrier", M.d());
        jSONObject.put("rooted", w4.a());
        m4.v(jSONObject, null);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("identifier", L);
        jSONObject2.put("subscribableStatus", f25656k);
        jSONObject2.put("androidPermission", B());
        jSONObject2.put("device_type", M.e());
        m4.x(jSONObject2);
        if (T0() && (dVar = S) != null) {
            m4.w(dVar);
        }
        f25667u.b("registerUserTask calling readyToUpdate");
        m4.m(true);
        Q = false;
    }

    static q2 q0() {
        if (f25653i0 == null) {
            f25653i0 = new q2("onSMSSubscriptionChanged", true);
        }
        return f25653i0;
    }

    static void q1(u uVar) {
        f25636a.remove(uVar);
    }

    static String r0() {
        return s0(f25638b);
    }

    public static void r1(int i10) {
        if (B.g("removeNotification()") || I == null) {
            f25667u.c("Waiting for remote params. Moving removeNotification() operation to a pending queue.");
            B.c(new m(i10));
        } else {
            if (P1("removeNotification()")) {
                return;
            }
            I.k(i10, new WeakReference(f25638b));
        }
    }

    private static String s0(Context context) {
        if (context == null) {
            return null;
        }
        return h4.f(h4.f25168a, "GT_APP_ID", null);
    }

    public static boolean s1() {
        return f25638b == null || (W0() && !X1());
    }

    private static String t0(Context context) {
        if (context == null) {
            return null;
        }
        return h4.f(h4.f25168a, "GT_PLAYER_ID", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void t1() {
        if (C0() == null) {
            f25667u.d("getTags called under a null user!");
        } else {
            P0();
        }
    }

    public static String u0() {
        return "040802";
    }

    private static void u1(JSONArray jSONArray) {
        if (f25660n == null) {
            T.add(jSONArray);
            return;
        }
        o2 O2 = O(jSONArray);
        x(O2, f25663q);
        L(O2);
    }

    static z2 v0() {
        return F;
    }

    private static void v1(String str) {
        if (f25638b == null) {
            return;
        }
        h4.m(h4.f25168a, "GT_APP_ID", str);
    }

    static a3 w0() {
        return D;
    }

    static void w1(String str) {
        f25652i = str;
        if (f25638b == null) {
            return;
        }
        h4.m(h4.f25168a, "OS_EMAIL_ID", "".equals(f25652i) ? null : f25652i);
    }

    static void x(u uVar, s sVar) {
        if (sVar.equals(s.NOTIFICATION_CLICK)) {
            return;
        }
        f25636a.add(uVar);
    }

    static q2 x0() {
        if (f25641c0 == null) {
            f25641c0 = new q2("onOSSubscriptionChanged", true);
        }
        return f25641c0;
    }

    static void x1(String str) {
        f25654j = str;
        if (f25638b == null) {
            return;
        }
        h4.m(h4.f25168a, "PREFS_OS_SMS_ID", "".equals(f25654j) ? null : f25654j);
    }

    static void y(JSONObject jSONObject) {
        try {
            jSONObject.put("net_type", M.i());
        } catch (Throwable unused) {
        }
    }

    public static void y0(x xVar) {
        if (B.g("getTags()")) {
            f25667u.c("Waiting for remote params. Moving getTags() operation to a pending queue.");
            B.c(new e(xVar));
        } else {
            if (P1("getTags()")) {
                return;
            }
            if (xVar == null) {
                f25667u.c("getTags called with null GetTagsHandler!");
            } else {
                new Thread(new f(xVar), "OS_GETTAGS").start();
            }
        }
    }

    static void y1(String str) {
        f25650h = str;
        if (f25638b == null) {
            return;
        }
        h4.m(h4.f25168a, "GT_PLAYER_ID", f25650h);
    }

    public static void z(c3 c3Var) {
        if (f25638b == null) {
            f25667u.c("OneSignal.initWithContext has not been called. Could not add subscription observer");
            return;
        }
        x0().a(c3Var);
        if (V(f25638b).a(g0(f25638b))) {
            OSSubscriptionChangedInternalObserver.a(V(f25638b));
        }
    }

    static j3 z0() {
        return f25671y;
    }

    private static boolean z1() {
        boolean l10 = m4.l();
        f25667u.b("OneSignal scheduleSyncService unsyncedChanges: " + l10);
        if (l10) {
            e3.q().s(f25638b);
        }
        boolean m10 = f0.m(f25638b);
        f25667u.b("OneSignal scheduleSyncService locationScheduled: " + m10);
        return m10 || l10;
    }
}
