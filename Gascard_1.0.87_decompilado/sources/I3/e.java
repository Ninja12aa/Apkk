package I3;

import O2.AbstractC0291n6;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Log;
import b3.o;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import n.H0;
import org.json.JSONException;
import org.json.JSONObject;
import q2.C1567k;
import v2.v;
import w3.m;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements f {

    /* renamed from: m, reason: collision with root package name */
    public static final Object f1484m = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final t3.f f1485a;

    /* renamed from: b, reason: collision with root package name */
    public final K3.c f1486b;

    /* renamed from: c, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f1487c;

    /* renamed from: d, reason: collision with root package name */
    public final l f1488d;

    /* renamed from: e, reason: collision with root package name */
    public final m f1489e;

    /* renamed from: f, reason: collision with root package name */
    public final j f1490f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f1491g;

    /* renamed from: h, reason: collision with root package name */
    public final ExecutorService f1492h;

    /* renamed from: i, reason: collision with root package name */
    public final x3.j f1493i;
    public String j;

    /* renamed from: k, reason: collision with root package name */
    public final HashSet f1494k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f1495l;

    static {
        new AtomicInteger(1);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [io.sentry.util.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [I3.j, java.lang.Object] */
    public e(t3.f fVar, H3.a aVar, ExecutorService executorService, x3.j jVar) {
        fVar.a();
        K3.c cVar = new K3.c(fVar.f13051a, aVar);
        io.sentry.internal.debugmeta.b bVar = new io.sentry.internal.debugmeta.b(fVar);
        if (io.sentry.util.g.f10401L == null) {
            io.sentry.util.g.f10401L = new Object();
        }
        io.sentry.util.g gVar = io.sentry.util.g.f10401L;
        if (l.f1503d == null) {
            l.f1503d = new l(gVar);
        }
        l lVar = l.f1503d;
        m mVar = new m(new b(0, fVar));
        ?? obj = new Object();
        this.f1491g = new Object();
        this.f1494k = new HashSet();
        this.f1495l = new ArrayList();
        this.f1485a = fVar;
        this.f1486b = cVar;
        this.f1487c = bVar;
        this.f1488d = lVar;
        this.f1489e = mVar;
        this.f1490f = obj;
        this.f1492h = executorService;
        this.f1493i = jVar;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0024 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #1 {all -> 0x003d, blocks: (B:6:0x000e, B:8:0x001a, B:13:0x0024), top: B:5:0x000e, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041 A[Catch: all -> 0x0045, TRY_ENTER, TryCatch #0 {all -> 0x0045, blocks: (B:4:0x0003, B:16:0x0041, B:17:0x0047, B:24:0x0059, B:25:0x005c, B:6:0x000e, B:8:0x001a, B:13:0x0024), top: B:3:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        J3.a O6;
        boolean z3;
        synchronized (f1484m) {
            try {
                t3.f fVar = this.f1485a;
                fVar.a();
                io.sentry.internal.debugmeta.b b6 = io.sentry.internal.debugmeta.b.b(fVar.f13051a);
                try {
                    O6 = this.f1487c.O();
                    J3.c cVar = O6.f1570b;
                    if (cVar != J3.c.NOT_GENERATED && cVar != J3.c.ATTEMPT_MIGRATION) {
                        z3 = false;
                        if (z3) {
                            String f2 = f(O6);
                            io.sentry.internal.debugmeta.b bVar = this.f1487c;
                            H0 a6 = O6.a();
                            a6.f11847H = f2;
                            a6.o(J3.c.UNREGISTERED);
                            O6 = a6.c();
                            bVar.K(O6);
                        }
                        if (b6 != null) {
                            b6.P();
                        }
                    }
                    z3 = true;
                    if (z3) {
                    }
                    if (b6 != null) {
                    }
                } catch (Throwable th) {
                    if (b6 != null) {
                        b6.P();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        i(O6);
        this.f1493i.execute(new c(this, 2));
    }

    public final J3.a b(J3.a aVar) {
        int responseCode;
        boolean z3;
        K3.b f2;
        K3.c cVar = this.f1486b;
        t3.f fVar = this.f1485a;
        fVar.a();
        String str = fVar.f13053c.f13060a;
        String str2 = aVar.f1569a;
        t3.f fVar2 = this.f1485a;
        fVar2.a();
        String str3 = fVar2.f13053c.f13066g;
        String str4 = aVar.f1572d;
        K3.e eVar = cVar.f1676c;
        if (eVar.a()) {
            URL a6 = K3.c.a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
            for (int i6 = 0; i6 <= 1; i6++) {
                TrafficStats.setThreadStatsTag(32771);
                HttpURLConnection c6 = cVar.c(a6, str);
                try {
                    try {
                        c6.setRequestMethod("POST");
                        c6.addRequestProperty("Authorization", "FIS_v2 " + str4);
                        c6.setDoOutput(true);
                        K3.c.h(c6);
                        responseCode = c6.getResponseCode();
                        eVar.b(responseCode);
                        if (responseCode >= 200 && responseCode < 300) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } finally {
                        c6.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    }
                } catch (IOException | AssertionError unused) {
                }
                if (z3) {
                    f2 = K3.c.f(c6);
                } else {
                    K3.c.b(c6, null, str, str3);
                    if (responseCode != 401 && responseCode != 404) {
                        if (responseCode != 429) {
                            if (responseCode < 500 || responseCode >= 600) {
                                Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                                C1567k a7 = K3.b.a();
                                a7.f12440Q = K3.f.BAD_CONFIG;
                                f2 = a7.f();
                            }
                        } else {
                            throw new g("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                    } else {
                        C1567k a8 = K3.b.a();
                        a8.f12440Q = K3.f.AUTH_ERROR;
                        f2 = a8.f();
                    }
                }
                int i7 = d.f1483b[f2.f1671c.ordinal()];
                if (i7 != 1) {
                    if (i7 != 2) {
                        if (i7 == 3) {
                            synchronized (this) {
                                this.j = null;
                            }
                            H0 a9 = aVar.a();
                            a9.o(J3.c.NOT_GENERATED);
                            return a9.c();
                        }
                        throw new g("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    H0 a10 = aVar.a();
                    a10.f11853Z = "BAD CONFIG";
                    a10.o(J3.c.REGISTER_ERROR);
                    return a10.c();
                }
                String str5 = f2.f1669a;
                long j = f2.f1670b;
                l lVar = this.f1488d;
                lVar.getClass();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                lVar.f1504a.getClass();
                long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                H0 a11 = aVar.a();
                a11.f11849M = str5;
                a11.f11851X = Long.valueOf(j);
                a11.f11852Y = Long.valueOf(seconds);
                return a11.c();
            }
            throw new g("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new g("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final o c() {
        String str;
        e();
        synchronized (this) {
            str = this.j;
        }
        if (str != null) {
            return AbstractC0291n6.e(str);
        }
        b3.j jVar = new b3.j();
        i iVar = new i(jVar);
        synchronized (this.f1491g) {
            this.f1495l.add(iVar);
        }
        o oVar = jVar.f6233a;
        this.f1492h.execute(new c(this, 0));
        return oVar;
    }

    public final o d() {
        e();
        b3.j jVar = new b3.j();
        h hVar = new h(this.f1488d, jVar);
        synchronized (this.f1491g) {
            this.f1495l.add(hVar);
        }
        o oVar = jVar.f6233a;
        this.f1492h.execute(new c(this, 1));
        return oVar;
    }

    public final void e() {
        t3.f fVar = this.f1485a;
        fVar.a();
        v.e(fVar.f13053c.f13061b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        fVar.a();
        v.e(fVar.f13053c.f13066g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        fVar.a();
        v.e(fVar.f13053c.f13060a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        fVar.a();
        String str = fVar.f13053c.f13061b;
        Pattern pattern = l.f1502c;
        v.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        fVar.a();
        v.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", l.f1502c.matcher(fVar.f13053c.f13060a).matches());
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001c, code lost:
    
        if ("[DEFAULT]".equals(r0.f13052b) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String f(J3.a aVar) {
        String string;
        t3.f fVar = this.f1485a;
        fVar.a();
        if (!fVar.f13052b.equals("CHIME_ANDROID_SDK")) {
            t3.f fVar2 = this.f1485a;
            fVar2.a();
        }
        if (aVar.f1570b == J3.c.ATTEMPT_MIGRATION) {
            J3.b bVar = (J3.b) this.f1489e.get();
            synchronized (bVar.f1577a) {
                try {
                    synchronized (bVar.f1577a) {
                        string = bVar.f1577a.getString("|S|id", null);
                    }
                    if (string == null) {
                        string = bVar.a();
                    }
                } finally {
                }
            }
            if (TextUtils.isEmpty(string)) {
                this.f1490f.getClass();
                return j.a();
            }
            return string;
        }
        this.f1490f.getClass();
        return j.a();
    }

    public final J3.a g(J3.a aVar) {
        int responseCode;
        boolean z3;
        K3.a e5;
        String str = aVar.f1569a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            J3.b bVar = (J3.b) this.f1489e.get();
            synchronized (bVar.f1577a) {
                try {
                    String[] strArr = J3.b.f1576c;
                    int i6 = 0;
                    while (true) {
                        if (i6 < 4) {
                            String str3 = strArr[i6];
                            String string = bVar.f1577a.getString("|T|" + bVar.f1578b + "|" + str3, null);
                            if (string != null && !string.isEmpty()) {
                                if (string.startsWith("{")) {
                                    try {
                                        str2 = new JSONObject(string).getString("token");
                                    } catch (JSONException unused) {
                                    }
                                } else {
                                    str2 = string;
                                }
                            } else {
                                i6++;
                            }
                        }
                    }
                } finally {
                }
            }
        }
        K3.c cVar = this.f1486b;
        t3.f fVar = this.f1485a;
        fVar.a();
        String str4 = fVar.f13053c.f13060a;
        String str5 = aVar.f1569a;
        t3.f fVar2 = this.f1485a;
        fVar2.a();
        String str6 = fVar2.f13053c.f13066g;
        t3.f fVar3 = this.f1485a;
        fVar3.a();
        String str7 = fVar3.f13053c.f13061b;
        K3.e eVar = cVar.f1676c;
        if (eVar.a()) {
            URL a6 = K3.c.a("projects/" + str6 + "/installations");
            for (int i7 = 0; i7 <= 1; i7++) {
                TrafficStats.setThreadStatsTag(32769);
                HttpURLConnection c6 = cVar.c(a6, str4);
                try {
                    try {
                        c6.setRequestMethod("POST");
                        c6.setDoOutput(true);
                        if (str2 != null) {
                            c6.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                        }
                        K3.c.g(c6, str5, str7);
                        responseCode = c6.getResponseCode();
                        eVar.b(responseCode);
                        if (responseCode >= 200 && responseCode < 300) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } finally {
                        c6.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    }
                } catch (IOException | AssertionError unused2) {
                }
                if (z3) {
                    e5 = K3.c.e(c6);
                    c6.disconnect();
                    TrafficStats.clearThreadStatsTag();
                } else {
                    K3.c.b(c6, str7, str4, str6);
                    if (responseCode != 429) {
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            K3.a aVar2 = new K3.a(null, null, null, null, K3.d.BAD_CONFIG);
                            c6.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            e5 = aVar2;
                        }
                        c6.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    } else {
                        throw new g("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                }
                int i8 = d.f1482a[e5.f1668e.ordinal()];
                if (i8 != 1) {
                    if (i8 == 2) {
                        H0 a7 = aVar.a();
                        a7.f11853Z = "BAD CONFIG";
                        a7.o(J3.c.REGISTER_ERROR);
                        return a7.c();
                    }
                    throw new g("Firebase Installations Service is unavailable. Please try again later.");
                }
                String str8 = e5.f1665b;
                String str9 = e5.f1666c;
                l lVar = this.f1488d;
                lVar.getClass();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                lVar.f1504a.getClass();
                long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                K3.b bVar2 = e5.f1667d;
                String str10 = bVar2.f1669a;
                long j = bVar2.f1670b;
                H0 a8 = aVar.a();
                a8.f11847H = str8;
                a8.o(J3.c.REGISTERED);
                a8.f11849M = str10;
                a8.f11850Q = str9;
                a8.f11851X = Long.valueOf(j);
                a8.f11852Y = Long.valueOf(seconds);
                return a8.c();
            }
            throw new g("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new g("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void h(Exception exc) {
        synchronized (this.f1491g) {
            try {
                Iterator it = this.f1495l.iterator();
                while (it.hasNext()) {
                    if (((k) it.next()).b(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(J3.a aVar) {
        synchronized (this.f1491g) {
            try {
                Iterator it = this.f1495l.iterator();
                while (it.hasNext()) {
                    if (((k) it.next()).a(aVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
