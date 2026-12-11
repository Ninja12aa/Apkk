package H1;

import B.E0;
import B.q0;
import D.C0109u0;
import N1.AbstractC0166g;
import N1.C0176q;
import N1.EnumC0174o;
import N1.InterfaceC0173n;
import X2.AbstractC0329u;
import X2.K2;
import X2.L2;
import X2.M2;
import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.Surface;
import com.facebook.appevents.AppEventsManager;
import com.facebook.appevents.AppEventsManager$start$1;
import com.facebook.appevents.internal.ActivityLifecycleTracker;
import io.flutter.Build;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class u implements InterfaceC0173n, q0, N1.y {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1985S;

    public /* synthetic */ u(int i5) {
        this.f1985S = i5;
    }

    @Override // B.q0
    public void b(E0 e02) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(e02.f81b.getWidth(), e02.f81b.getHeight());
        surfaceTexture.detachFromGLContext();
        Surface surface = new Surface(surfaceTexture);
        e02.b(surface, AbstractC0329u.a(), new I.d(0, surface, surfaceTexture));
    }

    @Override // N1.InterfaceC0173n
    public void c(boolean z2) {
        File[] listFiles;
        File[] listFiles2;
        int i5 = 1;
        switch (this.f1985S) {
            case 1:
                if (z2 && P.c()) {
                    C0176q.a(new u(7), EnumC0174o.CrashReport);
                    C0176q.a(new u(8), EnumC0174o.ErrorReport);
                    C0176q.a(new u(9), EnumC0174o.AnrReport);
                    return;
                }
                return;
            case 2:
                if (z2) {
                    AppEventsManager.start();
                    return;
                }
                return;
            case 3:
                if (z2) {
                    w.f1997l = true;
                    return;
                }
                return;
            case 4:
                if (z2) {
                    w.f1998m = true;
                    return;
                }
                return;
            case 5:
                if (z2) {
                    w.f1999n = true;
                    return;
                }
                return;
            case 6:
            case 10:
            case 11:
            default:
                ActivityLifecycleTracker.startTracking$lambda$0(z2);
                return;
            case 7:
                if (z2) {
                    synchronized (R1.a.f2986b) {
                        w wVar = w.f1987a;
                        if (P.c()) {
                            K3.b.v();
                        }
                        if (R1.a.f2987c != null) {
                            Log.w("R1.a", "Already enabled!");
                        } else {
                            R1.a aVar = new R1.a(Thread.getDefaultUncaughtExceptionHandler());
                            R1.a.f2987c = aVar;
                            Thread.setDefaultUncaughtExceptionHandler(aVar);
                        }
                    }
                    if (C0176q.b(EnumC0174o.CrashShield)) {
                        K2.f3678a = true;
                        if (P.c() && !N1.K.w()) {
                            File b2 = M2.b();
                            if (b2 == null) {
                                listFiles = new File[0];
                            } else {
                                listFiles = b2.listFiles(new N1.H(3));
                                if (listFiles == null) {
                                    listFiles = new File[0];
                                }
                            }
                            ArrayList arrayList = new ArrayList();
                            for (File file : listFiles) {
                                P1.c c6 = L2.c(file);
                                if (c6.a()) {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("crash_shield", c6.toString());
                                        String str = F.j;
                                        arrayList.add(W2.u.q(null, String.format("%s/instruments", Arrays.copyOf(new Object[]{w.b()}, 1)), jSONObject, new C0148e(i5, c6)));
                                    } catch (JSONException unused) {
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                H h6 = new H(arrayList);
                                String str2 = F.j;
                                AbstractC0166g.m(h6);
                                new G(h6).executeOnExecutor(w.c(), new Void[0]);
                            }
                        }
                        S1.a.f3039b = true;
                    }
                    C0176q.b(EnumC0174o.ThreadCheck);
                    return;
                }
                return;
            case 8:
                if (z2) {
                    w wVar2 = w.f1987a;
                    if (!P.c() || N1.K.w()) {
                        return;
                    }
                    File b4 = M2.b();
                    if (b4 == null) {
                        listFiles2 = new File[0];
                    } else {
                        listFiles2 = b4.listFiles(new N1.H(4));
                        kotlin.jvm.internal.l.e(listFiles2, "reportDir.listFiles { _,…OR_REPORT_PREFIX)))\n    }");
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (File file2 : listFiles2) {
                        kotlin.jvm.internal.l.f(file2, "file");
                        T1.a aVar2 = new T1.a();
                        String name = file2.getName();
                        kotlin.jvm.internal.l.e(name, "file.name");
                        aVar2.f3075a = name;
                        JSONObject e6 = M2.e(name);
                        if (e6 != null) {
                            aVar2.f3077c = Long.valueOf(e6.optLong(Constants.TIMESTAMP, 0L));
                            aVar2.f3076b = e6.optString("error_message", null);
                        }
                        if (aVar2.f3076b != null && aVar2.f3077c != null) {
                            arrayList2.add(aVar2);
                        }
                    }
                    C0109u0 c0109u0 = new C0109u0(3);
                    if (arrayList2.size() > 1) {
                        Collections.sort(arrayList2, c0109u0);
                    }
                    JSONArray jSONArray = new JSONArray();
                    for (int i6 = 0; i6 < arrayList2.size() && i6 < 1000; i6++) {
                        jSONArray.put(arrayList2.get(i6));
                    }
                    M2.f("error_reports", jSONArray, new C0148e(2, arrayList2));
                    return;
                }
                return;
            case 9:
                if (z2) {
                    AtomicBoolean atomicBoolean = Q1.c.f2942a;
                    synchronized (Q1.c.class) {
                        if (S1.a.b(Q1.c.class)) {
                            return;
                        }
                        try {
                        } catch (Throwable th) {
                            S1.a.a(Q1.c.class, th);
                        }
                        if (Q1.c.f2942a.getAndSet(true)) {
                            return;
                        }
                        w wVar3 = w.f1987a;
                        if (P.c()) {
                            Q1.c.a();
                        }
                        int i7 = Q1.a.f2936a;
                        if (!S1.a.b(Q1.a.class)) {
                            try {
                                Q1.a.f2937b.scheduleWithFixedDelay(Q1.a.f2939d, 0L, 500L, TimeUnit.MILLISECONDS);
                            } catch (Throwable th2) {
                                S1.a.a(Q1.a.class, th2);
                            }
                        }
                        return;
                    }
                }
                return;
            case 12:
                AppEventsManager$start$1.onSuccess$lambda$0(z2);
                return;
            case 13:
                AppEventsManager$start$1.onSuccess$lambda$3(z2);
                return;
            case 14:
                AppEventsManager$start$1.onSuccess$lambda$4(z2);
                return;
            case 15:
                AppEventsManager$start$1.onSuccess$lambda$5(z2);
                return;
            case 16:
                AppEventsManager$start$1.onSuccess$lambda$6(z2);
                return;
            case 17:
                AppEventsManager$start$1.onSuccess$lambda$7(z2);
                return;
            case IWLAN_VALUE:
                AppEventsManager$start$1.onSuccess$lambda$8(z2);
                return;
            case LTE_CA_VALUE:
                AppEventsManager$start$1.onSuccess$lambda$9(z2);
                return;
            case 20:
                AppEventsManager$start$1.onSuccess$lambda$10(z2);
                return;
            case Build.API_LEVELS.API_21 /* 21 */:
                AppEventsManager$start$1.onSuccess$lambda$11(z2);
                return;
            case Build.API_LEVELS.API_22 /* 22 */:
                AppEventsManager$start$1.onSuccess$lambda$12(z2);
                return;
            case Build.API_LEVELS.API_23 /* 23 */:
                AppEventsManager$start$1.onSuccess$lambda$13(z2);
                return;
            case 24:
                AppEventsManager$start$1.onSuccess$lambda$14(z2);
                return;
            case 25:
                AppEventsManager$start$1.onSuccess$lambda$15(z2);
                return;
            case Build.API_LEVELS.API_26 /* 26 */:
                AppEventsManager$start$1.onSuccess$lambda$16(z2);
                return;
            case Build.API_LEVELS.API_27 /* 27 */:
                AppEventsManager$start$1.onSuccess$lambda$1(z2);
                return;
            case Build.API_LEVELS.API_28 /* 28 */:
                AppEventsManager$start$1.onSuccess$lambda$2(z2);
                return;
        }
    }
}
