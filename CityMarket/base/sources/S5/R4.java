package S5;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C1557a7;
import com.google.android.gms.internal.measurement.C1574b7;
import com.google.android.gms.internal.measurement.C1657g5;
import com.google.android.gms.internal.measurement.C1674h5;
import com.google.android.gms.internal.measurement.C1693i7;
import com.google.android.gms.internal.measurement.C1743l7;
import com.google.android.gms.internal.measurement.C1928w6;
import com.google.android.gms.internal.measurement.C1945x6;
import com.google.android.gms.internal.measurement.C1962y6;
import com.google.android.gms.internal.measurement.C1979z6;
import com.google.android.gms.internal.measurement.N6;
import com.google.android.gms.internal.measurement.Q6;
import com.google.android.gms.internal.measurement.V6;
import com.google.android.gms.internal.measurement.zzadx;
import com.google.android.gms.internal.measurement.zzady;
import com.google.android.gms.internal.measurement.zzfe;
import com.google.android.gms.internal.measurement.zzff;
import com.google.android.gms.internal.measurement.zzfg;
import com.google.android.gms.internal.measurement.zzhb;
import com.google.android.gms.internal.measurement.zzhc;
import com.google.common.collect.AbstractC2396u;
import com.google.common.collect.C2385i;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.medallia.digital.mobilesdk.C2527f4;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class R4 extends G1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public E4 f7061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C6 f7062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArraySet f7063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReference f7065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f7066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public N6 f7067i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C1945x6 f7068j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicLong f7069k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f7070l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final I6 f7071m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7072n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C1138m4 f7073o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public K4 f7074p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C1107i4 f7075q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile ExecutorService f7076r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AtomicBoolean f7077s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C1193u4 f7078t;

    public R4(C1178s3 c1178s3) {
        super(c1178s3);
        this.f7063e = new CopyOnWriteArraySet();
        this.f7066h = new Object();
        this.f7072n = true;
        this.f7077s = new AtomicBoolean(false);
        this.f7078t = new C1193u4(this);
        this.f7065g = new AtomicReference();
        this.f7068j = C1945x6.f18467c;
        this.f7070l = -1L;
        this.f7069k = new AtomicLong(0L);
        this.f7071m = new I6(c1178s3);
    }

    public final void A(C1945x6 c1945x6, long j10, boolean z10, boolean z11) {
        g();
        h();
        C1178s3 c1178s3 = this.f7124a;
        C1042a3 c1042a3 = c1178s3.f7579e;
        C1178s3.k(c1042a3);
        C1945x6 c1945x6N = c1042a3.n();
        long j11 = this.f7070l;
        N2 n10 = c1178s3.f7580f;
        if (j10 <= j11) {
            if (C1945x6.m(c1945x6N.f18470b, c1945x6.f18470b)) {
                C1178s3.m(n10);
                n10.f7001l.b(c1945x6, "Dropped out-of-date consent setting, proposed settings");
                return;
            }
        }
        C1042a3 c1042a4 = c1178s3.f7579e;
        C1178s3.k(c1042a4);
        c1042a4.g();
        int i10 = c1945x6.f18470b;
        if (!C1945x6.m(i10, c1042a4.l().getInt("consent_source", 100))) {
            C1178s3.m(n10);
            n10.f7001l.b(Integer.valueOf(c1945x6.f18470b), "Lower precedence consent source ignored, proposed source");
            return;
        }
        SharedPreferences.Editor editorEdit = c1042a4.l().edit();
        editorEdit.putString("consent_settings", c1945x6.h());
        editorEdit.putInt("consent_source", i10);
        editorEdit.apply();
        C1178s3.m(n10);
        n10.f7003n.b(c1945x6, "Setting storage consent(FE)");
        this.f7070l = j10;
        if (c1178s3.q().r()) {
            final H5 h5Q = c1178s3.q();
            h5Q.g();
            h5Q.h();
            h5Q.v(new Runnable() { // from class: S5.G5
                @Override // java.lang.Runnable
                public final void run() {
                    H5 h10 = h5Q;
                    InterfaceC1219y2 interfaceC1219y2 = h10.f6900d;
                    C1178s3 c1178s4 = h10.f7124a;
                    if (interfaceC1219y2 == null) {
                        N2 n11 = c1178s4.f7580f;
                        C1178s3.m(n11);
                        n11.f6995f.a("Failed to send storage consent settings to service");
                        return;
                    }
                    try {
                        interfaceC1219y2.p2(h10.x(false));
                        h10.u();
                    } catch (RemoteException e10) {
                        N2 n12 = c1178s4.f7580f;
                        C1178s3.m(n12);
                        n12.f6995f.b(e10, "Failed to send storage consent settings to the service");
                    }
                }
            });
        } else {
            H5 h5Q2 = c1178s3.q();
            h5Q2.g();
            h5Q2.h();
            if (h5Q2.p()) {
                h5Q2.v(new RunnableC1153o5(h5Q2, h5Q2.x(false)));
            }
        }
        if (z11) {
            c1178s3.q().k(new AtomicReference());
        }
    }

    public final void B(Runnable runnable) {
        zzhb zzhbVar;
        h();
        C1178s3 c1178s3 = this.f7124a;
        N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        n10.f7003n.b(Thread.currentThread().getName(), "[sgtm] retrieveAndUploadBatchesBlocking called from");
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        if (v10.n()) {
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6995f.a("Cannot retrieve and upload batches from analytics worker thread");
            return;
        }
        V6 v11 = c1178s3.f7581g;
        C1178s3.m(v11);
        if (Thread.currentThread() == v11.f17759d) {
            N2 n12 = c1178s3.f7580f;
            C1178s3.m(n12);
            n12.f6995f.a("Cannot retrieve and upload batches from analytics network thread");
            return;
        }
        if (C1078f.a()) {
            N2 n13 = c1178s3.f7580f;
            C1178s3.m(n13);
            n13.f6995f.a("Cannot retrieve and upload batches from main thread");
            return;
        }
        N2 n14 = c1178s3.f7580f;
        C1178s3.m(n14);
        n14.f7003n.a("[sgtm] Started client-side batch upload work.");
        boolean z10 = false;
        int size = 0;
        int i10 = 0;
        while (!z10) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            N2 n15 = c1178s3.f7580f;
            C1178s3.m(n15);
            n15.f7003n.a("[sgtm] Getting upload batches from service (FE)");
            long jLongValue = ((Long) C1198v2.f7668D.a(null)).longValue();
            final AtomicReference atomicReference = new AtomicReference();
            V6 v12 = c1178s3.f7581g;
            C1178s3.m(v12);
            v12.r(atomicReference, jLongValue, "[sgtm] Getting upload batches", new Runnable() { // from class: S5.H4
                @Override // java.lang.Runnable
                public final void run() {
                    final H5 h5Q = this.f6897a.f7124a.q();
                    final V5 v5T = V5.t(zzhc.SGTM_CLIENT);
                    h5Q.g();
                    h5Q.h();
                    final E6 e6X = h5Q.x(false);
                    final AtomicReference atomicReference2 = atomicReference;
                    h5Q.v(new Runnable() { // from class: S5.E5
                        @Override // java.lang.Runnable
                        public final void run() {
                            H5 h10 = h5Q;
                            AtomicReference atomicReference3 = atomicReference2;
                            E6 e10 = e6X;
                            V5 v13 = v5T;
                            h10.getClass();
                            synchronized (atomicReference3) {
                                try {
                                    InterfaceC1219y2 interfaceC1219y2 = h10.f6900d;
                                    if (interfaceC1219y2 == null) {
                                        N2 n16 = h10.f7124a.f7580f;
                                        C1178s3.m(n16);
                                        n16.f6995f.a("[sgtm] Failed to get upload batches; not connected to service");
                                    } else {
                                        C3247p.h(e10);
                                        interfaceC1219y2.J0(e10, v13, new Z4(h10, atomicReference3));
                                        h10.u();
                                    }
                                } catch (RemoteException e11) {
                                    N2 n17 = h10.f7124a.f7580f;
                                    C1178s3.m(n17);
                                    n17.f6995f.b(e11, "[sgtm] Failed to get upload batches; remote exception");
                                    atomicReference3.notifyAll();
                                }
                            }
                        }
                    });
                }
            });
            final X5 x10 = (X5) atomicReference.get();
            if (c1178s3.f7578d.q(null, C1198v2.f7695Q0) && c1178s3.f7578d.q(null, C1198v2.f7716a1)) {
                final long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                N2 n16 = c1178s3.f7580f;
                C1178s3.m(n16);
                n16.f7003n.c(Integer.valueOf(x10 == null ? -1 : x10.f7149a.size()), Long.valueOf(jElapsedRealtime2), "[sgtm] Recording batch retrieval diagnostics. batch count, duration millis");
                V6 v13 = c1178s3.f7581g;
                C1178s3.m(v13);
                v13.q(new Runnable() { // from class: S5.G4
                    @Override // java.lang.Runnable
                    public final void run() {
                        R4 r10 = this.f6884a;
                        r10.I(jElapsedRealtime2, "fetch_sgtm_batches");
                        X5 x11 = x10;
                        if (x11 == null) {
                            r10.F("bundles_count_scheduled_for_upload", Collections.singletonMap("sgtm_client_failed_fetch", 1));
                            return;
                        }
                        List list = x11.f7149a;
                        if (list.isEmpty()) {
                            return;
                        }
                        r10.F("bundles_count_scheduled_for_upload", Collections.singletonMap("sgtm_client_fetched_batches", Integer.valueOf(list.size())));
                    }
                });
            } else {
                N2 n17 = c1178s3.f7580f;
                C1178s3.m(n17);
                n17.f7003n.a("[sgtm] Diagnostics not enabled, skipping batch retrieval diagnostics recording");
            }
            if (x10 == null) {
                break;
            }
            List list = x10.f7149a;
            if (list.isEmpty()) {
                break;
            }
            N2 n18 = c1178s3.f7580f;
            C1178s3.m(n18);
            n18.f7003n.b(Integer.valueOf(list.size()), "[sgtm] Retrieved upload batches. count");
            size += list.size();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                final T5 t10 = (T5) it.next();
                try {
                    URL url = new URI(t10.f7097c).toURL();
                    final AtomicReference atomicReference2 = new AtomicReference();
                    D2 d2S = this.f7124a.s();
                    d2S.h();
                    C3247p.h(d2S.f6793g);
                    String str = d2S.f6793g;
                    C1178s3 c1178s4 = this.f7124a;
                    N2 n19 = c1178s4.f7580f;
                    C1178s3.m(n19);
                    L2 l9 = n19.f7003n;
                    Long lValueOf = Long.valueOf(t10.f7095a);
                    l9.d("[sgtm] Uploading data from app. row_id, url, uncompressed size", lValueOf, t10.f7097c, Integer.valueOf(t10.f7096b.length));
                    if (!TextUtils.isEmpty(t10.f7101g)) {
                        N2 n20 = c1178s4.f7580f;
                        C1178s3.m(n20);
                        n20.f7003n.c(lValueOf, t10.f7101g, "[sgtm] Uploading data from app. row_id");
                    }
                    HashMap map = new HashMap();
                    Bundle bundle = t10.f7098d;
                    for (String str2 : bundle.keySet()) {
                        String string = bundle.getString(str2);
                        if (!TextUtils.isEmpty(string)) {
                            map.put(str2, string);
                        }
                    }
                    W4 w10 = c1178s4.f7589o;
                    C1178s3.m(w10);
                    byte[] bArr = t10.f7096b;
                    T4 t11 = new T4() { // from class: S5.J4
                        /* JADX WARN: Code duplicated, block: B:10:0x0016  */
                        /* JADX WARN: Code duplicated, block: B:11:0x002d A[PHI: r12
                          0x002d: PHI (r12v8 int) = (r12v1 int), (r12v0 int) binds: [B:9:0x0014, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Code duplicated, block: B:13:0x0062  */
                        /* JADX WARN: Code duplicated, block: B:14:0x0065  */
                        @Override // S5.T4
                        public final void a(int i11, Throwable th, byte[] bArr2) {
                            zzhb zzhbVar2;
                            R4 r10 = this.f6929a;
                            r10.g();
                            T5 t12 = t10;
                            if (i11 == 200 || i11 == 204) {
                                if (th == null) {
                                    N2 n21 = r10.f7124a.f7580f;
                                    C1178s3.m(n21);
                                    n21.f7003n.b(Long.valueOf(t12.f7095a), "[sgtm] Upload succeeded for row_id");
                                    zzhbVar2 = zzhb.SUCCESS;
                                } else {
                                    N2 n22 = r10.f7124a.f7580f;
                                    C1178s3.m(n22);
                                    n22.f6998i.d("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(t12.f7095a), Integer.valueOf(i11), th);
                                    if (Arrays.asList(((String) C1198v2.f7770v.a(null)).split(",")).contains(String.valueOf(i11))) {
                                        zzhbVar2 = zzhb.BACKOFF;
                                    } else {
                                        zzhbVar2 = zzhb.FAILURE;
                                    }
                                }
                            } else if (i11 == 304) {
                                i11 = 304;
                                if (th == null) {
                                    N2 n23 = r10.f7124a.f7580f;
                                    C1178s3.m(n23);
                                    n23.f7003n.b(Long.valueOf(t12.f7095a), "[sgtm] Upload succeeded for row_id");
                                    zzhbVar2 = zzhb.SUCCESS;
                                } else {
                                    N2 n24 = r10.f7124a.f7580f;
                                    C1178s3.m(n24);
                                    n24.f6998i.d("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(t12.f7095a), Integer.valueOf(i11), th);
                                    if (Arrays.asList(((String) C1198v2.f7770v.a(null)).split(",")).contains(String.valueOf(i11))) {
                                        zzhbVar2 = zzhb.BACKOFF;
                                    } else {
                                        zzhbVar2 = zzhb.FAILURE;
                                    }
                                }
                            } else {
                                N2 n25 = r10.f7124a.f7580f;
                                C1178s3.m(n25);
                                n25.f6998i.d("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(t12.f7095a), Integer.valueOf(i11), th);
                                if (Arrays.asList(((String) C1198v2.f7770v.a(null)).split(",")).contains(String.valueOf(i11))) {
                                    zzhbVar2 = zzhb.BACKOFF;
                                } else {
                                    zzhbVar2 = zzhb.FAILURE;
                                }
                            }
                            AtomicReference atomicReference3 = atomicReference2;
                            final H5 h5Q = r10.f7124a.q();
                            long j10 = t12.f7095a;
                            final C1086g c1086g = new C1086g(j10, zzhbVar2.zza(), t12.f7100f);
                            h5Q.g();
                            h5Q.h();
                            final E6 e6X = h5Q.x(true);
                            h5Q.v(new Runnable() { // from class: S5.F5
                                @Override // java.lang.Runnable
                                public final void run() {
                                    E6 e10 = e6X;
                                    C1086g c1086g2 = c1086g;
                                    H5 h10 = h5Q;
                                    InterfaceC1219y2 interfaceC1219y2 = h10.f6900d;
                                    C1178s3 c1178s5 = h10.f7124a;
                                    if (interfaceC1219y2 == null) {
                                        N2 n26 = c1178s5.f7580f;
                                        C1178s3.m(n26);
                                        n26.f6995f.a("[sgtm] Discarding data. Failed to update batch upload status.");
                                        return;
                                    }
                                    try {
                                        interfaceC1219y2.y(e10, c1086g2);
                                        h10.u();
                                    } catch (RemoteException e11) {
                                        N2 n27 = c1178s5.f7580f;
                                        C1178s3.m(n27);
                                        n27.f6995f.c(Long.valueOf(c1086g2.f7292a), e11, "[sgtm] Failed to update batch upload status, rowId, exception");
                                    }
                                }
                            });
                            N2 n26 = r10.f7124a.f7580f;
                            C1178s3.m(n26);
                            n26.f7003n.c(Long.valueOf(j10), zzhbVar2, "[sgtm] Updated status for row_id");
                            synchronized (atomicReference3) {
                                atomicReference3.set(zzhbVar2);
                                atomicReference3.notifyAll();
                            }
                        }
                    };
                    w10.i();
                    C3247p.h(url);
                    C3247p.h(bArr);
                    V6 v14 = w10.f7124a.f7581g;
                    C1178s3.m(v14);
                    v14.t(new V4(w10, str, url, bArr, map, t11));
                    try {
                        z6 z6Var = c1178s4.f7583i;
                        C1178s3.k(z6Var);
                        C1178s3 c1178s5 = z6Var.f7124a;
                        c1178s5.f7585k.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j10 = jCurrentTimeMillis + C2527f4.b.f24736b;
                        synchronized (atomicReference2) {
                            for (long jCurrentTimeMillis2 = C2527f4.b.f24736b; atomicReference2.get() == null && jCurrentTimeMillis2 > 0; jCurrentTimeMillis2 = j10 - System.currentTimeMillis()) {
                                try {
                                    atomicReference2.wait(jCurrentTimeMillis2);
                                    c1178s5.f7585k.getClass();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    } catch (InterruptedException unused) {
                        N2 n21 = this.f7124a.f7580f;
                        C1178s3.m(n21);
                        n21.f6998i.a("[sgtm] Interrupted waiting for uploading batch");
                    }
                    zzhbVar = atomicReference2.get() == null ? zzhb.UNKNOWN : (zzhb) atomicReference2.get();
                } catch (MalformedURLException | URISyntaxException e10) {
                    N2 n22 = this.f7124a.f7580f;
                    C1178s3.m(n22);
                    n22.f6995f.d("[sgtm] Bad upload url for row_id", t10.f7097c, Long.valueOf(t10.f7095a), e10);
                    zzhbVar = zzhb.FAILURE;
                }
                if (zzhbVar != zzhb.SUCCESS) {
                    if (zzhbVar == zzhb.BACKOFF) {
                        z10 = true;
                        break;
                    }
                } else {
                    i10++;
                }
            }
        }
        N2 n23 = c1178s3.f7580f;
        C1178s3.m(n23);
        n23.f7003n.c(Integer.valueOf(size), Integer.valueOf(i10), "[sgtm] Completed client-side batch upload work. total, success");
        runnable.run();
    }

    public final void C(Boolean bool, boolean z10) {
        g();
        h();
        C1178s3 c1178s3 = this.f7124a;
        N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        n10.f7002m.b(bool, "Setting app measurement enabled (FE)");
        C1042a3 c1042a3 = c1178s3.f7579e;
        C1178s3.k(c1042a3);
        c1042a3.g();
        SharedPreferences.Editor editorEdit = c1042a3.l().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
        if (z10) {
            c1042a3.g();
            SharedPreferences.Editor editorEdit2 = c1042a3.l().edit();
            if (bool != null) {
                editorEdit2.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit2.remove("measurement_enabled_from_api");
            }
            editorEdit2.apply();
        }
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        v10.g();
        if (c1178s3.f7569A || !(bool == null || bool.booleanValue())) {
            D();
        }
    }

    public final void D() {
        g();
        C1178s3 c1178s3 = this.f7124a;
        C1042a3 c1042a3 = c1178s3.f7579e;
        C1178s3.k(c1042a3);
        String strA = c1042a3.f7198m.a();
        if (strA != null) {
            boolean zEquals = "unset".equals(strA);
            p370x5.b bVar = c1178s3.f7585k;
            if (zEquals) {
                bVar.getClass();
                v("app", System.currentTimeMillis(), null, "_npa");
            } else {
                Long lValueOf = Long.valueOf(true != "true".equals(strA) ? 0L : 1L);
                bVar.getClass();
                v("app", System.currentTimeMillis(), lValueOf, "_npa");
            }
        }
        boolean zG = c1178s3.g();
        N2 n10 = c1178s3.f7580f;
        if (!zG || !this.f7072n) {
            C1178s3.m(n10);
            n10.f7002m.a("Updating Scion state (FE)");
            H5 h5Q = c1178s3.q();
            h5Q.g();
            h5Q.h();
            h5Q.v(new RunnableC1146n5(h5Q, h5Q.x(true)));
            return;
        }
        C1178s3.m(n10);
        n10.f7002m.a("Recording app launch after enabling measurement for the first time (FE)");
        w();
        C1743l7 c1743l7 = c1178s3.f7582h;
        C1178s3.l(c1743l7);
        c1743l7.f18137e.h();
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        v10.q(new RunnableC1091g4(this));
    }

    public final void E() {
        C1178s3 c1178s3 = this.f7124a;
        if (c1178s3.f7578d.q(null, C1198v2.f7697R0)) {
            C1191u2 c1191u2 = C1198v2.f7713Z0;
            C1133m c1133m = c1178s3.f7578d;
            if (c1133m.q(null, c1191u2)) {
                if (!c1133m.q(null, C1198v2.f7699S0)) {
                    c1178s3.q().z(Collections.singletonList(new C1181t("event_dropped_count", "invalid_event_name", 1, 0L)));
                    return;
                }
                N6 n6H = H();
                synchronized (n6H) {
                    n6H.b("event_dropped_count", "invalid_event_name", 1, 0L);
                }
                H().c();
            }
        }
    }

    public final void F(String str, Map map) {
        g();
        if (!this.f7124a.f7578d.q(null, C1198v2.f7699S0)) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new C1181t(str, (String) entry.getKey(), ((Integer) entry.getValue()).intValue(), 0L));
            }
            this.f7124a.q().z(arrayList);
            return;
        }
        N6 n6H = H();
        for (Map.Entry entry2 : map.entrySet()) {
            String str2 = (String) entry2.getKey();
            int iIntValue = ((Integer) entry2.getValue()).intValue();
            synchronized (n6H) {
                n6H.b(str, str2, iIntValue, 0L);
            }
        }
        n6H.c();
    }

    public final void G(String str) {
        F(str, Collections.singletonMap("", 1));
    }

    public final N6 H() {
        N6 n10;
        synchronized (this) {
            try {
                if (this.f7067i == null) {
                    this.f7067i = new N6(this);
                }
                n10 = this.f7067i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return n10;
    }

    public final void I(long j10, String str) {
        g();
        if (this.f7124a.f7578d.q(null, C1198v2.f7699S0)) {
            N6 n6H = H();
            synchronized (n6H) {
                n6H.b("execution_time_millis", str, 1, j10);
            }
            n6H.c();
        }
    }

    public final void J() {
        C1178s3 c1178s3 = this.f7124a;
        if (!(c1178s3.f7575a.getApplicationContext() instanceof Application) || this.f7061c == null) {
            return;
        }
        ((Application) c1178s3.f7575a.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f7061c);
    }

    public final void K(Bundle bundle, int i10, long j10) {
        Object obj;
        String string;
        h();
        C1945x6 c1945x6 = C1945x6.f18467c;
        zzfg[] zzfgVarArrZzb = zzff.STORAGE.zzb();
        int length = zzfgVarArrZzb.length;
        int i11 = 0;
        while (true) {
            obj = null;
            if (i11 >= length) {
                break;
            }
            String str = zzfgVarArrZzb[i11].zze;
            if (bundle.containsKey(str) && (string = bundle.getString(str)) != null) {
                if (string.equals("granted")) {
                    obj = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    obj = Boolean.FALSE;
                }
                if (obj == null) {
                    obj = string;
                    break;
                }
            }
            i11++;
        }
        C1178s3 c1178s3 = this.f7124a;
        if (obj != null) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f7000k.b(obj, "Ignoring invalid consent setting");
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f7000k.a("Valid consent values are 'granted', 'denied'");
        }
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        boolean zN = v10.n();
        C1945x6 c1945x6C = C1945x6.c(i10, bundle);
        Iterator it = c1945x6C.f18469a.values().iterator();
        while (it.hasNext()) {
            if (((zzfe) it.next()) != zzfe.UNINITIALIZED) {
                l(c1945x6C, zN);
                break;
            }
        }
        C1928w6 c1928w6D = C1928w6.d(i10, bundle);
        Iterator it2 = c1928w6D.f18446e.values().iterator();
        while (it2.hasNext()) {
            if (((zzfe) it2.next()) != zzfe.UNINITIALIZED) {
                k(c1928w6D, zN);
                break;
            }
        }
        Boolean boolE = C1928w6.e(bundle);
        if (boolE != null) {
            String str2 = i10 == -30 ? "tcf" : "app";
            if (zN) {
                v(str2, j10, boolE.toString(), "allow_personalized_ads");
            } else {
                u(str2, "allow_personalized_ads", boolE.toString(), false, j10);
            }
        }
    }

    @Override // S5.G1
    public final boolean j() {
        return false;
    }

    public final void k(C1928w6 c1928w6, boolean z10) {
        A4 a10 = new A4(this, c1928w6);
        if (z10) {
            g();
            a10.run();
        } else {
            V6 v10 = this.f7124a.f7581g;
            C1178s3.m(v10);
            v10.q(a10);
        }
    }

    public final void l(C1945x6 c1945x6, boolean z10) {
        boolean z11;
        C1945x6 c1945x7;
        boolean z12;
        boolean z13;
        h();
        int i10 = c1945x6.f18470b;
        if (i10 != -10) {
            zzfe zzfeVar = (zzfe) c1945x6.f18469a.get(zzfg.AD_STORAGE);
            if (zzfeVar == null) {
                zzfeVar = zzfe.UNINITIALIZED;
            }
            zzfe zzfeVar2 = zzfe.UNINITIALIZED;
            if (zzfeVar == zzfeVar2) {
                zzfe zzfeVar3 = (zzfe) c1945x6.f18469a.get(zzfg.ANALYTICS_STORAGE);
                if (zzfeVar3 == null) {
                    zzfeVar3 = zzfeVar2;
                }
                if (zzfeVar3 == zzfeVar2) {
                    N2 n10 = this.f7124a.f7580f;
                    C1178s3.m(n10);
                    n10.f7000k.a("Ignoring empty consent settings");
                    return;
                }
            }
        }
        synchronized (this.f7066h) {
            try {
                z11 = false;
                if (C1945x6.m(i10, this.f7068j.f18470b)) {
                    C1945x6 c1945x8 = this.f7068j;
                    EnumMap enumMap = c1945x6.f18469a;
                    zzfg[] zzfgVarArr = (zzfg[]) enumMap.keySet().toArray(new zzfg[0]);
                    int length = zzfgVarArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            z12 = false;
                            break;
                        }
                        zzfg zzfgVar = zzfgVarArr[i11];
                        zzfe zzfeVar4 = (zzfe) enumMap.get(zzfgVar);
                        zzfe zzfeVar5 = (zzfe) c1945x8.f18469a.get(zzfgVar);
                        zzfe zzfeVar6 = zzfe.DENIED;
                        if (zzfeVar4 == zzfeVar6 && zzfeVar5 != zzfeVar6) {
                            z12 = true;
                            break;
                        }
                        i11++;
                    }
                    zzfg zzfgVar2 = zzfg.ANALYTICS_STORAGE;
                    if (c1945x6.j(zzfgVar2) && !this.f7068j.j(zzfgVar2)) {
                        z11 = true;
                    }
                    C1945x6 c1945x6L = c1945x6.l(this.f7068j);
                    this.f7068j = c1945x6L;
                    c1945x7 = c1945x6L;
                    z13 = z11;
                    z11 = true;
                } else {
                    c1945x7 = c1945x6;
                    z12 = false;
                    z13 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z11) {
            N2 n11 = this.f7124a.f7580f;
            C1178s3.m(n11);
            n11.f7001l.b(c1945x7, "Ignoring lower-priority consent settings, proposed settings");
            return;
        }
        long andIncrement = this.f7069k.getAndIncrement();
        if (z12) {
            this.f7065g.set(null);
            B4 b10 = new B4(this, c1945x7, andIncrement, z13);
            if (z10) {
                g();
                b10.run();
                return;
            } else {
                V6 v10 = this.f7124a.f7581g;
                C1178s3.m(v10);
                v10.s(b10);
                return;
            }
        }
        C4 c10 = new C4(this, c1945x7, andIncrement, z13);
        if (z10) {
            g();
            c10.run();
        } else if (i10 == 30 || i10 == -10) {
            V6 v11 = this.f7124a.f7581g;
            C1178s3.m(v11);
            v11.s(c10);
        } else {
            V6 v12 = this.f7124a.f7581g;
            C1178s3.m(v12);
            v12.q(c10);
        }
    }

    public final C1140n m() {
        g();
        H5 h5Q = this.f7124a.q();
        h5Q.g();
        h5Q.h();
        InterfaceC1219y2 interfaceC1219y2 = h5Q.f6900d;
        C1178s3 c1178s3 = h5Q.f7124a;
        if (interfaceC1219y2 == null) {
            h5Q.m();
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f7002m.a("Failed to get consents; not connected to service yet.");
            return null;
        }
        try {
            C1140n c1140nT3 = interfaceC1219y2.t3(h5Q.x(false));
            h5Q.u();
            return c1140nT3;
        } catch (RemoteException e10) {
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6995f.b(e10, "Failed to get consents; remote exception");
            return null;
        }
    }

    public final void n(final Runnable runnable) {
        h();
        C1178s3 c1178s3 = this.f7124a;
        N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        n10.f7003n.b(Thread.currentThread().getName(), "[sgtm] retrieveAndUploadBatches called from");
        if (!c1178s3.f7578d.q(null, C1198v2.f7684L)) {
            B(runnable);
            return;
        }
        if (!this.f7077s.compareAndSet(false, true)) {
            N2 n11 = this.f7124a.f7580f;
            C1178s3.m(n11);
            n11.f7003n.b(Thread.currentThread().getName(), "[sgtm] Already retrieving batches, skip this call from");
            runnable.run();
            return;
        }
        try {
            ExecutorService executorServiceUnconfigurableExecutorService = this.f7076r;
            if (executorServiceUnconfigurableExecutorService == null) {
                synchronized (this) {
                    try {
                        executorServiceUnconfigurableExecutorService = this.f7076r;
                        if (executorServiceUnconfigurableExecutorService == null) {
                            C1657g5 c1657g5 = C1674h5.f18044a;
                            ThreadFactoryC1075e4 threadFactoryC1075e4 = new ThreadFactoryC1075e4(this);
                            c1657g5.getClass();
                            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactoryC1075e4);
                            threadPoolExecutor.allowCoreThreadTimeOut(true);
                            executorServiceUnconfigurableExecutorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
                            this.f7076r = executorServiceUnconfigurableExecutorService;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            executorServiceUnconfigurableExecutorService.execute(new Runnable() { // from class: S5.F4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Runnable runnable2 = runnable;
                    R4 r10 = this.f6873a;
                    AtomicBoolean atomicBoolean = r10.f7077s;
                    try {
                        r10.B(runnable2);
                    } finally {
                        atomicBoolean.set(false);
                    }
                }
            });
        } catch (RejectedExecutionException e10) {
            N2 n12 = this.f7124a.f7580f;
            C1178s3.m(n12);
            n12.f6998i.b(e10, "[sgtm] Failed to schedule batch upload");
            this.f7077s.set(false);
            runnable.run();
        }
    }

    public final void o(C1945x6 c1945x6) {
        g();
        boolean z10 = (c1945x6.j(zzfg.ANALYTICS_STORAGE) && c1945x6.j(zzfg.AD_STORAGE)) || this.f7124a.q().p();
        C1178s3 c1178s3 = this.f7124a;
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        v10.g();
        if (z10 != c1178s3.f7569A) {
            V6 v11 = c1178s3.f7581g;
            C1178s3.m(v11);
            v11.g();
            c1178s3.f7569A = z10;
            C1042a3 c1042a3 = this.f7124a.f7579e;
            C1178s3.k(c1042a3);
            c1042a3.g();
            Boolean boolValueOf = c1042a3.l().contains("measurement_enabled_from_api") ? Boolean.valueOf(c1042a3.l().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z10 || boolValueOf == null || boolValueOf.booleanValue()) {
                C(Boolean.valueOf(z10), false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
    
        if (r6 > 500) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0089, code lost:
    
        if (r7 > 500) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(java.lang.String r26, java.lang.String r27, android.os.Bundle r28, boolean r29, boolean r30, long r31, long r33) {
        /*
            Method dump skipped, instruction units count: 493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: S5.R4.p(java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean, long, long):void");
    }

    public final void q() {
        String str;
        String str2;
        com.google.common.collect.W wA;
        C1962y6 c1962y6;
        R4 r10;
        g();
        C1178s3 c1178s3 = this.f7124a;
        N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        n10.f7002m.a("Handle tcf update.");
        C1042a3 c1042a3 = c1178s3.f7579e;
        C1178s3.k(c1042a3);
        C1979z6 c1979z6 = new C1979z6(c1042a3.m());
        if (c1979z6.f18543o) {
            zzadx zzadxVar = zzadx.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
            com.google.common.collect.W w10 = c1979z6.f18530b;
            zzady zzadyVar = (zzady) w10.get(zzadxVar);
            zzadx zzadxVar2 = zzadx.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
            zzady zzadyVar2 = (zzady) w10.get(zzadxVar2);
            zzadx zzadxVar3 = zzadx.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
            zzady zzadyVar3 = (zzady) w10.get(zzadxVar3);
            str = "0";
            zzadx zzadxVar4 = zzadx.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
            zzady zzadyVar4 = (zzady) w10.get(zzadxVar4);
            str2 = "1";
            AbstractC2396u.a aVar = new AbstractC2396u.a();
            aVar.b("Version", "2");
            aVar.b("VendorConsent", true != c1979z6.f18541m ? str : str2);
            aVar.b("VendorLegitimateInterest", true != c1979z6.f18542n ? str : str2);
            aVar.b("gdprApplies", c1979z6.f18535g != 1 ? str : str2);
            aVar.b("EnableAdvertiserConsentMode", c1979z6.f18534f != 1 ? str : str2);
            aVar.b("PolicyVersion", String.valueOf(c1979z6.f18536h));
            aVar.b("CmpSdkID", String.valueOf(c1979z6.f18533e));
            aVar.b("PurposeOneTreatment", c1979z6.f18537i != 1 ? str : str2);
            aVar.b("PublisherCC", c1979z6.f18538j);
            aVar.b("PublisherRestrictions1", String.valueOf(zzadyVar != null ? zzadyVar.zza() : zzady.PURPOSE_RESTRICTION_UNDEFINED.zza()));
            aVar.b("PublisherRestrictions3", String.valueOf(zzadyVar2 != null ? zzadyVar2.zza() : zzady.PURPOSE_RESTRICTION_UNDEFINED.zza()));
            aVar.b("PublisherRestrictions4", String.valueOf(zzadyVar3 != null ? zzadyVar3.zza() : zzady.PURPOSE_RESTRICTION_UNDEFINED.zza()));
            aVar.b("PublisherRestrictions7", String.valueOf(zzadyVar4 != null ? zzadyVar4.zza() : zzady.PURPOSE_RESTRICTION_UNDEFINED.zza()));
            String strC = c1979z6.c(zzadxVar);
            String strC2 = c1979z6.c(zzadxVar2);
            String strC3 = c1979z6.c(zzadxVar3);
            String strC4 = c1979z6.c(zzadxVar4);
            C2385i.a("Purpose1", strC);
            C2385i.a("Purpose3", strC2);
            C2385i.a("Purpose4", strC3);
            C2385i.a("Purpose7", strC4);
            aVar.c(com.google.common.collect.W.d(4, new Object[]{"Purpose1", strC, "Purpose3", strC2, "Purpose4", strC3, "Purpose7", strC4}, null).entrySet());
            aVar.c(com.google.common.collect.W.d(5, new Object[]{"AuthorizePurpose1", true != c1979z6.a(zzadxVar) ? str : str2, "AuthorizePurpose3", true != c1979z6.a(zzadxVar2) ? str : str2, "AuthorizePurpose4", true != c1979z6.a(zzadxVar3) ? str : str2, "AuthorizePurpose7", true != c1979z6.a(zzadxVar4) ? str : str2, "PurposeDiagnostics", new String(c1979z6.f18532d)}, null).entrySet());
            wA = aVar.a(true);
        } else {
            wA = com.google.common.collect.W.f20806g;
            str = "0";
            str2 = "1";
        }
        C1962y6 c1962y7 = new C1962y6(wA);
        N2 n11 = c1178s3.f7580f;
        C1178s3.m(n11);
        L2 l9 = n11.f7003n;
        l9.b(c1962y7, "Tcf preferences read");
        c1042a3.g();
        String string = c1042a3.l().getString("stored_tcf_param", "");
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(string)) {
            c1962y6 = new C1962y6(map);
        } else {
            for (String str3 : string.split(";")) {
                String[] strArrSplit = str3.split(ContainerUtils.KEY_VALUE_DELIMITER);
                if (strArrSplit.length >= 2 && C1979z6.f18528p.contains(strArrSplit[0])) {
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            c1962y6 = new C1962y6(map);
        }
        c1042a3.g();
        String string2 = c1042a3.l().getString("stored_tcf_param", "");
        String strA = c1962y7.a();
        if (strA.equals(string2)) {
            return;
        }
        SharedPreferences.Editor editorEdit = c1042a3.l().edit();
        editorEdit.putString("stored_tcf_param", strA);
        editorEdit.apply();
        Bundle bundleB = c1962y7.b();
        C1178s3.m(n11);
        l9.b(bundleB, "Consent generated from Tcf");
        if (bundleB != Bundle.EMPTY) {
            c1178s3.f7585k.getClass();
            r10 = this;
            r10.K(bundleB, -30, System.currentTimeMillis());
        } else {
            r10 = this;
        }
        Bundle bundle = new Bundle();
        HashMap map2 = c1962y6.f18490a;
        String str4 = (map2.isEmpty() || ((String) map2.get("Version")) != null) ? str : str2;
        Bundle bundleB2 = c1962y7.b();
        Bundle bundleB3 = c1962y6.b();
        bundle.putString("_tcfm", str4.concat((bundleB2.size() == bundleB3.size() && Objects.equals(bundleB2.getString("ad_storage"), bundleB3.getString("ad_storage")) && Objects.equals(bundleB2.getString("ad_personalization"), bundleB3.getString("ad_personalization")) && Objects.equals(bundleB2.getString("ad_user_data"), bundleB3.getString("ad_user_data"))) ? str : str2));
        HashMap map3 = c1962y7.f18490a;
        String str5 = (String) map3.get("PurposeDiagnostics");
        if (TextUtils.isEmpty(str5)) {
            str5 = "200000";
        }
        bundle.putString("_tcfd2", str5);
        String str6 = str2;
        StringBuilder sb2 = new StringBuilder(str6);
        int i10 = -1;
        try {
            String str7 = (String) map3.get("CmpSdkID");
            if (!TextUtils.isEmpty(str7)) {
                i10 = Integer.parseInt(str7);
            }
        } catch (NumberFormatException unused) {
        }
        if (i10 < 0 || i10 > 4095) {
            sb2.append("00");
        } else {
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i10 >> 6));
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i10 & 63));
        }
        int iC = c1962y7.c();
        if (iC < 0 || iC > 63) {
            sb2.append('0');
        } else {
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(iC));
        }
        int i11 = true != str6.equals(map3.get("gdprApplies")) ? 0 : 2;
        int i12 = i11 | 4;
        if (str6.equals(map3.get("EnableAdvertiserConsentMode"))) {
            i12 = i11 | 12;
        }
        sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i12));
        bundle.putString("_tcfd", sb2.toString());
        r10.r("auto", "_tcf", bundle);
    }

    public final void r(String str, String str2, Bundle bundle) {
        g();
        C1178s3 c1178s3 = this.f7124a;
        c1178s3.f7585k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1178s3.f7585k.getClass();
        s(str, str2, bundle, jCurrentTimeMillis, SystemClock.elapsedRealtime());
    }

    public final void s(String str, String str2, Bundle bundle, long j10, long j11) {
        g();
        t(str, str2, j10, j11, bundle, true, this.f7062d == null || z6.N(str2), true, null);
    }

    /* JADX WARN: Code duplicated, block: B:146:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:150:0x0421  */
    /* JADX WARN: Code duplicated, block: B:153:0x0431  */
    /* JADX WARN: Code duplicated, block: B:156:0x0464  */
    /* JADX WARN: Code duplicated, block: B:158:0x046c  */
    /* JADX WARN: Code duplicated, block: B:160:0x0479  */
    /* JADX WARN: Code duplicated, block: B:161:0x0482  */
    /* JADX WARN: Code duplicated, block: B:163:0x0487  */
    /* JADX WARN: Code duplicated, block: B:164:0x0494  */
    /* JADX WARN: Code duplicated, block: B:166:0x0498  */
    /* JADX WARN: Code duplicated, block: B:167:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:169:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:171:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:176:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:178:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:179:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:182:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:185:0x0526  */
    /* JADX WARN: Code duplicated, block: B:187:0x0538  */
    /* JADX WARN: Code duplicated, block: B:190:0x0557  */
    /* JADX WARN: Code duplicated, block: B:193:0x0563 A[LOOP:2: B:191:0x055d->B:193:0x0563, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:213:0x0583 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void t(String str, String str2, long j10, long j11, Bundle bundle, boolean z10, boolean z11, boolean z12, String str3) {
        boolean z13;
        C1178s3 c1178s3;
        String str4;
        ArrayList arrayList;
        C1178s3 c1178s4;
        C1042a3 c1042a3;
        long j12;
        ArrayList arrayList2;
        int size;
        int i10;
        boolean z14;
        int i11;
        int i12;
        C1693i7 c1693i7;
        Bundle bundleP;
        String str5;
        Bundle bundle2;
        String str6;
        String str7;
        com.google.android.gms.internal.measurement.K6 k6P;
        byte[] bArrMarshall;
        boolean zN;
        Iterator it;
        String str8;
        Object obj;
        Bundle[] bundleArr;
        C1042a3 c1042a4;
        int length;
        C3247p.e(str);
        C3247p.h(bundle);
        g();
        h();
        C1178s3 c1178s5 = this.f7124a;
        if (!c1178s5.g()) {
            N2 n10 = this.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f7002m.a("Event not sent since app measurement is disabled");
            return;
        }
        C1178s3 c1178s6 = this.f7124a;
        List list = c1178s6.s().f6797k;
        if (list != null && !list.contains(str2)) {
            C1178s3 c1178s7 = this.f7124a;
            N2 n11 = c1178s7.f7580f;
            C1178s3.m(n11);
            n11.f7002m.c(str2, str, "Dropping non-safelisted event. event name, origin");
            if (c1178s7.f7578d.q(null, C1198v2.f7697R0) && c1178s7.f7578d.q(null, C1198v2.f7705V0)) {
                if (!c1178s7.f7578d.q(null, C1198v2.f7699S0)) {
                    c1178s6.q().z(Collections.singletonList(new C1181t("event_dropped_count", "not_safelisted", 1, 0L)));
                    return;
                }
                N6 n6H = H();
                synchronized (n6H) {
                    n6H.b("event_dropped_count", "not_safelisted", 1, 0L);
                }
                H().c();
                return;
            }
            return;
        }
        if (!this.f7064f) {
            this.f7064f = true;
            try {
                try {
                    (!c1178s5.f7576b ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, this.f7124a.f7575a.getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, this.f7124a.f7575a);
                } catch (Exception e10) {
                    N2 n12 = this.f7124a.f7580f;
                    C1178s3.m(n12);
                    n12.f6998i.b(e10, "Failed to invoke Tag Manager's initialize() method");
                }
            } catch (ClassNotFoundException unused) {
                N2 n13 = this.f7124a.f7580f;
                C1178s3.m(n13);
                n13.f7001l.a("Tag Manager is not found and thus will not be used");
            }
        }
        C1178s3 c1178s8 = this.f7124a;
        if (!c1178s8.f7578d.q(null, C1198v2.f7691O0) && "_cmp".equals(str2) && bundle.containsKey("gclid")) {
            String string = bundle.getString("gclid");
            c1178s8.f7585k.getClass();
            v("auto", System.currentTimeMillis(), string, "_lgclid");
        }
        if (z10) {
            String[] strArr = z6.f7851i;
            int length2 = strArr.length;
            if (!strArr[0].equals(str2)) {
                z6 z6Var = c1178s8.f7583i;
                C1178s3.k(z6Var);
                C1042a3 c1042a5 = c1178s8.f7579e;
                C1178s3.k(c1042a5);
                z6Var.w(bundle, c1042a5.f7208w.a());
            }
        }
        if (!z12 && !"_iap".equals(str2)) {
            C1178s3 c1178s9 = this.f7124a;
            z6 z6Var2 = c1178s9.f7583i;
            C1178s3.k(z6Var2);
            int i13 = 2;
            if (z6Var2.p0("event", str2)) {
                if (z6Var2.r0("event", Z3.f7173a, Z3.f7174b, str2)) {
                    z6Var2.f7124a.getClass();
                    if (z6Var2.s0(40, "event", str2)) {
                        i13 = 0;
                    }
                } else {
                    i13 = 13;
                }
            }
            if (i13 != 0) {
                N2 n14 = c1178s8.f7580f;
                C1178s3.m(n14);
                n14.f6997h.b(c1178s8.f7584j.a(str2), "Invalid public event name. Event will not be logged (FE)");
                C1178s3.k(c1178s9.f7583i);
                String strQ = z6.q(40, str2, true);
                length = str2 != null ? str2.length() : 0;
                C1178s3.k(c1178s9.f7583i);
                z6.A(this.f7078t, null, i13, "_ev", strQ, length);
                E();
                return;
            }
        }
        C1178s3 c1178s10 = this.f7124a;
        C1693i7 c1693i8 = c1178s10.f7586l;
        C1178s3.l(c1693i8);
        C1574b7 c1574b7N = c1693i8.n(false);
        if (c1574b7N != null && !bundle.containsKey("_sc")) {
            c1574b7N.f17904d = true;
        }
        z6.i0(c1574b7N, bundle, z10 && !z12);
        boolean zEquals = "am".equals(str);
        boolean zN2 = z6.N(str2);
        if (!z10 || this.f7062d == null || zN2) {
            z13 = zEquals;
        } else {
            if (!zEquals) {
                N2 n15 = c1178s8.f7580f;
                C1178s3.m(n15);
                n15.f7002m.c(c1178s8.f7584j.a(str2), c1178s8.f7584j.e(bundle), "Passing event to registered event handler (FE)");
                C3247p.h(this.f7062d);
                C6 c10 = this.f7062d;
                c10.getClass();
                try {
                    c10.f6785a.I(str, str2, bundle, j10);
                    return;
                } catch (RemoteException e11) {
                    C1178s3 c1178s11 = c10.f6786b.f19462e;
                    if (c1178s11 != null) {
                        N2 n16 = c1178s11.f7580f;
                        C1178s3.m(n16);
                        n16.f6998i.b(e11, "Event interceptor threw exception");
                        return;
                    }
                    return;
                }
            }
            z13 = true;
        }
        C1178s3 c1178s12 = this.f7124a;
        if (c1178s12.i()) {
            z6 z6Var3 = c1178s8.f7583i;
            C1178s3.k(z6Var3);
            int iT0 = z6Var3.t0(str2);
            if (iT0 != 0) {
                N2 n17 = c1178s8.f7580f;
                C1178s3.m(n17);
                n17.f6997h.b(c1178s8.f7584j.a(str2), "Invalid event name. Event will not be logged (FE)");
                C1178s3.k(c1178s8.f7583i);
                String strQ2 = z6.q(40, str2, true);
                length = str2 != null ? str2.length() : 0;
                C1178s3.k(c1178s12.f7583i);
                z6.A(this.f7078t, str3, iT0, "_ev", strQ2, length);
                E();
                return;
            }
            String str9 = "_o";
            List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList("_o", "_sn", "_sc", "_si"));
            C1133m c1133m = c1178s8.f7578d;
            C1191u2 c1191u2 = C1198v2.f7699S0;
            Q6 q6H = c1133m.q(null, c1191u2) ? H() : Q6.f17649a;
            z6 z6Var4 = c1178s8.f7583i;
            C1178s3.k(z6Var4);
            Bundle bundleT = z6Var4.t(str3, str2, bundle, listUnmodifiableList, z12, q6H);
            if (c1178s8.f7578d.q(null, c1191u2)) {
                H().c();
            }
            C3247p.h(bundleT);
            C1693i7 c1693i9 = c1178s10.f7586l;
            C1178s3.l(c1693i9);
            C1574b7 c1574b7N2 = c1693i9.n(false);
            String str10 = Constants.FIREBASE_APPLICATION_EXCEPTION;
            if (c1574b7N2 == null || !Constants.FIREBASE_APPLICATION_EXCEPTION.equals(str2)) {
                c1178s3 = c1178s10;
            } else {
                C1743l7 c1743l7 = c1178s10.f7582h;
                C1178s3.l(c1743l7);
                C1557a7 c1557a7 = c1743l7.f18138f;
                c1557a7.f7124a.f7585k.getClass();
                c1178s3 = c1178s10;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j13 = jElapsedRealtime - c1557a7.f17877c;
                c1557a7.f17877c = jElapsedRealtime;
                if (j13 > 0) {
                    z6 z6Var5 = c1178s8.f7583i;
                    C1178s3.k(z6Var5);
                    z6Var5.V(bundleT, j13);
                }
            }
            if (!"auto".equals(str)) {
                str4 = str2;
                if ("_ssr".equals(str4)) {
                    z6 z6Var6 = c1178s8.f7583i;
                    C1178s3.k(z6Var6);
                    String string2 = bundleT.getString("_ffr");
                    int i14 = p370x5.f.f37351a;
                    if (string2 == null || string2.trim().isEmpty()) {
                        string2 = null;
                    } else if (string2 != null) {
                        string2 = string2.trim();
                    }
                    C1178s3 c1178s13 = z6Var6.f7124a;
                    C1042a3 c1042a6 = c1178s13.f7579e;
                    C1178s3.k(c1042a6);
                    if (Objects.equals(string2, c1042a6.f7205t.a())) {
                        N2 n18 = c1178s13.f7580f;
                        C1178s3.m(n18);
                        n18.f7002m.a("Not logging duplicate session_start_with_rollout event");
                        return;
                    } else {
                        C1042a3 c1042a7 = c1178s13.f7579e;
                        C1178s3.k(c1042a7);
                        c1042a7.f7205t.b(string2);
                    }
                }
                arrayList = new ArrayList();
                arrayList.add(bundleT);
                c1178s4 = c1178s3;
                C1743l7 c1743l8 = c1178s4.f7582h;
                C1178s3.l(c1743l8);
                c1743l8.g();
                boolean z15 = c1743l8.f18136d;
                c1042a3 = c1178s8.f7579e;
                C1178s3.k(c1042a3);
                if (c1042a3.f7200o.a() > 0) {
                    c1042a4 = c1178s8.f7579e;
                    C1178s3.k(c1042a4);
                    if (c1042a4.p(j10) || !z15) {
                        j12 = 0;
                    } else {
                        N2 n19 = c1178s8.f7580f;
                        C1178s3.m(n19);
                        n19.f7003n.a("Current session is expired, remove the session number, ID, and engagement time");
                        c1178s8.f7585k.getClass();
                        j12 = 0;
                        v("auto", System.currentTimeMillis(), null, "_sid");
                        c1178s8.f7585k.getClass();
                        v("auto", System.currentTimeMillis(), null, "_sno");
                        c1178s8.f7585k.getClass();
                        v("auto", System.currentTimeMillis(), null, "_se");
                        C1042a3 c1042a8 = c1178s8.f7579e;
                        C1178s3.k(c1042a8);
                        c1042a8.f7201p.b(0L);
                    }
                } else {
                    j12 = 0;
                }
                if (bundleT.getLong("extend_session", j12) == 1) {
                    N2 n20 = c1178s8.f7580f;
                    C1178s3.m(n20);
                    n20.f7003n.a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                    C1743l7 c1743l9 = c1178s12.f7582h;
                    C1178s3.l(c1743l9);
                    c1743l9.f18137e.i(j10, j11, true);
                }
                arrayList2 = new ArrayList(bundleT.keySet());
                Collections.sort(arrayList2);
                size = arrayList2.size();
                for (i10 = 0; i10 < size; i10++) {
                    str8 = (String) arrayList2.get(i10);
                    if (str8 != null) {
                        C1178s3.k(c1178s8.f7583i);
                        obj = bundleT.get(str8);
                        if (obj instanceof Bundle) {
                            bundleArr = new Bundle[]{(Bundle) obj};
                        } else if (obj instanceof Parcelable[]) {
                            Parcelable[] parcelableArr = (Parcelable[]) obj;
                            bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                        } else if (obj instanceof ArrayList) {
                            ArrayList arrayList3 = (ArrayList) obj;
                            bundleArr = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                        } else {
                            bundleArr = null;
                        }
                        if (bundleArr != null) {
                            bundleT.putParcelableArray(str8, bundleArr);
                        }
                    }
                }
                z14 = true;
                i11 = 0;
                i12 = 0;
                while (i12 < arrayList.size()) {
                    bundleP = (Bundle) arrayList.get(i12);
                    if (i12 != 0) {
                        str5 = "_ep";
                    } else {
                        str5 = str2;
                    }
                    bundleP.putString(str9, str);
                    if (z11) {
                        z6 z6Var7 = c1178s8.f7583i;
                        C1178s3.k(z6Var7);
                        bundleP = z6Var7.P(bundleP);
                    }
                    bundle2 = bundleP;
                    C1178s3 c1178s14 = c1178s4;
                    ArrayList arrayList4 = arrayList;
                    str6 = str2;
                    String str11 = str9;
                    str7 = str10;
                    C c11 = new C(str5, new C1223z(bundle2), str, j10, j11);
                    H5 h5Q = c1178s14.q();
                    h5Q.getClass();
                    h5Q.g();
                    h5Q.h();
                    h5Q.t();
                    k6P = h5Q.f7124a.p();
                    k6P.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    c11.writeToParcel(parcelObtain, i11);
                    bArrMarshall = parcelObtain.marshall();
                    parcelObtain.recycle();
                    if (bArrMarshall.length > 131072) {
                        N2 n21 = k6P.f7124a.f7580f;
                        C1178s3.m(n21);
                        n21.f6996g.a("Event is too long for local database. Sending event directly to service");
                        zN = i11;
                    } else {
                        zN = k6P.n(i11, bArrMarshall);
                    }
                    h5Q.v(new RunnableC1160p5(h5Q, true, h5Q.x(true), zN, c11, str3));
                    if (!z13) {
                        it = this.f7063e.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1051b4) it.next()).a(str, str2, new Bundle(bundle2), j10);
                            i11 = i11;
                            str7 = str7;
                            bundle2 = bundle2;
                            str6 = str6;
                            i12 = i12;
                        }
                    }
                    i12++;
                    z14 = true;
                    i11 = i11;
                    str10 = str7;
                    arrayList = arrayList4;
                    c1178s4 = c1178s14;
                    str9 = str11;
                }
                boolean z16 = z14;
                C1178s3 c1178s15 = c1178s4;
                String str12 = str10;
                c1693i7 = c1178s15.f7586l;
                C1178s3.l(c1693i7);
                if (c1693i7.n(i11) == null && str12.equals(str2)) {
                    C1743l7 c1743l10 = c1178s15.f7582h;
                    C1178s3.l(c1743l10);
                    c1178s8.f7585k.getClass();
                    c1743l10.f18138f.h(SystemClock.elapsedRealtime(), z16, z16);
                    return;
                }
            }
            str4 = str2;
            if (Constants.FIREBASE_APPLICATION_EXCEPTION.equals(str4)) {
                z6 z6Var8 = c1178s8.f7583i;
                C1178s3.k(z6Var8);
                C1042a3 c1042a9 = z6Var8.f7124a.f7579e;
                C1178s3.k(c1042a9);
                String strA = c1042a9.f7205t.a();
                if (!TextUtils.isEmpty(strA)) {
                    bundleT.putString("_ffr", strA);
                }
            }
            arrayList = new ArrayList();
            arrayList.add(bundleT);
            c1178s4 = c1178s3;
            C1743l7 c1743l11 = c1178s4.f7582h;
            C1178s3.l(c1743l11);
            c1743l11.g();
            boolean z17 = c1743l11.f18136d;
            c1042a3 = c1178s8.f7579e;
            C1178s3.k(c1042a3);
            if (c1042a3.f7200o.a() > 0) {
                c1042a4 = c1178s8.f7579e;
                C1178s3.k(c1042a4);
                if (c1042a4.p(j10)) {
                    j12 = 0;
                } else {
                    j12 = 0;
                }
            } else {
                j12 = 0;
            }
            if (bundleT.getLong("extend_session", j12) == 1) {
                N2 n22 = c1178s8.f7580f;
                C1178s3.m(n22);
                n22.f7003n.a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                C1743l7 c1743l12 = c1178s12.f7582h;
                C1178s3.l(c1743l12);
                c1743l12.f18137e.i(j10, j11, true);
            }
            arrayList2 = new ArrayList(bundleT.keySet());
            Collections.sort(arrayList2);
            size = arrayList2.size();
            while (i10 < size) {
                str8 = (String) arrayList2.get(i10);
                if (str8 != null) {
                    C1178s3.k(c1178s8.f7583i);
                    obj = bundleT.get(str8);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[]{(Bundle) obj};
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr2 = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr2, parcelableArr2.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList5 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList5.toArray(new Bundle[arrayList5.size()]);
                    } else {
                        bundleArr = null;
                    }
                    if (bundleArr != null) {
                        bundleT.putParcelableArray(str8, bundleArr);
                    }
                }
            }
            z14 = true;
            i11 = 0;
            i12 = 0;
            while (i12 < arrayList.size()) {
                bundleP = (Bundle) arrayList.get(i12);
                if (i12 != 0) {
                    str5 = "_ep";
                } else {
                    str5 = str2;
                }
                bundleP.putString(str9, str);
                if (z11) {
                    z6 z6Var9 = c1178s8.f7583i;
                    C1178s3.k(z6Var9);
                    bundleP = z6Var9.P(bundleP);
                }
                bundle2 = bundleP;
                C1178s3 c1178s16 = c1178s4;
                ArrayList arrayList6 = arrayList;
                str6 = str2;
                String str13 = str9;
                str7 = str10;
                C c12 = new C(str5, new C1223z(bundle2), str, j10, j11);
                H5 h5Q2 = c1178s16.q();
                h5Q2.getClass();
                h5Q2.g();
                h5Q2.h();
                h5Q2.t();
                k6P = h5Q2.f7124a.p();
                k6P.getClass();
                Parcel parcelObtain2 = Parcel.obtain();
                c12.writeToParcel(parcelObtain2, i11);
                bArrMarshall = parcelObtain2.marshall();
                parcelObtain2.recycle();
                if (bArrMarshall.length > 131072) {
                    N2 n23 = k6P.f7124a.f7580f;
                    C1178s3.m(n23);
                    n23.f6996g.a("Event is too long for local database. Sending event directly to service");
                    zN = i11;
                } else {
                    zN = k6P.n(i11, bArrMarshall);
                }
                h5Q2.v(new RunnableC1160p5(h5Q2, true, h5Q2.x(true), zN, c12, str3));
                if (!z13) {
                    it = this.f7063e.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1051b4) it.next()).a(str, str2, new Bundle(bundle2), j10);
                        i11 = i11;
                        str7 = str7;
                        bundle2 = bundle2;
                        str6 = str6;
                        i12 = i12;
                    }
                }
                i12++;
                z14 = true;
                i11 = i11;
                str10 = str7;
                arrayList = arrayList6;
                c1178s4 = c1178s16;
                str9 = str13;
            }
            boolean z18 = z14;
            C1178s3 c1178s17 = c1178s4;
            String str14 = str10;
            c1693i7 = c1178s17.f7586l;
            C1178s3.l(c1693i7);
            if (c1693i7.n(i11) == null) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0085  */
    /* JADX WARN: Code duplicated, block: B:33:0x008f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    public final void u(String str, String str2, Object obj, boolean z10, long j10) {
        int i10;
        int iV0;
        C1193u4 c1193u4;
        String str3;
        int iX;
        z6 z6Var;
        Object objY;
        int length;
        C1178s3 c1178s3 = this.f7124a;
        if (!z10) {
            z6 z6Var2 = c1178s3.f7583i;
            C1178s3.k(z6Var2);
            i10 = 6;
            if (z6Var2.p0("user property", str2)) {
                if (z6Var2.r0("user property", Y3.f7158a, null, str2)) {
                    z6Var2.f7124a.getClass();
                    if (z6Var2.s0(24, "user property", str2)) {
                        i10 = 0;
                    }
                } else {
                    iV0 = 15;
                }
            }
            c1193u4 = this.f7078t;
            if (i10 != 0) {
                C1178s3.k(c1178s3.f7583i);
                String strQ = z6.q(24, str2, true);
                length = str2 != null ? str2.length() : 0;
                C1178s3.k(c1178s3.f7583i);
                z6.A(c1193u4, null, i10, "_ev", strQ, length);
                return;
            }
            if (str == null) {
                str3 = "app";
            } else {
                str3 = str;
            }
            if (obj != null) {
                V6 v10 = c1178s3.f7581g;
                C1178s3.m(v10);
                v10.q(new RunnableC1131l4(this, str3, str2, null, j10));
                return;
            }
            z6 z6Var3 = c1178s3.f7583i;
            C1178s3.k(z6Var3);
            iX = z6Var3.x(obj, str2);
            z6Var = c1178s3.f7583i;
            if (iX != 0) {
                C1178s3.k(z6Var);
                objY = z6Var.y(obj, str2);
                if (objY != null) {
                    V6 v11 = c1178s3.f7581g;
                    C1178s3.m(v11);
                    v11.q(new RunnableC1131l4(this, str3, str2, objY, j10));
                    return;
                }
                return;
            }
            if ("_id".equals(str2)) {
                if (c1178s3.f7578d.q(null, C1198v2.f7740i1)) {
                    V6 v12 = c1178s3.f7581g;
                    C1178s3.m(v12);
                    v12.q(new Runnable() { // from class: S5.O4
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f7021a.G("invalid_user_id");
                        }
                    });
                }
            }
            C1178s3.k(z6Var);
            String strQ2 = z6.q(24, str2, true);
            length = (!(obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0;
            C1178s3.k(z6Var);
            z6.A(c1193u4, null, iX, "_ev", strQ2, length);
        }
        z6 z6Var4 = c1178s3.f7583i;
        C1178s3.k(z6Var4);
        iV0 = z6Var4.v0(str2);
        i10 = iV0;
        c1193u4 = this.f7078t;
        if (i10 != 0) {
            C1178s3.k(c1178s3.f7583i);
            String strQ3 = z6.q(24, str2, true);
            if (str2 != null) {
            }
            C1178s3.k(c1178s3.f7583i);
            z6.A(c1193u4, null, i10, "_ev", strQ3, length);
            return;
        }
        if (str == null) {
            str3 = "app";
        } else {
            str3 = str;
        }
        if (obj != null) {
            V6 v13 = c1178s3.f7581g;
            C1178s3.m(v13);
            v13.q(new RunnableC1131l4(this, str3, str2, null, j10));
            return;
        }
        z6 z6Var5 = c1178s3.f7583i;
        C1178s3.k(z6Var5);
        iX = z6Var5.x(obj, str2);
        z6Var = c1178s3.f7583i;
        if (iX != 0) {
            C1178s3.k(z6Var);
            objY = z6Var.y(obj, str2);
            if (objY != null) {
                V6 v14 = c1178s3.f7581g;
                C1178s3.m(v14);
                v14.q(new RunnableC1131l4(this, str3, str2, objY, j10));
                return;
            }
            return;
        }
        if ("_id".equals(str2)) {
            if (c1178s3.f7578d.q(null, C1198v2.f7740i1)) {
                V6 v15 = c1178s3.f7581g;
                C1178s3.m(v15);
                v15.q(new Runnable() { // from class: S5.O4
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f7021a.G("invalid_user_id");
                    }
                });
            }
        }
        C1178s3.k(z6Var);
        String strQ4 = z6.q(24, str2, true);
        if (obj instanceof String) {
        }
        C1178s3.k(z6Var);
        z6.A(c1193u4, null, iX, "_ev", strQ4, length);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    /* JADX WARN: Code duplicated, block: B:18:0x0063  */
    public final void v(String str, long j10, Object obj, String str2) {
        Object obj2;
        String str3;
        Object objValueOf = obj;
        C3247p.e(str);
        C3247p.e(str2);
        g();
        h();
        boolean zEquals = "allow_personalized_ads".equals(str2);
        C1178s3 c1178s3 = this.f7124a;
        if (zEquals) {
            String str4 = "_npa";
            if (objValueOf instanceof String) {
                String str5 = (String) objValueOf;
                if (!TextUtils.isEmpty(str5)) {
                    long j11 = true != "false".equals(str5.toLowerCase(Locale.ENGLISH)) ? 0L : 1L;
                    objValueOf = Long.valueOf(j11);
                    C1042a3 c1042a3 = c1178s3.f7579e;
                    C1178s3.k(c1042a3);
                    c1042a3.f7198m.b(j11 == 1 ? "true" : "false");
                } else if (objValueOf == null) {
                    C1042a3 c1042a4 = c1178s3.f7579e;
                    C1178s3.k(c1042a4);
                    c1042a4.f7198m.b("unset");
                } else {
                    str4 = str2;
                }
            } else if (objValueOf == null) {
                C1042a3 c1042a5 = c1178s3.f7579e;
                C1178s3.k(c1042a5);
                c1042a5.f7198m.b("unset");
            } else {
                str4 = str2;
            }
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f7003n.c("non_personalized_ads(_npa)", objValueOf, "Setting user property(FE)");
            obj2 = objValueOf;
            str3 = str4;
        } else {
            obj2 = objValueOf;
            str3 = str2;
        }
        if (!c1178s3.g()) {
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f7003n.a("User property not set since app measurement is disabled");
            return;
        }
        if (c1178s3.i()) {
            u6 u6Var = new u6(str3, j10, obj2, str);
            H5 h5Q = c1178s3.q();
            h5Q.g();
            h5Q.h();
            h5Q.t();
            com.google.android.gms.internal.measurement.K6 k6P = h5Q.f7124a.p();
            k6P.getClass();
            Parcel parcelObtain = Parcel.obtain();
            boolean zN = false;
            u6Var.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            if (bArrMarshall.length > 131072) {
                N2 n12 = k6P.f7124a.f7580f;
                C1178s3.m(n12);
                n12.f6996g.a("User property too long for local database. Sending directly to service");
            } else {
                zN = k6P.n(1, bArrMarshall);
            }
            h5Q.v(new RunnableC1044a5(h5Q, h5Q.x(true), zN, u6Var));
        }
    }

    public final void w() {
        g();
        h();
        C1178s3 c1178s3 = this.f7124a;
        if (c1178s3.i()) {
            C1133m c1133m = c1178s3.f7578d;
            c1133m.f7124a.getClass();
            Boolean boolS = c1133m.s("google_analytics_deferred_deep_link_enabled");
            if (boolS != null && boolS.booleanValue()) {
                N2 n10 = c1178s3.f7580f;
                C1178s3.m(n10);
                n10.f7002m.a("Deferred Deep Link feature enabled.");
                V6 v10 = c1178s3.f7581g;
                C1178s3.m(v10);
                v10.q(new Runnable() { // from class: S5.P4
                    @Override // java.lang.Runnable
                    public final void run() {
                        R4 r10 = this.f7031a;
                        r10.g();
                        C1178s3 c1178s4 = r10.f7124a;
                        C1042a3 c1042a3 = c1178s4.f7579e;
                        C1178s3.k(c1042a3);
                        V2 v11 = c1042a3.f7203r;
                        if (!v11.f7121c) {
                            v11.f7121c = true;
                            v11.f7122d = v11.f7123e.l().getBoolean(v11.f7119a, v11.f7120b);
                        }
                        boolean z10 = v11.f7122d;
                        N2 n11 = c1178s4.f7580f;
                        if (z10) {
                            C1178s3.m(n11);
                            n11.f7002m.a("Deferred Deep Link already retrieved. Not fetching again.");
                            return;
                        }
                        C1042a3 c1042a4 = c1178s4.f7579e;
                        C1178s3.k(c1042a4);
                        X2 x10 = c1042a4.f7204s;
                        long jA = x10.a();
                        x10.b(1 + jA);
                        if (jA >= 5) {
                            C1178s3.m(n11);
                            n11.f6998i.a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                            c1042a4.f7203r.a(true);
                        } else {
                            if (r10.f7073o == null) {
                                r10.f7073o = new C1138m4(r10, c1178s4);
                            }
                            r10.f7073o.b(0L);
                        }
                    }
                });
            }
            H5 h5Q = c1178s3.q();
            h5Q.g();
            h5Q.h();
            E6 e6X = h5Q.x(true);
            h5Q.t();
            C1178s3 c1178s4 = h5Q.f7124a;
            c1178s4.f7578d.q(null, C1198v2.f7689N0);
            c1178s4.p().n(3, new byte[0]);
            h5Q.v(new RunnableC1076e5(h5Q, e6X, true));
            this.f7072n = false;
            C1042a3 c1042a3 = c1178s3.f7579e;
            C1178s3.k(c1042a3);
            c1042a3.g();
            String string = c1042a3.l().getString("previous_os_version", null);
            c1042a3.f7124a.r().i();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = c1042a3.l().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            c1178s3.r().i();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            r("auto", "_ou", bundle);
        }
    }

    public final void x(Bundle bundle, long j10) {
        C3247p.h(bundle);
        Bundle bundle2 = new Bundle(bundle);
        boolean zIsEmpty = TextUtils.isEmpty(bundle2.getString(HiAnalyticsConstant.BI_KEY_APP_ID));
        C1178s3 c1178s3 = this.f7124a;
        if (!zIsEmpty) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6998i.a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove(HiAnalyticsConstant.BI_KEY_APP_ID);
        Y3.b(bundle2, HiAnalyticsConstant.BI_KEY_APP_ID, String.class, null);
        Y3.b(bundle2, "origin", String.class, null);
        Y3.b(bundle2, io.flutter.plugins.firebase.analytics.Constants.NAME, String.class, null);
        Y3.b(bundle2, "value", Object.class, null);
        Y3.b(bundle2, "trigger_event_name", String.class, null);
        Y3.b(bundle2, "trigger_timeout", Long.class, 0L);
        Y3.b(bundle2, "timed_out_event_name", String.class, null);
        Y3.b(bundle2, "timed_out_event_params", Bundle.class, null);
        Y3.b(bundle2, "triggered_event_name", String.class, null);
        Y3.b(bundle2, "triggered_event_params", Bundle.class, null);
        Y3.b(bundle2, "time_to_live", Long.class, 0L);
        Y3.b(bundle2, "expired_event_name", String.class, null);
        Y3.b(bundle2, "expired_event_params", Bundle.class, null);
        C3247p.e(bundle2.getString(io.flutter.plugins.firebase.analytics.Constants.NAME));
        C3247p.e(bundle2.getString("origin"));
        C3247p.h(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j10);
        String string = bundle2.getString(io.flutter.plugins.firebase.analytics.Constants.NAME);
        Object obj = bundle2.get("value");
        z6 z6Var = c1178s3.f7583i;
        C1178s3.k(z6Var);
        int iV0 = z6Var.v0(string);
        F2 f10 = c1178s3.f7584j;
        N2 n11 = c1178s3.f7580f;
        if (iV0 != 0) {
            C1178s3.m(n11);
            n11.f6995f.b(f10.c(string), "Invalid conditional user property name");
            return;
        }
        z6 z6Var2 = c1178s3.f7583i;
        C1178s3.k(z6Var2);
        if (z6Var2.x(obj, string) != 0) {
            C1178s3.m(n11);
            n11.f6995f.c(f10.c(string), obj, "Invalid conditional user property value");
            return;
        }
        Object objY = z6Var2.y(obj, string);
        if (objY == null) {
            C1178s3.m(n11);
            n11.f6995f.c(f10.c(string), obj, "Unable to normalize conditional user property value");
            return;
        }
        Y3.a(bundle2, objY);
        long j11 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j11 > 15552000000L || j11 < 1)) {
            C1178s3.m(n11);
            n11.f6995f.c(f10.c(string), Long.valueOf(j11), "Invalid conditional user property timeout");
            return;
        }
        long j12 = bundle2.getLong("time_to_live");
        if (j12 <= 15552000000L && j12 >= 1) {
            V6 v10 = c1178s3.f7581g;
            C1178s3.m(v10);
            v10.q(new RunnableC1159p4(this, bundle2));
        } else {
            C1178s3.m(n11);
            n11.f6995f.c(f10.c(string), Long.valueOf(j12), "Invalid conditional user property time to live");
        }
    }

    public final void y(String str, String str2, Bundle bundle) {
        C1178s3 c1178s3 = this.f7124a;
        c1178s3.f7585k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C3247p.e(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString(io.flutter.plugins.firebase.analytics.Constants.NAME, str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        v10.q(new RunnableC1166q4(this, bundle2));
    }

    public final String z() {
        C1178s3 c1178s3 = this.f7124a;
        try {
            return Z3.a(c1178s3.f7575a, c1178s3.f7590p);
        } catch (IllegalStateException e10) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.b(e10, "getGoogleAppId failed with exception");
            return null;
        }
    }
}
