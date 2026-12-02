package n;

import B.AbstractC0025m0;
import H.C0085l;
import M1.C0153z;
import O2.AbstractC0411z7;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import c0.C0757f;
import c2.C0774e;
import com.baseflow.geolocator.GeolocatorLocationService;
import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import com.google.crypto.tink.shaded.protobuf.C0879g;
import com.google.crypto.tink.shaded.protobuf.C0888p;
import d2.InterfaceC0907b;
import g5.C1013g;
import g5.InterfaceC1014h;
import i2.InterfaceC1048c;
import i2.InterfaceC1049d;
import io.sentry.SentryLevel;
import io.sentry.android.core.C1106c;
import io.sentry.android.core.RunnableC1104b;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.LazyEvaluator;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import k3.C1370a;
import k3.C1371b;
import k3.C1372c;
import l1.C1380a;
import m1.C1397c;
import m1.EnumC1396b;
import n1.C1477a;
import o1.C1495b;
import o1.EnumC1494a;
import p4.C1546a;
import q3.C1586h0;
import q3.C1588i0;
import q3.EnumC1617x0;
import q3.M0;
import r5.InterfaceC1637a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class H0 implements InterfaceC0907b, InterfaceC1014h {

    /* renamed from: H, reason: collision with root package name */
    public Object f11847H;

    /* renamed from: L, reason: collision with root package name */
    public Object f11848L;

    /* renamed from: M, reason: collision with root package name */
    public Object f11849M;

    /* renamed from: Q, reason: collision with root package name */
    public Object f11850Q;

    /* renamed from: X, reason: collision with root package name */
    public Object f11851X;

    /* renamed from: Y, reason: collision with root package name */
    public Object f11852Y;

    /* renamed from: Z, reason: collision with root package name */
    public Object f11853Z;

    public /* synthetic */ H0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        this.f11847H = obj;
        this.f11848L = obj2;
        this.f11849M = obj3;
        this.f11850Q = obj4;
        this.f11851X = obj5;
        this.f11852Y = obj6;
        this.f11853Z = obj7;
    }

    public static byte[] i(Context context, String str, String str2) {
        SharedPreferences sharedPreferences;
        if (str != null) {
            Context applicationContext = context.getApplicationContext();
            if (str2 == null) {
                sharedPreferences = PreferenceManager.getDefaultSharedPreferences(applicationContext);
            } else {
                sharedPreferences = applicationContext.getSharedPreferences(str2, 0);
            }
            try {
                String string = sharedPreferences.getString(str, null);
                if (string == null) {
                    return null;
                }
                return AbstractC0411z7.a(string);
            } catch (ClassCastException | IllegalArgumentException unused) {
                throw new CharConversionException(AbstractC0025m0.D("can't read keyset; the pref value ", str, " is not a valid hex string"));
            }
        }
        throw new IllegalArgumentException("keysetName cannot be null");
    }

    public static e3.g j(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            q3.H0 D4 = q3.H0.D(byteArrayInputStream, C0888p.a());
            byteArrayInputStream.close();
            return new e3.g(3, (q3.E0) ((q3.H0) e3.m.H(D4).f7337M).v());
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    public void a(Activity activity) {
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) this.f11852Y;
        autoClosableReentrantLock.a();
        try {
            if (!h()) {
                autoClosableReentrantLock.close();
                return;
            }
            m(new RunnableC1104b(this, activity, 0), "FrameMetricsAggregator.add");
            C1106c e5 = e();
            if (e5 != null) {
                ((WeakHashMap) this.f11850Q).put(activity, e5);
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public C0085l b() {
        String str;
        if (((Size) this.f11847H) == null) {
            str = " resolution";
        } else {
            str = "";
        }
        if (((Size) this.f11848L) == null) {
            str = str.concat(" originalConfiguredResolution");
        }
        if (((B.E) this.f11849M) == null) {
            str = AbstractC0025m0.l(str, " dynamicRange");
        }
        if (((Integer) this.f11850Q) == null) {
            str = AbstractC0025m0.l(str, " sessionType");
        }
        if (((Range) this.f11851X) == null) {
            str = AbstractC0025m0.l(str, " expectedFrameRateRange");
        }
        if (((Boolean) this.f11853Z) == null) {
            str = AbstractC0025m0.l(str, " zslDisabled");
        }
        if (str.isEmpty()) {
            return new C0085l((Size) this.f11847H, (Size) this.f11848L, (B.E) this.f11849M, ((Integer) this.f11850Q).intValue(), (Range) this.f11851X, (H.U) this.f11852Y, ((Boolean) this.f11853Z).booleanValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public J3.a c() {
        String str;
        if (((J3.c) this.f11848L) == null) {
            str = " registrationStatus";
        } else {
            str = "";
        }
        if (((Long) this.f11851X) == null) {
            str = str.concat(" expiresInSecs");
        }
        if (((Long) this.f11852Y) == null) {
            str = AbstractC0025m0.l(str, " tokenCreationEpochInSecs");
        }
        if (str.isEmpty()) {
            return new J3.a((String) this.f11847H, (J3.c) this.f11848L, (String) this.f11849M, (String) this.f11850Q, ((Long) this.f11851X).longValue(), ((Long) this.f11852Y).longValue(), (String) this.f11853Z);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public synchronized C1370a d() {
        C1370a c1370a;
        try {
            if (((String) this.f11848L) != null) {
                synchronized (C1370a.f11419b) {
                    try {
                        byte[] i6 = i((Context) this.f11847H, (String) this.f11848L, (String) this.f11849M);
                        if (i6 == null) {
                            if (((String) this.f11850Q) != null) {
                                this.f11851X = l();
                            }
                            this.f11853Z = g();
                        } else if (((String) this.f11850Q) != null) {
                            this.f11853Z = k(i6);
                        } else {
                            this.f11853Z = j(i6);
                        }
                        c1370a = new C1370a(this);
                    } finally {
                    }
                }
            } else {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
        } catch (Throwable th) {
            throw th;
        }
        return c1370a;
    }

    public C1106c e() {
        int i6;
        int i7;
        SparseIntArray sparseIntArray;
        if (!h() || !((Boolean) ((LazyEvaluator) this.f11853Z).a()).booleanValue()) {
            return null;
        }
        SparseIntArray[] sparseIntArrayArr = (SparseIntArray[]) ((FrameMetricsAggregator) ((LazyEvaluator) this.f11847H).a()).f5790a.f12532b;
        int i8 = 0;
        if (sparseIntArrayArr.length > 0 && (sparseIntArray = sparseIntArrayArr[0]) != null) {
            int i9 = 0;
            i6 = 0;
            i7 = 0;
            while (i8 < sparseIntArray.size()) {
                int keyAt = sparseIntArray.keyAt(i8);
                int valueAt = sparseIntArray.valueAt(i8);
                i9 += valueAt;
                if (keyAt > 700) {
                    i7 += valueAt;
                } else if (keyAt > 16) {
                    i6 += valueAt;
                }
                i8++;
            }
            i8 = i9;
        } else {
            i6 = 0;
            i7 = 0;
        }
        return new C1106c(i8, i6, i7);
    }

    public void f(boolean z3) {
        n1.f fVar;
        n1.f fVar2;
        Log.e("FlutterGeolocator", "Geolocator position updates stopped");
        GeolocatorLocationService geolocatorLocationService = (GeolocatorLocationService) this.f11851X;
        if (geolocatorLocationService != null && (!z3 ? geolocatorLocationService.f6450M == 0 : geolocatorLocationService.f6451Q == 1)) {
            geolocatorLocationService.f6451Q--;
            Log.d("FlutterGeolocator", "Stopping location service.");
            n1.j jVar = geolocatorLocationService.f6454Z;
            if (jVar != null && (fVar2 = geolocatorLocationService.f6453Y) != null) {
                fVar2.f12124H.remove(jVar);
                jVar.e();
            }
            GeolocatorLocationService geolocatorLocationService2 = (GeolocatorLocationService) this.f11851X;
            if (geolocatorLocationService2.f6449L) {
                Log.d("FlutterGeolocator", "Stop service in foreground.");
                geolocatorLocationService2.stopForeground(1);
                geolocatorLocationService2.b();
                geolocatorLocationService2.f6449L = false;
                geolocatorLocationService2.f6457c0 = null;
            }
        } else {
            Log.e("FlutterGeolocator", "There is still another flutter engine connected, not stopping location service");
        }
        n1.j jVar2 = (n1.j) this.f11853Z;
        if (jVar2 != null && (fVar = (n1.f) this.f11852Y) != null) {
            fVar.f12124H.remove(jVar2);
            jVar2.e();
            this.f11853Z = null;
        }
    }

    public e3.g g() {
        SharedPreferences.Editor edit;
        if (((e3.j) this.f11852Y) != null) {
            e3.g gVar = new e3.g(3, q3.H0.C());
            e3.j jVar = (e3.j) this.f11852Y;
            synchronized (gVar) {
                gVar.a(jVar.f7332a);
            }
            int A6 = e3.t.a((q3.H0) gVar.c().f7337M).y().A();
            synchronized (gVar) {
                for (int i6 = 0; i6 < ((q3.H0) ((q3.E0) gVar.f7329b).f7077L).z(); i6++) {
                    try {
                        q3.G0 y2 = ((q3.H0) ((q3.E0) gVar.f7329b).f7077L).y(i6);
                        if (y2.B() == A6) {
                            if (y2.D().equals(EnumC1617x0.ENABLED)) {
                                q3.E0 e02 = (q3.E0) gVar.f7329b;
                                e02.e();
                                q3.H0.w((q3.H0) e02.f7077L, A6);
                            } else {
                                throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + A6);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                throw new GeneralSecurityException("key not found: " + A6);
            }
            Context context = (Context) this.f11847H;
            String str = (String) this.f11848L;
            String str2 = (String) this.f11849M;
            if (str != null) {
                Context applicationContext = context.getApplicationContext();
                if (str2 == null) {
                    edit = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
                } else {
                    edit = applicationContext.getSharedPreferences(str2, 0).edit();
                }
                if (((C1371b) this.f11851X) != null) {
                    e3.m c6 = gVar.c();
                    C1371b c1371b = (C1371b) this.f11851X;
                    byte[] bArr = new byte[0];
                    q3.H0 h0 = (q3.H0) c6.f7337M;
                    byte[] a6 = c1371b.a(h0.e(), bArr);
                    try {
                        if (q3.H0.E(c1371b.b(a6, bArr), C0888p.a()).equals(h0)) {
                            C1586h0 z3 = C1588i0.z();
                            C0879g f2 = AbstractC0880h.f(a6, 0, a6.length);
                            z3.e();
                            C1588i0.w((C1588i0) z3.f7077L, f2);
                            M0 a7 = e3.t.a(h0);
                            z3.e();
                            C1588i0.x((C1588i0) z3.f7077L, a7);
                            if (!edit.putString(str, AbstractC0411z7.b(((C1588i0) z3.b()).e())).commit()) {
                                throw new IOException("Failed to write to SharedPreferences");
                            }
                        } else {
                            throw new GeneralSecurityException("cannot encrypt keyset");
                        }
                    } catch (com.google.crypto.tink.shaded.protobuf.G unused) {
                        throw new GeneralSecurityException("invalid keyset, corrupted key material");
                    }
                } else if (!edit.putString(str, AbstractC0411z7.b(((q3.H0) gVar.c().f7337M).e())).commit()) {
                    throw new IOException("Failed to write to SharedPreferences");
                }
                return gVar;
            }
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        throw new GeneralSecurityException("cannot read or generate keyset");
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [L4.a, java.lang.Object] */
    @Override // r5.InterfaceC1637a
    public Object get() {
        Context context = (Context) ((InterfaceC1637a) this.f11847H).get();
        C0774e c0774e = (C0774e) ((InterfaceC1637a) this.f11848L).get();
        InterfaceC1049d interfaceC1049d = (InterfaceC1049d) ((InterfaceC1637a) this.f11849M).get();
        e3.m mVar = (e3.m) ((e3.m) this.f11850Q).get();
        Executor executor = (Executor) ((InterfaceC1637a) this.f11851X).get();
        j2.c cVar = (j2.c) ((InterfaceC1637a) this.f11852Y).get();
        F3.f fVar = new F3.f(12);
        C1546a c1546a = new C1546a(11);
        InterfaceC1048c interfaceC1048c = (InterfaceC1048c) ((InterfaceC1637a) this.f11853Z).get();
        ?? obj = new Object();
        obj.f1917a = context;
        obj.f1918b = c0774e;
        obj.f1919c = interfaceC1049d;
        obj.f1920d = mVar;
        obj.f1921e = executor;
        obj.f1922f = cVar;
        obj.f1923g = fVar;
        obj.f1924h = c1546a;
        obj.f1925i = interfaceC1048c;
        return obj;
    }

    public boolean h() {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f11848L;
        if (((Boolean) ((LazyEvaluator) this.f11853Z).a()).booleanValue() && sentryAndroidOptions.isEnableFramesTracking() && !sentryAndroidOptions.isEnablePerformanceV2()) {
            return true;
        }
        return false;
    }

    public e3.g k(byte[] bArr) {
        try {
            this.f11851X = new C1372c().c((String) this.f11850Q);
            try {
                return new e3.g(3, (q3.E0) ((q3.H0) e3.m.Q(new e3.g(1, new ByteArrayInputStream(bArr)), (C1371b) this.f11851X).f7337M).v());
            } catch (IOException | GeneralSecurityException e5) {
                try {
                    return j(bArr);
                } catch (IOException unused) {
                    throw e5;
                }
            }
        } catch (GeneralSecurityException | ProviderException e6) {
            try {
                e3.g j = j(bArr);
                Log.w("a", "cannot use Android Keystore, it'll be disabled", e6);
                return j;
            } catch (IOException unused2) {
                throw e6;
            }
        }
    }

    public C1371b l() {
        C1372c c1372c = new C1372c();
        try {
            boolean a6 = C1372c.a((String) this.f11850Q);
            try {
                return c1372c.c((String) this.f11850Q);
            } catch (GeneralSecurityException | ProviderException e5) {
                if (a6) {
                    Log.w("a", "cannot use Android Keystore, it'll be disabled", e5);
                    return null;
                }
                throw new KeyStoreException(AbstractC0025m0.D("the master key ", (String) this.f11850Q, " exists but is unusable"), e5);
            }
        } catch (GeneralSecurityException | ProviderException e6) {
            Log.w("a", "cannot use Android Keystore, it'll be disabled", e6);
            return null;
        }
    }

    public void m(Runnable runnable, String str) {
        try {
            if (io.sentry.android.core.internal.util.e.f9264a.c()) {
                runnable.run();
                return;
            }
            io.sentry.android.core.Q q6 = (io.sentry.android.core.Q) this.f11851X;
            ((Handler) q6.f8967a).post(new io.sentry.android.core.v0(this, runnable, str, 1));
        } catch (Throwable unused) {
            if (str != null) {
                ((SentryAndroidOptions) this.f11848L).getLogger().r(SentryLevel.WARNING, "Failed to execute ".concat(str), new Object[0]);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0027 A[Catch: c -> 0x01a7, TRY_LEAVE, TryCatch #0 {c -> 0x01a7, blocks: (B:3:0x0008, B:5:0x001d, B:10:0x0027), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    @Override // g5.InterfaceC1014h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void n(Object obj, C1013g c1013g) {
        Object[] objArr;
        Map map;
        C0153z c0153z;
        n1.f fVar = (n1.f) this.f11852Y;
        try {
            C1495b c1495b = (C1495b) this.f11848L;
            Context context = (Context) this.f11847H;
            c1495b.getClass();
            EnumC1494a a6 = C1495b.a(context);
            boolean z3 = false;
            if (a6 != EnumC1494a.whileInUse && a6 != EnumC1494a.always) {
                objArr = false;
                if (objArr != false) {
                    EnumC1396b enumC1396b = EnumC1396b.permissionDenied;
                    c1013g.a(enumC1396b.toString(), enumC1396b.a());
                    return;
                }
                if (((GeolocatorLocationService) this.f11851X) == null) {
                    Log.e("FlutterGeolocator", "Location background service has not started correctly");
                    return;
                }
                Map map2 = (Map) obj;
                if (map2 != null && map2.get("forceLocationManager") != null) {
                    z3 = ((Boolean) map2.get("forceLocationManager")).booleanValue();
                }
                n1.m a7 = n1.m.a(map2);
                C0757f c0757f = null;
                Integer num = null;
                c0757f = null;
                if (map2 != null && (map = (Map) map2.get("foregroundNotificationConfig")) != null) {
                    Map map3 = (Map) map.get("notificationIcon");
                    if (map3 == null) {
                        c0153z = null;
                    } else {
                        c0153z = new C0153z((String) map3.get("name"), (String) map3.get("defType"), false);
                    }
                    String str = (String) map.get("notificationTitle");
                    String str2 = (String) map.get("notificationChannelName");
                    String str3 = (String) map.get("notificationText");
                    Boolean bool = (Boolean) map.get("enableWifiLock");
                    Boolean bool2 = (Boolean) map.get("enableWakeLock");
                    Boolean bool3 = (Boolean) map.get("setOngoing");
                    Object obj2 = map.get("color");
                    if (obj2 != null) {
                        num = Integer.valueOf(((Number) obj2).intValue());
                    }
                    c0757f = new C0757f(str, str3, str2, c0153z, bool.booleanValue(), bool2.booleanValue(), bool3.booleanValue(), num);
                }
                if (c0757f != null) {
                    Log.e("FlutterGeolocator", "Geolocator position updates started using Android foreground service");
                    GeolocatorLocationService geolocatorLocationService = (GeolocatorLocationService) this.f11851X;
                    geolocatorLocationService.f6451Q++;
                    if (geolocatorLocationService.f6453Y != null) {
                        n1.j a8 = n1.f.a(geolocatorLocationService.getApplicationContext(), Boolean.TRUE.equals(Boolean.valueOf(z3)), a7);
                        geolocatorLocationService.f6454Z = a8;
                        n1.f fVar2 = geolocatorLocationService.f6453Y;
                        Activity activity = geolocatorLocationService.f6452X;
                        C1380a c1380a = new C1380a(c1013g, 0);
                        C1380a c1380a2 = new C1380a(c1013g, 1);
                        fVar2.f12124H.add(a8);
                        a8.d(activity, c1380a, c1380a2);
                    }
                    GeolocatorLocationService geolocatorLocationService2 = (GeolocatorLocationService) this.f11851X;
                    if (geolocatorLocationService2.f6457c0 != null) {
                        Log.d("FlutterGeolocator", "Service already in foreground mode.");
                        C1477a c1477a = geolocatorLocationService2.f6457c0;
                        if (c1477a != null) {
                            c1477a.b(c0757f, geolocatorLocationService2.f6449L);
                            geolocatorLocationService2.a(c0757f);
                        }
                    } else {
                        Log.d("FlutterGeolocator", "Start service in foreground mode.");
                        C1477a c1477a2 = new C1477a(geolocatorLocationService2.getApplicationContext(), c0757f);
                        geolocatorLocationService2.f6457c0 = c1477a2;
                        c1477a2.a((String) c0757f.f6339f);
                        geolocatorLocationService2.startForeground(75415, geolocatorLocationService2.f6457c0.f12109b.a());
                        geolocatorLocationService2.f6449L = true;
                    }
                    geolocatorLocationService2.a(c0757f);
                    return;
                }
                Log.e("FlutterGeolocator", "Geolocator position updates started");
                Context context2 = (Context) this.f11847H;
                boolean equals = Boolean.TRUE.equals(Boolean.valueOf(z3));
                fVar.getClass();
                n1.j a9 = n1.f.a(context2, equals, a7);
                this.f11853Z = a9;
                Activity activity2 = (Activity) this.f11850Q;
                C1380a c1380a3 = new C1380a(c1013g, 2);
                C1380a c1380a4 = new C1380a(c1013g, 3);
                fVar.f12124H.add(a9);
                a9.d(activity2, c1380a3, c1380a4);
                return;
            }
            objArr = true;
            if (objArr != false) {
            }
        } catch (C1397c unused) {
            EnumC1396b enumC1396b2 = EnumC1396b.permissionDefinitionsNotFound;
            c1013g.a(enumC1396b2.toString(), enumC1396b2.a());
        }
    }

    public void o(J3.c cVar) {
        if (cVar != null) {
            this.f11848L = cVar;
            return;
        }
        throw new NullPointerException("Null registrationStatus");
    }

    @Override // g5.InterfaceC1014h
    public void onCancel() {
        f(true);
    }

    public void p() {
        if (((e3.m) this.f11849M) == null) {
            Log.d("FlutterGeolocator", "Tried to stop listening when no MethodChannel had been initialized.");
            return;
        }
        f(false);
        ((e3.m) this.f11849M).U(null);
        this.f11849M = null;
    }

    public H0() {
        this.f11847H = null;
        this.f11848L = null;
        this.f11849M = null;
        this.f11850Q = null;
        this.f11851X = null;
        this.f11852Y = null;
    }
}
