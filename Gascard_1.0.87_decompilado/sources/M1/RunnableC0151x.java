package M1;

import M1.AbstractC0138j;
import M1.C0131c;
import M1.H;
import O2.AbstractC0213f8;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Arrays;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;
import o4.C1501b;
import org.json.JSONException;
import org.json.JSONObject;
import t1.C1693A;
import t1.F;
import t1.s;
import t5.p;
import u1.AbstractC1768c;
import u1.C1770e;
import u1.C1776k;
import u1.C1790y;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: M1.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0151x implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f2096H = 1;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Context f2097L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ String f2098M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ String f2099Q;

    public /* synthetic */ RunnableC0151x(Context context, String str, String str2) {
        this.f2097L = context;
        this.f2098M = str;
        this.f2099Q = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C c6;
        boolean z3;
        JSONObject jSONObject;
        final int i6 = 0;
        switch (this.f2096H) {
            case 0:
                String str = this.f2098M;
                Context context = this.f2097L;
                String str2 = this.f2099Q;
                G5.i.f("$applicationId", str);
                JSONObject a6 = AbstractC0152y.a();
                if (a6.length() != 0) {
                    AbstractC0152y.d(str, a6);
                    context.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(str2, a6.toString()).apply();
                    AbstractC0152y.f2103d = Long.valueOf(System.currentTimeMillis());
                }
                AbstractC0152y.e();
                AbstractC0152y.f2100a.set(false);
                return;
            default:
                Context context2 = this.f2097L;
                String str3 = this.f2098M;
                String str4 = this.f2099Q;
                D d6 = D.f1990a;
                SharedPreferences sharedPreferences = context2.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0);
                A a7 = null;
                String string = sharedPreferences.getString(str3, null);
                if (!T.y(string)) {
                    if (string != null) {
                        try {
                            jSONObject = new JSONObject(string);
                        } catch (JSONException unused) {
                            t1.s sVar = t1.s.f12996a;
                            jSONObject = null;
                        }
                        if (jSONObject != null) {
                            a7 = D.e(str4, jSONObject);
                        }
                    } else {
                        throw new IllegalStateException("Required value was null.");
                    }
                }
                JSONObject a8 = D.a();
                D.e(str4, a8);
                sharedPreferences.edit().putString(str3, a8.toString()).apply();
                final int i7 = 1;
                if (a7 != null) {
                    String str5 = a7.f1973i;
                    if (!D.f1995f && str5.length() > 0) {
                        D.f1995f = true;
                        Log.w("D", str5);
                    }
                }
                JSONObject a9 = AbstractC0152y.a();
                t1.s.a().getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{str4}, 1)), a9.toString()).apply();
                AbstractC0152y.d(str4, a9);
                io.flutter.plugins.googlemaps.r rVar = G1.k.f1075a;
                Context a10 = t1.s.a();
                final String b6 = t1.s.b();
                if (t1.J.c()) {
                    if (a10 instanceof Application) {
                        Application application = (Application) a10;
                        String str6 = C1776k.f13454c;
                        if (t1.s.f13009o.get()) {
                            if (!AbstractC1768c.f13437c) {
                                if (C1776k.b() == null) {
                                    C1501b.o();
                                }
                                ScheduledThreadPoolExecutor b7 = C1776k.b();
                                if (b7 != null) {
                                    b7.execute(new E1.c(14));
                                } else {
                                    throw new IllegalStateException("Required value was null.");
                                }
                            }
                            C1790y c1790y = C1790y.f13475a;
                            if (!R1.a.b(C1790y.class)) {
                                try {
                                    if (!C1790y.f13477c.get()) {
                                        C1790y.f13475a.b();
                                    }
                                } catch (Throwable th) {
                                    R1.a.a(th, C1790y.class);
                                }
                            }
                            if (!R1.a.b(t1.s.class)) {
                                try {
                                    final Context applicationContext = application.getApplicationContext();
                                    if (applicationContext != null) {
                                        if (!AbstractC0152y.b("app_events_killswitch", t1.s.b(), false)) {
                                            t1.s.c().execute(new Runnable() { // from class: I1.a
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    g gVar = g.f1467a;
                                                    int i8 = i7;
                                                    String str7 = b6;
                                                    Context context3 = applicationContext;
                                                    switch (i8) {
                                                        case 0:
                                                            if (!R1.a.b(b.class)) {
                                                                try {
                                                                    SharedPreferences sharedPreferences2 = context3.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                                                                    String concat = str7.concat("pingForOnDevice");
                                                                    if (sharedPreferences2.getLong(concat, 0L) == 0) {
                                                                        if (!R1.a.b(g.class)) {
                                                                            try {
                                                                                gVar.b(d.MOBILE_APP_INSTALL, str7, p.f13078H);
                                                                            } catch (Throwable th2) {
                                                                                R1.a.a(th2, g.class);
                                                                            }
                                                                        }
                                                                        SharedPreferences.Editor edit = sharedPreferences2.edit();
                                                                        edit.putLong(concat, System.currentTimeMillis());
                                                                        edit.apply();
                                                                        return;
                                                                    }
                                                                    return;
                                                                } catch (Throwable th3) {
                                                                    R1.a.a(th3, b.class);
                                                                    return;
                                                                }
                                                            }
                                                            return;
                                                        default:
                                                            s sVar2 = s.f12996a;
                                                            if (!R1.a.b(sVar2)) {
                                                                try {
                                                                    C0131c a11 = AbstractC0138j.a(context3);
                                                                    SharedPreferences sharedPreferences3 = context3.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                                                                    String concat2 = str7.concat("ping");
                                                                    long j = sharedPreferences3.getLong(concat2, 0L);
                                                                    try {
                                                                        JSONObject a12 = G1.g.a(G1.f.MOBILE_INSTALL_EVENT, a11, AbstractC0213f8.a(context3), s.f(context3), context3);
                                                                        String str8 = C1776k.f13454c;
                                                                        String m6 = C1501b.m();
                                                                        if (m6 != null) {
                                                                            a12.put("install_referrer", m6);
                                                                        }
                                                                        String format = String.format("%s/activities", Arrays.copyOf(new Object[]{str7}, 1));
                                                                        s.f13012r.getClass();
                                                                        String str9 = C1693A.j;
                                                                        C1693A w6 = C1501b.w(null, format, a12, null);
                                                                        if (j == 0 && w6.c().f12895c == null) {
                                                                            SharedPreferences.Editor edit2 = sharedPreferences3.edit();
                                                                            edit2.putLong(concat2, System.currentTimeMillis());
                                                                            edit2.apply();
                                                                            C1501b c1501b = H.f1999d;
                                                                            C1501b.s(F.APP_EVENTS, "t1.s", "MOBILE_APP_INSTALL has been logged");
                                                                            return;
                                                                        }
                                                                        return;
                                                                    } catch (JSONException e5) {
                                                                        throw new RuntimeException("An error occurred while publishing install.", e5);
                                                                    }
                                                                } catch (Exception unused2) {
                                                                    return;
                                                                } catch (Throwable th4) {
                                                                    R1.a.a(th4, sVar2);
                                                                    return;
                                                                }
                                                            }
                                                            return;
                                                    }
                                                }
                                            });
                                        }
                                        if (C0150w.b(EnumC0147t.OnDeviceEventProcessing) && I1.b.a() && !R1.a.b(I1.b.class)) {
                                            try {
                                                final Context a11 = t1.s.a();
                                                t1.s.c().execute(new Runnable() { // from class: I1.a
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        g gVar = g.f1467a;
                                                        int i8 = i6;
                                                        String str7 = b6;
                                                        Context context3 = a11;
                                                        switch (i8) {
                                                            case 0:
                                                                if (!R1.a.b(b.class)) {
                                                                    try {
                                                                        SharedPreferences sharedPreferences2 = context3.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                                                                        String concat = str7.concat("pingForOnDevice");
                                                                        if (sharedPreferences2.getLong(concat, 0L) == 0) {
                                                                            if (!R1.a.b(g.class)) {
                                                                                try {
                                                                                    gVar.b(d.MOBILE_APP_INSTALL, str7, p.f13078H);
                                                                                } catch (Throwable th2) {
                                                                                    R1.a.a(th2, g.class);
                                                                                }
                                                                            }
                                                                            SharedPreferences.Editor edit = sharedPreferences2.edit();
                                                                            edit.putLong(concat, System.currentTimeMillis());
                                                                            edit.apply();
                                                                            return;
                                                                        }
                                                                        return;
                                                                    } catch (Throwable th3) {
                                                                        R1.a.a(th3, b.class);
                                                                        return;
                                                                    }
                                                                }
                                                                return;
                                                            default:
                                                                s sVar2 = s.f12996a;
                                                                if (!R1.a.b(sVar2)) {
                                                                    try {
                                                                        C0131c a112 = AbstractC0138j.a(context3);
                                                                        SharedPreferences sharedPreferences3 = context3.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                                                                        String concat2 = str7.concat("ping");
                                                                        long j = sharedPreferences3.getLong(concat2, 0L);
                                                                        try {
                                                                            JSONObject a12 = G1.g.a(G1.f.MOBILE_INSTALL_EVENT, a112, AbstractC0213f8.a(context3), s.f(context3), context3);
                                                                            String str8 = C1776k.f13454c;
                                                                            String m6 = C1501b.m();
                                                                            if (m6 != null) {
                                                                                a12.put("install_referrer", m6);
                                                                            }
                                                                            String format = String.format("%s/activities", Arrays.copyOf(new Object[]{str7}, 1));
                                                                            s.f13012r.getClass();
                                                                            String str9 = C1693A.j;
                                                                            C1693A w6 = C1501b.w(null, format, a12, null);
                                                                            if (j == 0 && w6.c().f12895c == null) {
                                                                                SharedPreferences.Editor edit2 = sharedPreferences3.edit();
                                                                                edit2.putLong(concat2, System.currentTimeMillis());
                                                                                edit2.apply();
                                                                                C1501b c1501b = H.f1999d;
                                                                                C1501b.s(F.APP_EVENTS, "t1.s", "MOBILE_APP_INSTALL has been logged");
                                                                                return;
                                                                            }
                                                                            return;
                                                                        } catch (JSONException e5) {
                                                                            throw new RuntimeException("An error occurred while publishing install.", e5);
                                                                        }
                                                                    } catch (Exception unused2) {
                                                                        return;
                                                                    } catch (Throwable th4) {
                                                                        R1.a.a(th4, sVar2);
                                                                        return;
                                                                    }
                                                                }
                                                                return;
                                                        }
                                                    }
                                                });
                                            } catch (Throwable th2) {
                                                R1.a.a(th2, I1.b.class);
                                            }
                                        }
                                    }
                                } catch (Throwable th3) {
                                    R1.a.a(th3, t1.s.class);
                                }
                            }
                            G1.d.c(application, b6);
                            if (C0150w.b(EnumC0147t.GPSPACAProcessing)) {
                                C1.a aVar = C1.a.f676a;
                                if (!R1.a.b(aVar)) {
                                    try {
                                        if (!C1.a.f679d) {
                                            C1.a.a();
                                        }
                                        if (C1.a.f678c) {
                                            aVar.b(b6, "fb_mobile_app_install");
                                        }
                                    } catch (Throwable th4) {
                                        R1.a.a(th4, aVar);
                                    }
                                }
                            }
                            if (C0150w.b(EnumC0147t.GPSARATriggers)) {
                                if (G1.d.f1063k == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                B1.e.f655a.d(b6, new C1770e("unknown", "MOBILE_INSTALL_EVENT", null, null, false, z3, G1.d.b(), null));
                            }
                        } else {
                            throw new t1.n("The Facebook sdk must be initialized before calling activateApp");
                        }
                    } else {
                        Log.w("G1.k", "Automatic logging of basic events will not happen, because FacebookSdk.getApplicationContext() returns object that is not instance of android.app.Application. Make sure you call FacebookSdk.sdkInitialize() from Application class and pass application context.");
                    }
                }
                AtomicReference atomicReference = D.f1993d;
                if (D.f1992c.containsKey(str4)) {
                    c6 = C.SUCCESS;
                } else {
                    c6 = C.ERROR;
                }
                atomicReference.set(c6);
                d6.j();
                return;
        }
    }

    public /* synthetic */ RunnableC0151x(String str, Context context, String str2) {
        this.f2098M = str;
        this.f2097L = context;
        this.f2099Q = str2;
    }
}
