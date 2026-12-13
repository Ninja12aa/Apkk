package C5;

import A6.m;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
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
import org.apache.tika.metadata.TikaCoreProperties;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class e implements f {
    public static final Object m = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Q4.i f1125a;

    /* renamed from: b, reason: collision with root package name */
    public final E5.c f1126b;

    /* renamed from: c, reason: collision with root package name */
    public final A0.l f1127c;

    /* renamed from: d, reason: collision with root package name */
    public final l f1128d;

    /* renamed from: e, reason: collision with root package name */
    public final Z4.l f1129e;

    /* renamed from: f, reason: collision with root package name */
    public final j f1130f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f1131g;

    /* renamed from: h, reason: collision with root package name */
    public final ExecutorService f1132h;

    /* renamed from: i, reason: collision with root package name */
    public final a5.k f1133i;

    /* renamed from: j, reason: collision with root package name */
    public String f1134j;

    /* renamed from: k, reason: collision with root package name */
    public final HashSet f1135k;
    public final ArrayList l;

    static {
        new AtomicInteger(1);
    }

    public e(Q4.i iVar, B5.b bVar, ExecutorService executorService, a5.k kVar) {
        iVar.b();
        E5.c cVar = new E5.c(iVar.f5448a, bVar);
        A0.l lVar = new A0.l(iVar);
        if (i4.e.f12466b == null) {
            i4.e.f12466b = new i4.e(4);
        }
        i4.e eVar = i4.e.f12466b;
        if (l.f1143d == null) {
            l.f1143d = new l(eVar);
        }
        l lVar2 = l.f1143d;
        Z4.l lVar3 = new Z4.l(new b(iVar, 0));
        j jVar = new j();
        this.f1131g = new Object();
        this.f1135k = new HashSet();
        this.l = new ArrayList();
        this.f1125a = iVar;
        this.f1126b = cVar;
        this.f1127c = lVar;
        this.f1128d = lVar2;
        this.f1129e = lVar3;
        this.f1130f = jVar;
        this.f1132h = executorService;
        this.f1133i = kVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        r3 = h(r2);
        r4 = r6.f1127c;
        r2 = r2.a();
        r2.f1511a = r3;
        r2.f1512b = 3;
        r2 = r2.a();
        r4.P(r2);
     */
    /* JADX WARN: Finally extract failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z8) {
        D5.b a02;
        synchronized (m) {
            try {
                Q4.i iVar = this.f1125a;
                iVar.b();
                A0.l G8 = A0.l.G(iVar.f5448a);
                try {
                    a02 = this.f1127c.a0();
                    int i9 = a02.f1519b;
                    boolean z9 = true;
                    if (i9 != 2 && i9 != 1) {
                        z9 = false;
                    }
                    if (G8 != null) {
                        G8.b0();
                    }
                } catch (Throwable th) {
                    if (G8 != null) {
                        G8.b0();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z8) {
            D5.a a2 = a02.a();
            a2.f1513c = null;
            a02 = a2.a();
        }
        k(a02);
        this.f1133i.execute(new c(this, z8, 1));
    }

    public final D5.b b(D5.b bVar) {
        int responseCode;
        E5.b f9;
        Q4.i iVar = this.f1125a;
        iVar.b();
        String str = iVar.f5450c.f5458a;
        String str2 = bVar.f1518a;
        Q4.i iVar2 = this.f1125a;
        iVar2.b();
        String str3 = iVar2.f5450c.f5464g;
        String str4 = bVar.f1521d;
        E5.c cVar = this.f1126b;
        E5.d dVar = cVar.f2076c;
        if (!dVar.a()) {
            throw new g("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a2 = E5.c.a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        for (int i9 = 0; i9 <= 1; i9++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection c3 = cVar.c(a2, str);
            try {
                try {
                    c3.setRequestMethod("POST");
                    c3.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    c3.setDoOutput(true);
                    E5.c.h(c3);
                    responseCode = c3.getResponseCode();
                    dVar.b(responseCode);
                } catch (Throwable th) {
                    c3.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused) {
            }
            if (responseCode >= 200 && responseCode < 300) {
                f9 = E5.c.f(c3);
            } else {
                E5.c.b(c3, null, str, str3);
                if (responseCode == 401 || responseCode == 404) {
                    D0.k a4 = E5.b.a();
                    a4.f1284a = 3;
                    f9 = a4.e();
                } else {
                    if (responseCode == 429) {
                        throw new g("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        D0.k a6 = E5.b.a();
                        a6.f1284a = 2;
                        f9 = a6.e();
                    }
                    c3.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            }
            c3.disconnect();
            TrafficStats.clearThreadStatsTag();
            int d4 = B.j.d(f9.f2071c);
            if (d4 == 0) {
                l lVar = this.f1128d;
                lVar.getClass();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                lVar.f1144a.getClass();
                long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                D5.a a9 = bVar.a();
                a9.f1513c = f9.f2069a;
                a9.f1515e = Long.valueOf(f9.f2070b);
                a9.f1516f = Long.valueOf(seconds);
                return a9.a();
            }
            if (d4 == 1) {
                D5.a a10 = bVar.a();
                a10.f1517g = "BAD CONFIG";
                a10.f1512b = 5;
                return a10.a();
            }
            if (d4 != 2) {
                throw new g("Firebase Installations Service is unavailable. Please try again later.");
            }
            synchronized (this) {
                this.f1134j = null;
            }
            D5.a a11 = bVar.a();
            a11.f1512b = 2;
            return a11.a();
        }
        throw new g("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final Task c() {
        String str;
        g();
        synchronized (this) {
            str = this.f1134j;
        }
        if (str != null) {
            return Tasks.forResult(str);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        i iVar = new i(taskCompletionSource);
        synchronized (this.f1131g) {
            this.l.add(iVar);
        }
        Task task = taskCompletionSource.getTask();
        this.f1132h.execute(new m(this, 4));
        return task;
    }

    /* JADX WARN: Finally extract failed */
    public final D5.b d() {
        D5.b a02;
        synchronized (m) {
            try {
                Q4.i iVar = this.f1125a;
                iVar.b();
                A0.l G8 = A0.l.G(iVar.f5448a);
                try {
                    a02 = this.f1127c.a0();
                    if (G8 != null) {
                        G8.b0();
                    }
                } catch (Throwable th) {
                    if (G8 != null) {
                        G8.b0();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return a02;
    }

    public final Task e(boolean z8) {
        g();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        h hVar = new h(this.f1128d, taskCompletionSource);
        synchronized (this.f1131g) {
            this.l.add(hVar);
        }
        Task task = taskCompletionSource.getTask();
        this.f1132h.execute(new c(this, z8, 0));
        return task;
    }

    /* JADX WARN: Finally extract failed */
    public final void f(D5.b bVar) {
        synchronized (m) {
            try {
                Q4.i iVar = this.f1125a;
                iVar.b();
                A0.l G8 = A0.l.G(iVar.f5448a);
                try {
                    this.f1127c.P(bVar);
                    if (G8 != null) {
                        G8.b0();
                    }
                } catch (Throwable th) {
                    if (G8 != null) {
                        G8.b0();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void g() {
        Q4.i iVar = this.f1125a;
        iVar.b();
        D.e(iVar.f5450c.f5459b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        iVar.b();
        D.e(iVar.f5450c.f5464g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        iVar.b();
        D.e(iVar.f5450c.f5458a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        iVar.b();
        String str = iVar.f5450c.f5459b;
        Pattern pattern = l.f1142c;
        D.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER));
        iVar.b();
        D.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", l.f1142c.matcher(iVar.f5450c.f5458a).matches());
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001c, code lost:
    
        if ("[DEFAULT]".equals(r0.f5449b) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String h(D5.b bVar) {
        String string;
        Q4.i iVar = this.f1125a;
        iVar.b();
        if (!iVar.f5449b.equals("CHIME_ANDROID_SDK")) {
            Q4.i iVar2 = this.f1125a;
            iVar2.b();
        }
        if (bVar.f1519b == 1) {
            D5.c cVar = (D5.c) this.f1129e.get();
            synchronized (cVar.f1526a) {
                try {
                    synchronized (cVar.f1526a) {
                        string = cVar.f1526a.getString("|S|id", null);
                    }
                    if (string == null) {
                        string = cVar.a();
                    }
                } finally {
                }
            }
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            this.f1130f.getClass();
            return j.a();
        }
        this.f1130f.getClass();
        return j.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [E5.c] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [E5.a] */
    public final D5.b i(D5.b bVar) {
        int responseCode;
        String str = bVar.f1518a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            D5.c cVar = (D5.c) this.f1129e.get();
            synchronized (cVar.f1526a) {
                try {
                    String[] strArr = D5.c.f1525c;
                    int i9 = 0;
                    while (true) {
                        if (i9 < 4) {
                            String str3 = strArr[i9];
                            String string = cVar.f1526a.getString("|T|" + cVar.f1527b + "|" + str3, null);
                            if (string == null || string.isEmpty()) {
                                i9++;
                            } else if (string.startsWith("{")) {
                                try {
                                    str2 = new JSONObject(string).getString("token");
                                } catch (JSONException unused) {
                                }
                            } else {
                                str2 = string;
                            }
                        }
                    }
                } finally {
                }
            }
        }
        E5.c cVar2 = this.f1126b;
        Q4.i iVar = this.f1125a;
        iVar.b();
        String str4 = iVar.f5450c.f5458a;
        String str5 = bVar.f1518a;
        Q4.i iVar2 = this.f1125a;
        iVar2.b();
        String str6 = iVar2.f5450c.f5464g;
        Q4.i iVar3 = this.f1125a;
        iVar3.b();
        String str7 = iVar3.f5450c.f5459b;
        E5.d dVar = cVar2.f2076c;
        if (!dVar.a()) {
            throw new g("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a2 = E5.c.a("projects/" + str6 + "/installations");
        int i10 = 0;
        E5.a aVar = cVar2;
        while (i10 <= 1) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection c3 = aVar.c(a2, str4);
            try {
                try {
                    c3.setRequestMethod("POST");
                    c3.setDoOutput(true);
                    if (str2 != null) {
                        c3.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    E5.c.g(c3, str5, str7);
                    responseCode = c3.getResponseCode();
                    dVar.b(responseCode);
                } catch (IOException | AssertionError unused2) {
                }
                if (responseCode >= 200 && responseCode < 300) {
                    E5.a e9 = E5.c.e(c3);
                    c3.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    aVar = e9;
                } else {
                    try {
                        E5.c.b(c3, str7, str4, str6);
                    } catch (IOException | AssertionError unused3) {
                        c3.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        i10++;
                        aVar = aVar;
                    }
                    if (responseCode == 429) {
                        throw new g("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        E5.a aVar2 = new E5.a(null, null, null, null, 2);
                        c3.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        aVar = aVar2;
                    } else {
                        c3.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        i10++;
                        aVar = aVar;
                    }
                }
                int d4 = B.j.d(aVar.f2068e);
                if (d4 != 0) {
                    if (d4 != 1) {
                        throw new g("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    D5.a a4 = bVar.a();
                    a4.f1517g = "BAD CONFIG";
                    a4.f1512b = 5;
                    return a4.a();
                }
                String str8 = aVar.f2065b;
                String str9 = aVar.f2066c;
                l lVar = this.f1128d;
                lVar.getClass();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                lVar.f1144a.getClass();
                long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                E5.b bVar2 = aVar.f2067d;
                String str10 = bVar2.f2069a;
                long j9 = bVar2.f2070b;
                D5.a a6 = bVar.a();
                a6.f1511a = str8;
                a6.f1512b = 4;
                a6.f1513c = str10;
                a6.f1514d = str9;
                a6.f1515e = Long.valueOf(j9);
                a6.f1516f = Long.valueOf(seconds);
                return a6.a();
            } finally {
                c3.disconnect();
                TrafficStats.clearThreadStatsTag();
            }
        }
        throw new g("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void j(Exception exc) {
        synchronized (this.f1131g) {
            try {
                Iterator it = this.l.iterator();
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

    public final void k(D5.b bVar) {
        synchronized (this.f1131g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((k) it.next()).a(bVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
