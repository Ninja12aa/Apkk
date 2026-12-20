package p259q5;

import F5.e;
import F5.h;
import H5.s;
import W5.C1246k;
import W5.K;
import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.datastore.preferences.protobuf.C1443e;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.huawei.hms.api.ConnectionResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p080f0.a;
import p080f0.b;
import p080f0.d;
import p227o5.C3125b;
import p227o5.C3127d;
import p227o5.C3128e;
import p227o5.C3129f;
import p227o5.C3132i;
import p243p5.g;
import p275r5.AbstractC3234c;
import p275r5.AbstractC3240i;
import p275r5.C3237f;
import p275r5.C3245n;
import p275r5.C3246o;
import p275r5.C3247p;
import p275r5.C3248q;
import p275r5.C3250t;
import p275r5.C3252v;
import p275r5.J;
import p275r5.r;
import p307t5.i;
import p370x5.c;

/* JADX INFO: renamed from: q5.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3191f implements Handler.Callback {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public static final Status f35096p = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Status f35097q = new Status(4, "The user must be signed in to make this API call.");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Object f35098r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static C3191f f35099s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C3250t f35102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f35103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f35104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3128e f35105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final J f35106g;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final h f35113n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile boolean f35114o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f35100a = 10000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f35101b = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicInteger f35107h = new AtomicInteger(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f35108i = new AtomicInteger(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ConcurrentHashMap f35109j = new ConcurrentHashMap(5, 0.75f, 1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C3226x f35110k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f35111l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f35112m = new b();

    private C3191f(Context context, Looper looper, C3128e c3128e) {
        this.f35114o = true;
        this.f35104e = context;
        h hVar = new h(looper, this);
        this.f35113n = hVar;
        this.f35105f = c3128e;
        this.f35106g = new J(c3128e);
        PackageManager packageManager = context.getPackageManager();
        if (c.f37345d == null) {
            c.f37345d = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (c.f37345d.booleanValue()) {
            this.f35114o = false;
        }
        hVar.sendMessage(hVar.obtainMessage(6));
    }

    public static Status c(C3183b c3183b, C3125b c3125b) {
        String str = c3183b.f35063b.f34406c;
        String strValueOf = String.valueOf(c3125b);
        return new Status(c3125b, C1443e.o(new StringBuilder(String.valueOf(str).length() + 63 + strValueOf.length()), "API: ", str, " is not available on this device. Connection failed with: ", strValueOf));
    }

    @NonNull
    public static C3191f d(@NonNull Context context) {
        C3191f c3191f;
        HandlerThread handlerThread;
        synchronized (f35098r) {
            if (f35099s == null) {
                synchronized (AbstractC3240i.f35595a) {
                    try {
                        handlerThread = AbstractC3240i.f35597c;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            AbstractC3240i.f35597c = handlerThread2;
                            handlerThread2.start();
                            handlerThread = AbstractC3240i.f35597c;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                f35099s = new C3191f(context.getApplicationContext(), handlerThread.getLooper(), C3128e.f33900e);
            }
            c3191f = f35099s;
        }
        return c3191f;
    }

    public final C3190e0 a(g gVar) {
        ConcurrentHashMap concurrentHashMap = this.f35109j;
        C3183b c3183b = gVar.f34426f;
        C3190e0 c3190e0 = (C3190e0) concurrentHashMap.get(c3183b);
        if (c3190e0 == null) {
            c3190e0 = new C3190e0(this, gVar);
            concurrentHashMap.put(c3183b, c3190e0);
        }
        if (c3190e0.f35084f.q()) {
            this.f35112m.add(c3183b);
        }
        c3190e0.q();
        return c3190e0;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    public final void b(C1246k c1246k, int i10, g gVar) {
        C3212p0 c3212p0;
        if (i10 != 0) {
            C3183b c3183b = gVar.f34426f;
            if (f()) {
                r rVar = C3248q.a().f35639a;
                boolean z10 = true;
                if (rVar != null) {
                    if (rVar.f35641b) {
                        C3190e0 c3190e0 = (C3190e0) this.f35109j.get(c3183b);
                        if (c3190e0 != null) {
                            Object obj = c3190e0.f35084f;
                            if (obj instanceof AbstractC3234c) {
                                AbstractC3234c abstractC3234c = (AbstractC3234c) obj;
                                if (abstractC3234c.f35518B == null || abstractC3234c.isConnecting()) {
                                    z10 = rVar.f35642c;
                                } else {
                                    C3237f c3237fA = C3212p0.a(c3190e0, abstractC3234c, i10);
                                    if (c3237fA != null) {
                                        c3190e0.f35094p++;
                                        z10 = c3237fA.f35569c;
                                    }
                                }
                            }
                        } else {
                            z10 = rVar.f35642c;
                        }
                    }
                    c3212p0 = null;
                }
                c3212p0 = new C3212p0(this, i10, c3183b, z10 ? System.currentTimeMillis() : 0L, z10 ? SystemClock.elapsedRealtime() : 0L, null, null);
            } else {
                c3212p0 = null;
            }
            if (c3212p0 != null) {
                K k10 = c1246k.f8920a;
                final h hVar = this.f35113n;
                Objects.requireNonNull(hVar);
                k10.b(new Executor() { // from class: q5.i0
                    @Override // java.util.concurrent.Executor
                    public final /* synthetic */ void execute(Runnable runnable) {
                        hVar.post(runnable);
                    }
                }, c3212p0);
            }
        }
    }

    public final void e(@NonNull C3226x c3226x) {
        synchronized (f35098r) {
            try {
                if (this.f35110k != c3226x) {
                    this.f35110k = c3226x;
                    this.f35111l.clear();
                }
                this.f35111l.addAll(c3226x.f35191f);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean f() {
        int i10;
        if (this.f35101b) {
            return false;
        }
        r rVar = C3248q.a().f35639a;
        if (rVar != null && !rVar.f35641b) {
            return false;
        }
        SparseIntArray sparseIntArray = this.f35106g.f35488a;
        synchronized (sparseIntArray) {
            i10 = sparseIntArray.get(203400000, -1);
        }
        return i10 == -1 || i10 == 0;
    }

    public final boolean g(C3125b c3125b, int i10) {
        PendingIntent activity;
        C3128e c3128e = this.f35105f;
        c3128e.getClass();
        Context context = this.f35104e;
        if (p402z5.b.a(context)) {
            return false;
        }
        boolean zT = c3125b.t();
        int i11 = c3125b.f33888b;
        if (zT) {
            activity = c3125b.f33889c;
        } else {
            activity = null;
            Intent intentB = c3128e.b(context, i11, null);
            if (intentB != null) {
                activity = PendingIntent.getActivity(context, 0, intentB, 201326592);
            }
        }
        if (activity == null) {
            return false;
        }
        int i12 = GoogleApiActivity.f17114b;
        Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
        intent.putExtra("pending_intent", activity);
        intent.putExtra("failing_client_id", i10);
        intent.putExtra("notify_manager", true);
        c3128e.g(context, i11, PendingIntent.getActivity(context, 0, intent, e.f2001a | 134217728));
        c3128e.h(context, c3125b, false);
        return true;
    }

    public final void h(@NonNull C3125b c3125b, int i10) {
        if (g(c3125b, i10)) {
            return;
        }
        h hVar = this.f35113n;
        hVar.sendMessage(hVar.obtainMessage(5, i10, 0, c3125b));
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0350  */
    /* JADX WARN: Code duplicated, block: B:156:0x0354  */
    /* JADX WARN: Code duplicated, block: B:157:0x038d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0398  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(@NonNull Message message) {
        boolean z10;
        C3127d[] c3127dArrF;
        int i10 = message.what;
        h hVar = this.f35113n;
        ConcurrentHashMap concurrentHashMap = this.f35109j;
        C3190e0 c3190e0 = null;
        switch (i10) {
            case 1:
                this.f35100a = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                hVar.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    hVar.sendMessageDelayed(hVar.obtainMessage(12, (C3183b) it.next()), this.f35100a);
                }
                return true;
            case 2:
                N0 n10 = (N0) message.obj;
                Iterator it2 = ((a.c) n10.f34975a.keySet()).iterator();
                while (true) {
                    d dVar = (d) it2;
                    if (dVar.hasNext()) {
                        C3183b c3183b = (C3183b) dVar.next();
                        C3190e0 c3190e1 = (C3190e0) concurrentHashMap.get(c3183b);
                        if (c3190e1 == null) {
                            n10.a(c3183b, new C3125b(13), null);
                        } else {
                            p5.a.f fVar = c3190e1.f35084f;
                            if (fVar.isConnected()) {
                                n10.a(c3183b, C3125b.f33886f, fVar.h());
                            } else {
                                C3191f c3191f = c3190e1.f35095q;
                                C3247p.d(c3191f.f35113n);
                                C3125b c3125b = c3190e1.f35093o;
                                if (c3125b != null) {
                                    n10.a(c3183b, c3125b, null);
                                } else {
                                    C3247p.d(c3191f.f35113n);
                                    c3190e1.f35087i.add(n10);
                                    c3190e1.q();
                                }
                            }
                        }
                    }
                }
                return true;
            case 3:
                for (C3190e0 c3190e2 : concurrentHashMap.values()) {
                    C3247p.d(c3190e2.f35095q.f35113n);
                    c3190e2.f35093o = null;
                    c3190e2.q();
                }
                return true;
            case 4:
            case 8:
            case 13:
                C3221u0 c3221u0 = (C3221u0) message.obj;
                g gVar = c3221u0.f35183c;
                C3190e0 c3190e0A = (C3190e0) concurrentHashMap.get(gVar.f34426f);
                if (c3190e0A == null) {
                    c3190e0A = a(gVar);
                }
                boolean zQ = c3190e0A.f35084f.q();
                M0 m1 = c3221u0.f35181a;
                if (!zQ || this.f35108i.get() == c3221u0.f35182b) {
                    c3190e0A.o(m1);
                } else {
                    m1.a(f35096p);
                    c3190e0A.p();
                }
                return true;
            case 5:
                int i11 = message.arg1;
                C3125b c3125b2 = (C3125b) message.obj;
                for (C3190e0 c3190e3 : concurrentHashMap.values()) {
                    if (c3190e3.f35089k == i11) {
                        c3190e0 = c3190e3;
                        if (c3190e0 != null) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 65);
                            sb2.append("Could not find API instance ");
                            sb2.append(i11);
                            sb2.append(" while trying to fail enqueued calls.");
                            Log.wtf("GoogleApiManager", sb2.toString(), new Exception());
                        } else if (c3125b2.f33888b == 13) {
                            this.f35105f.getClass();
                            AtomicBoolean atomicBoolean = C3132i.f33906a;
                            String strX = C3125b.x(c3125b2.f33888b);
                            int length = String.valueOf(strX).length();
                            String str = c3125b2.f33890d;
                            c3190e0.g(new Status(17, C1443e.o(new StringBuilder(length + 69 + String.valueOf(str).length()), "Error resolution was canceled by the user, original error message: ", strX, ": ", str)));
                        } else {
                            c3190e0.g(c(c3190e0.f35085g, c3125b2));
                        }
                        return true;
                    }
                }
                if (c3190e0 != null) {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 65);
                    sb3.append("Could not find API instance ");
                    sb3.append(i11);
                    sb3.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb3.toString(), new Exception());
                } else if (c3125b2.f33888b == 13) {
                    this.f35105f.getClass();
                    AtomicBoolean atomicBoolean2 = C3132i.f33906a;
                    String strX2 = C3125b.x(c3125b2.f33888b);
                    int length2 = String.valueOf(strX2).length();
                    String str2 = c3125b2.f33890d;
                    c3190e0.g(new Status(17, C1443e.o(new StringBuilder(length2 + 69 + String.valueOf(str2).length()), "Error resolution was canceled by the user, original error message: ", strX2, ": ", str2)));
                } else {
                    c3190e0.g(c(c3190e0.f35085g, c3125b2));
                }
                return true;
            case 6:
                Context context = this.f35104e;
                if (context.getApplicationContext() instanceof Application) {
                    ComponentCallbacks2C3185c.a((Application) context.getApplicationContext());
                    ComponentCallbacks2C3185c componentCallbacks2C3185c = ComponentCallbacks2C3185c.f35071e;
                    Z z11 = new Z(this);
                    componentCallbacks2C3185c.getClass();
                    synchronized (componentCallbacks2C3185c) {
                        componentCallbacks2C3185c.f35074c.add(z11);
                        break;
                    }
                    AtomicBoolean atomicBoolean3 = componentCallbacks2C3185c.f35073b;
                    boolean z12 = atomicBoolean3.get();
                    AtomicBoolean atomicBoolean4 = componentCallbacks2C3185c.f35072a;
                    if (z12) {
                        z10 = atomicBoolean4.get();
                    } else {
                        Boolean boolValueOf = p370x5.e.f37350c;
                        if (boolValueOf == null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                boolValueOf = Boolean.valueOf(Process.isIsolated());
                            } else {
                                try {
                                    Object objInvoke = Process.class.getDeclaredMethod("isIsolated", null).invoke(null, null);
                                    Object[] objArr = new Object[0];
                                    if (objInvoke == null) {
                                        throw new s(H5.r.a("expected a non-null reference", objArr));
                                    }
                                    boolValueOf = (Boolean) objInvoke;
                                } catch (ReflectiveOperationException unused) {
                                    boolValueOf = Boolean.FALSE;
                                }
                            }
                            p370x5.e.f37350c = boolValueOf;
                        }
                        if (boolValueOf.booleanValue()) {
                            z10 = true;
                        } else {
                            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                            ActivityManager.getMyMemoryState(runningAppProcessInfo);
                            if (!atomicBoolean3.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                                atomicBoolean4.set(true);
                            }
                            z10 = atomicBoolean4.get();
                        }
                    }
                    if (!z10) {
                        this.f35100a = 300000L;
                    }
                }
                return true;
            case 7:
                a((g) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    C3190e0 c3190e4 = (C3190e0) concurrentHashMap.get(message.obj);
                    C3247p.d(c3190e4.f35095q.f35113n);
                    if (c3190e4.f35091m) {
                        c3190e4.q();
                    }
                }
                return true;
            case 10:
                b bVar = this.f35112m;
                bVar.getClass();
                b.a aVar = new b.a();
                while (aVar.hasNext()) {
                    C3190e0 c3190e5 = (C3190e0) concurrentHashMap.remove((C3183b) aVar.next());
                    if (c3190e5 != null) {
                        c3190e5.p();
                    }
                }
                bVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    C3190e0 c3190e6 = (C3190e0) concurrentHashMap.get(message.obj);
                    C3191f c3191f2 = c3190e6.f35095q;
                    C3247p.d(c3191f2.f35113n);
                    boolean z13 = c3190e6.f35091m;
                    if (z13) {
                        if (z13) {
                            C3191f c3191f3 = c3190e6.f35095q;
                            h hVar2 = c3191f3.f35113n;
                            C3183b c3183b2 = c3190e6.f35085g;
                            hVar2.removeMessages(11, c3183b2);
                            c3191f3.f35113n.removeMessages(9, c3183b2);
                            c3190e6.f35091m = false;
                        }
                        c3190e6.g(c3191f2.f35105f.c(c3191f2.f35104e, C3129f.f33902a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
                        c3190e6.f35084f.d("Timing out connection while resuming.");
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ((C3190e0) concurrentHashMap.get(message.obj)).i(true);
                }
                return true;
            case 14:
                C3228y c3228y = (C3228y) message.obj;
                C3183b c3183b3 = c3228y.f35194a;
                boolean zContainsKey = concurrentHashMap.containsKey(c3183b3);
                C1246k c1246k = c3228y.f35195b;
                if (zContainsKey) {
                    c1246k.b(Boolean.valueOf(((C3190e0) concurrentHashMap.get(c3183b3)).i(false)));
                } else {
                    c1246k.b(Boolean.FALSE);
                }
                return true;
            case 15:
                C3192f0 c3192f0 = (C3192f0) message.obj;
                if (concurrentHashMap.containsKey(c3192f0.f35115a)) {
                    C3190e0 c3190e7 = (C3190e0) concurrentHashMap.get(c3192f0.f35115a);
                    if (c3190e7.f35092n.contains(c3192f0) && !c3190e7.f35091m) {
                        if (c3190e7.f35084f.isConnected()) {
                            c3190e7.d();
                        } else {
                            c3190e7.q();
                        }
                    }
                }
                return true;
            case 16:
                C3192f0 c3192f1 = (C3192f0) message.obj;
                if (concurrentHashMap.containsKey(c3192f1.f35115a)) {
                    C3190e0 c3190e8 = (C3190e0) concurrentHashMap.get(c3192f1.f35115a);
                    if (c3190e8.f35092n.remove(c3192f1)) {
                        C3191f c3191f4 = c3190e8.f35095q;
                        c3191f4.f35113n.removeMessages(15, c3192f1);
                        c3191f4.f35113n.removeMessages(16, c3192f1);
                        LinkedList linkedList = c3190e8.f35083e;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        Iterator it3 = linkedList.iterator();
                        while (true) {
                            boolean zHasNext = it3.hasNext();
                            C3127d c3127d = c3192f1.f35116b;
                            if (zHasNext) {
                                M0 m10 = (M0) it3.next();
                                if ((m10 instanceof AbstractC3215r0) && (c3127dArrF = ((AbstractC3215r0) m10).f(c3190e8)) != null) {
                                    int length3 = c3127dArrF.length;
                                    for (int i12 = 0; i12 < length3; i12++) {
                                        if (C3246o.a(c3127dArrF[i12], c3127d)) {
                                            if (i12 < 0) {
                                            }
                                            arrayList.add(m10);
                                        }
                                        break;
                                    }
                                }
                            } else {
                                int size = arrayList.size();
                                for (int i13 = 0; i13 < size; i13++) {
                                    M0 m11 = (M0) arrayList.get(i13);
                                    linkedList.remove(m11);
                                    m11.b(new p243p5.r(c3127d));
                                }
                            }
                        }
                    }
                }
                return true;
            case 17:
                C3250t c3250t = this.f35102c;
                if (c3250t != null) {
                    if (c3250t.f35648a > 0 || f()) {
                        if (this.f35103d == null) {
                            this.f35103d = new i(this.f35104e, C3252v.f35650c);
                        }
                        this.f35103d.i(c3250t);
                    }
                    this.f35102c = null;
                }
                return true;
            case 18:
                C3214q0 c3214q0 = (C3214q0) message.obj;
                long j10 = c3214q0.f35169c;
                C3245n c3245n = c3214q0.f35167a;
                int i14 = c3214q0.f35168b;
                if (j10 == 0) {
                    C3250t c3250t2 = new C3250t(i14, Arrays.asList(c3245n));
                    if (this.f35103d == null) {
                        this.f35103d = new i(this.f35104e, C3252v.f35650c);
                    }
                    this.f35103d.i(c3250t2);
                } else {
                    C3250t c3250t3 = this.f35102c;
                    if (c3250t3 != null) {
                        List list = c3250t3.f35649b;
                        if (c3250t3.f35648a != i14 || (list != null && list.size() >= c3214q0.f35170d)) {
                            hVar.removeMessages(17);
                            C3250t c3250t4 = this.f35102c;
                            if (c3250t4 != null) {
                                if (c3250t4.f35648a > 0 || f()) {
                                    if (this.f35103d == null) {
                                        this.f35103d = new i(this.f35104e, C3252v.f35650c);
                                    }
                                    this.f35103d.i(c3250t4);
                                }
                                this.f35102c = null;
                            }
                        } else {
                            C3250t c3250t5 = this.f35102c;
                            if (c3250t5.f35649b == null) {
                                c3250t5.f35649b = new ArrayList();
                            }
                            c3250t5.f35649b.add(c3245n);
                        }
                    }
                    if (this.f35102c == null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(c3245n);
                        this.f35102c = new C3250t(i14, arrayList2);
                        hVar.sendMessageDelayed(hVar.obtainMessage(17), j10);
                    }
                }
                return true;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                this.f35101b = false;
                return true;
            default:
                StringBuilder sb4 = new StringBuilder(String.valueOf(i10).length() + 20);
                sb4.append("Unknown message id: ");
                sb4.append(i10);
                Log.w("GoogleApiManager", sb4.toString());
                return false;
        }
    }
}
