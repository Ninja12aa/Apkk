package J2;

import D2.g;
import J2.AbstractC0082i;
import J2.B;
import J2.C0076c;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Arrays;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import org.json.JSONException;
import org.json.JSONObject;
import p7.C1073K;
import q2.E;
import q2.m;
import q2.s;
import q2.z;
import r2.AbstractC1189c;
import r2.C1191e;
import r2.C1196j;
import r2.C1206t;
import s8.k;
import y2.C1537b;
import y7.o;
import z2.C1553b;

/* renamed from: J2.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0092t implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3617a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f3618b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f3619c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f3620d;

    public /* synthetic */ RunnableC0092t(Context context, String str, String str2) {
        this.f3618b = context;
        this.f3619c = str;
        this.f3620d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject;
        final int i9 = 1;
        final int i10 = 0;
        switch (this.f3617a) {
            case 0:
                String str = this.f3619c;
                Context context = this.f3618b;
                String str2 = this.f3620d;
                JSONObject a2 = AbstractC0093u.a();
                if (a2.length() != 0) {
                    AbstractC0093u.d(str, a2);
                    context.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(str2, a2.toString()).apply();
                    AbstractC0093u.f3624d = Long.valueOf(System.currentTimeMillis());
                }
                AbstractC0093u.e();
                AbstractC0093u.f3621a.set(false);
                return;
            default:
                Context context2 = this.f3618b;
                String str3 = this.f3619c;
                String str4 = this.f3620d;
                SharedPreferences sharedPreferences = context2.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0);
                C0094v c0094v = null;
                String string = sharedPreferences.getString(str3, null);
                boolean C8 = N.C(string);
                C0097y c0097y = C0097y.f3655a;
                if (!C8) {
                    if (string == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    try {
                        jSONObject = new JSONObject(string);
                    } catch (JSONException unused) {
                        q2.s sVar = q2.s.f15565a;
                        jSONObject = null;
                    }
                    if (jSONObject != null) {
                        c0094v = C0097y.e(str4, jSONObject);
                    }
                }
                JSONObject a4 = C0097y.a();
                C0097y.e(str4, a4);
                sharedPreferences.edit().putString(str3, a4.toString()).apply();
                if (c0094v != null) {
                    String str5 = c0094v.f3634i;
                    if (!C0097y.f3660f && str5.length() > 0) {
                        C0097y.f3660f = true;
                        Log.w("y", str5);
                    }
                }
                JSONObject a6 = AbstractC0093u.a();
                q2.s.a().getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{str4}, 1)), a6.toString()).apply();
                AbstractC0093u.d(str4, a6);
                Y6.f fVar = D2.k.f1410a;
                Context a9 = q2.s.a();
                final String b9 = q2.s.b();
                if (q2.I.c()) {
                    if (a9 instanceof Application) {
                        Application application = (Application) a9;
                        String str6 = C1196j.f15690c;
                        if (!q2.s.f15577o.get()) {
                            throw new q2.m("The Facebook sdk must be initialized before calling activateApp");
                        }
                        if (!AbstractC1189c.f15674c) {
                            if (C1196j.b() == null) {
                                C1073K.r();
                            }
                            ScheduledThreadPoolExecutor b10 = C1196j.b();
                            if (b10 == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            b10.execute(new B2.c(13));
                        }
                        C1206t c1206t = C1206t.f15715a;
                        if (!O2.a.b(C1206t.class)) {
                            try {
                                if (!C1206t.f15717c.get()) {
                                    C1206t.f15715a.b();
                                }
                            } catch (Throwable th) {
                                O2.a.a(th, C1206t.class);
                            }
                        }
                        if (!O2.a.b(q2.s.class)) {
                            try {
                                final Context applicationContext = application.getApplicationContext();
                                if (applicationContext != null) {
                                    if (!AbstractC0093u.b("app_events_killswitch", q2.s.b(), false)) {
                                        q2.s.c().execute(new Runnable() { // from class: F2.b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                f fVar2 = f.f2245a;
                                                String str7 = b9;
                                                Context context3 = applicationContext;
                                                switch (i9) {
                                                    case 0:
                                                        if (O2.a.b(c.class)) {
                                                            return;
                                                        }
                                                        try {
                                                            SharedPreferences sharedPreferences2 = context3.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                                                            String concat = str7.concat("pingForOnDevice");
                                                            if (sharedPreferences2.getLong(concat, 0L) == 0) {
                                                                if (!O2.a.b(f.class)) {
                                                                    try {
                                                                        fVar2.b(1, str7, o.f17859a);
                                                                    } catch (Throwable th2) {
                                                                        O2.a.a(th2, f.class);
                                                                    }
                                                                }
                                                                SharedPreferences.Editor edit = sharedPreferences2.edit();
                                                                edit.putLong(concat, System.currentTimeMillis());
                                                                edit.apply();
                                                                return;
                                                            }
                                                            return;
                                                        } catch (Throwable th3) {
                                                            O2.a.a(th3, c.class);
                                                            return;
                                                        }
                                                    default:
                                                        s sVar2 = s.f15565a;
                                                        if (O2.a.b(sVar2)) {
                                                            return;
                                                        }
                                                        try {
                                                            C0076c b11 = AbstractC0082i.b(context3);
                                                            SharedPreferences sharedPreferences3 = context3.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                                                            String concat2 = str7.concat("ping");
                                                            long j9 = sharedPreferences3.getLong(concat2, 0L);
                                                            try {
                                                                JSONObject a10 = g.a(D2.f.f1398a, b11, k.h(context3), s.f(context3), context3);
                                                                String str8 = C1196j.f15690c;
                                                                String p9 = C1073K.p();
                                                                if (p9 != null) {
                                                                    a10.put("install_referrer", p9);
                                                                }
                                                                String format = String.format("%s/activities", Arrays.copyOf(new Object[]{str7}, 1));
                                                                s.f15580r.getClass();
                                                                String str9 = z.f15587j;
                                                                z v9 = C1073K.v(null, format, a10, null);
                                                                if (j9 == 0 && v9.c().f15445c == null) {
                                                                    SharedPreferences.Editor edit2 = sharedPreferences3.edit();
                                                                    edit2.putLong(concat2, System.currentTimeMillis());
                                                                    edit2.apply();
                                                                    i4.e eVar = B.f3472c;
                                                                    i4.e.l(E.f15452c, "q2.s", "MOBILE_APP_INSTALL has been logged");
                                                                    return;
                                                                }
                                                                return;
                                                            } catch (JSONException e9) {
                                                                throw new m("An error occurred while publishing install.", e9);
                                                            }
                                                        } catch (Exception unused2) {
                                                            return;
                                                        } catch (Throwable th4) {
                                                            O2.a.a(th4, sVar2);
                                                            return;
                                                        }
                                                }
                                            }
                                        });
                                    }
                                    if (C0091s.b(EnumC0090q.OnDeviceEventProcessing) && F2.c.a() && !O2.a.b(F2.c.class)) {
                                        try {
                                            final Context a10 = q2.s.a();
                                            q2.s.c().execute(new Runnable() { // from class: F2.b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    f fVar2 = f.f2245a;
                                                    String str7 = b9;
                                                    Context context3 = a10;
                                                    switch (i10) {
                                                        case 0:
                                                            if (O2.a.b(c.class)) {
                                                                return;
                                                            }
                                                            try {
                                                                SharedPreferences sharedPreferences2 = context3.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                                                                String concat = str7.concat("pingForOnDevice");
                                                                if (sharedPreferences2.getLong(concat, 0L) == 0) {
                                                                    if (!O2.a.b(f.class)) {
                                                                        try {
                                                                            fVar2.b(1, str7, o.f17859a);
                                                                        } catch (Throwable th2) {
                                                                            O2.a.a(th2, f.class);
                                                                        }
                                                                    }
                                                                    SharedPreferences.Editor edit = sharedPreferences2.edit();
                                                                    edit.putLong(concat, System.currentTimeMillis());
                                                                    edit.apply();
                                                                    return;
                                                                }
                                                                return;
                                                            } catch (Throwable th3) {
                                                                O2.a.a(th3, c.class);
                                                                return;
                                                            }
                                                        default:
                                                            s sVar2 = s.f15565a;
                                                            if (O2.a.b(sVar2)) {
                                                                return;
                                                            }
                                                            try {
                                                                C0076c b11 = AbstractC0082i.b(context3);
                                                                SharedPreferences sharedPreferences3 = context3.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                                                                String concat2 = str7.concat("ping");
                                                                long j9 = sharedPreferences3.getLong(concat2, 0L);
                                                                try {
                                                                    JSONObject a102 = g.a(D2.f.f1398a, b11, k.h(context3), s.f(context3), context3);
                                                                    String str8 = C1196j.f15690c;
                                                                    String p9 = C1073K.p();
                                                                    if (p9 != null) {
                                                                        a102.put("install_referrer", p9);
                                                                    }
                                                                    String format = String.format("%s/activities", Arrays.copyOf(new Object[]{str7}, 1));
                                                                    s.f15580r.getClass();
                                                                    String str9 = z.f15587j;
                                                                    z v9 = C1073K.v(null, format, a102, null);
                                                                    if (j9 == 0 && v9.c().f15445c == null) {
                                                                        SharedPreferences.Editor edit2 = sharedPreferences3.edit();
                                                                        edit2.putLong(concat2, System.currentTimeMillis());
                                                                        edit2.apply();
                                                                        i4.e eVar = B.f3472c;
                                                                        i4.e.l(E.f15452c, "q2.s", "MOBILE_APP_INSTALL has been logged");
                                                                        return;
                                                                    }
                                                                    return;
                                                                } catch (JSONException e9) {
                                                                    throw new m("An error occurred while publishing install.", e9);
                                                                }
                                                            } catch (Exception unused2) {
                                                                return;
                                                            } catch (Throwable th4) {
                                                                O2.a.a(th4, sVar2);
                                                                return;
                                                            }
                                                    }
                                                }
                                            });
                                        } catch (Throwable th2) {
                                            O2.a.a(th2, F2.c.class);
                                        }
                                    }
                                }
                            } catch (Throwable th3) {
                                O2.a.a(th3, q2.s.class);
                            }
                        }
                        D2.d.c(application, b9);
                        if (C0091s.b(EnumC0090q.GPSPACAProcessing)) {
                            C1553b c1553b = C1553b.f18011a;
                            if (!O2.a.b(c1553b)) {
                                try {
                                    if (!C1553b.f18014d) {
                                        C1553b.a();
                                    }
                                    if (C1553b.f18013c) {
                                        c1553b.b(b9, "fb_mobile_app_install");
                                    }
                                } catch (Throwable th4) {
                                    O2.a.a(th4, c1553b);
                                }
                            }
                        }
                        if (C0091s.b(EnumC0090q.GPSARATriggers)) {
                            C1537b.f17826a.d(b9, new C1191e("unknown", "MOBILE_INSTALL_EVENT", null, null, false, D2.d.f1396k == 0, D2.d.b(), null));
                        }
                    } else {
                        Log.w("D2.k", "Automatic logging of basic events will not happen, because FacebookSdk.getApplicationContext() returns object that is not instance of android.app.Application. Make sure you call FacebookSdk.sdkInitialize() from Application class and pass application context.");
                    }
                }
                C0097y.f3658d.set(C0097y.f3657c.containsKey(str4) ? EnumC0096x.f3652c : EnumC0096x.f3653d);
                c0097y.j();
                return;
        }
    }

    public /* synthetic */ RunnableC0092t(String str, Context context, String str2) {
        this.f3619c = str;
        this.f3618b = context;
        this.f3620d = str2;
    }
}
