package u2;

import B.AbstractC0025m0;
import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.barhopper.RecognitionOptions;
import j$.util.concurrent.ConcurrentHashMap;
import j0.ExecutorC1354b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import t2.AbstractC1711g;
import t2.C1710f;
import t2.InterfaceC1708d;
import v2.AbstractC1844f;
import v2.C1838H;
import v2.C1842d;
import v2.C1847i;
import x2.C1886b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1807f implements Handler.Callback {

    /* renamed from: p, reason: collision with root package name */
    public static final Status f13516p = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* renamed from: q, reason: collision with root package name */
    public static final Status f13517q = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* renamed from: r, reason: collision with root package name */
    public static final Object f13518r = new Object();

    /* renamed from: s, reason: collision with root package name */
    public static C1807f f13519s;

    /* renamed from: a, reason: collision with root package name */
    public long f13520a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f13521b;

    /* renamed from: c, reason: collision with root package name */
    public v2.m f13522c;

    /* renamed from: d, reason: collision with root package name */
    public C1886b f13523d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f13524e;

    /* renamed from: f, reason: collision with root package name */
    public final s2.e f13525f;

    /* renamed from: g, reason: collision with root package name */
    public final io.sentry.util.q f13526g;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicInteger f13527h;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicInteger f13528i;
    public final ConcurrentHashMap j;

    /* renamed from: k, reason: collision with root package name */
    public r f13529k;

    /* renamed from: l, reason: collision with root package name */
    public final Y.g f13530l;

    /* renamed from: m, reason: collision with root package name */
    public final Y.g f13531m;

    /* renamed from: n, reason: collision with root package name */
    public final I2.e f13532n;

    /* renamed from: o, reason: collision with root package name */
    public volatile boolean f13533o;

    /* JADX WARN: Type inference failed for: r2v6, types: [I2.e, android.os.Handler] */
    public C1807f(Context context, Looper looper) {
        s2.e eVar = s2.e.f12777d;
        this.f13520a = 10000L;
        this.f13521b = false;
        this.f13527h = new AtomicInteger(1);
        this.f13528i = new AtomicInteger(0);
        this.j = new ConcurrentHashMap(5, 0.75f, 1);
        this.f13529k = null;
        this.f13530l = new Y.g(0);
        this.f13531m = new Y.g(0);
        this.f13533o = true;
        this.f13524e = context;
        ?? handler = new Handler(looper, this);
        Looper.getMainLooper();
        this.f13532n = handler;
        this.f13525f = eVar;
        this.f13526g = new io.sentry.util.q(22);
        PackageManager packageManager = context.getPackageManager();
        if (C2.b.f688e == null) {
            C2.b.f688e = Boolean.valueOf(C2.b.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (C2.b.f688e.booleanValue()) {
            this.f13533o = false;
        }
        handler.sendMessage(handler.obtainMessage(6));
    }

    public static Status d(C1803b c1803b, s2.b bVar) {
        return new Status(17, "API: " + ((String) c1803b.f13508b.f10418M) + " is not available on this device. Connection failed with: " + String.valueOf(bVar), bVar.f12766M, bVar);
    }

    public static C1807f g(Context context) {
        C1807f c1807f;
        HandlerThread handlerThread;
        synchronized (f13518r) {
            if (f13519s == null) {
                synchronized (C1838H.f13725g) {
                    try {
                        handlerThread = C1838H.f13727i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            C1838H.f13727i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = C1838H.f13727i;
                        }
                    } finally {
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = s2.e.f12776c;
                f13519s = new C1807f(applicationContext, looper);
            }
            c1807f = f13519s;
        }
        return c1807f;
    }

    public final void a(r rVar) {
        synchronized (f13518r) {
            try {
                if (this.f13529k != rVar) {
                    this.f13529k = rVar;
                    this.f13530l.clear();
                }
                this.f13530l.addAll(rVar.f13552Y);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        if (!this.f13521b) {
            v2.l lVar = (v2.l) v2.k.b().f13795a;
            if (lVar == null || lVar.f13797L) {
                int i6 = ((SparseIntArray) this.f13526g.f10417L).get(203400000, -1);
                if (i6 != -1 && i6 != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean c(s2.b bVar, int i6) {
        boolean z3;
        s2.e eVar = this.f13525f;
        eVar.getClass();
        Context context = this.f13524e;
        if (!E2.a.m(context)) {
            int i7 = bVar.f12765L;
            PendingIntent pendingIntent = bVar.f12766M;
            if (i7 != 0 && pendingIntent != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                pendingIntent = null;
                Intent b6 = eVar.b(i7, context, null);
                if (b6 != null) {
                    pendingIntent = PendingIntent.getActivity(context, 0, b6, 201326592);
                }
            }
            if (pendingIntent != null) {
                int i8 = GoogleApiActivity.f6527L;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent);
                intent.putExtra("failing_client_id", i6);
                intent.putExtra("notify_manager", true);
                eVar.g(context, i7, PendingIntent.getActivity(context, 0, intent, I2.d.f1474a | 134217728));
                return true;
            }
        }
        return false;
    }

    public final t e(AbstractC1711g abstractC1711g) {
        C1803b c1803b = abstractC1711g.f13028e;
        ConcurrentHashMap concurrentHashMap = this.j;
        t tVar = (t) concurrentHashMap.get(c1803b);
        if (tVar == null) {
            tVar = new t(this, abstractC1711g);
            concurrentHashMap.put(c1803b, tVar);
        }
        if (tVar.f13556f.m()) {
            this.f13531m.add(c1803b);
        }
        tVar.m();
        return tVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(b3.j jVar, int i6, AbstractC1711g abstractC1711g) {
        y yVar;
        C1807f c1807f;
        long j;
        if (i6 != 0) {
            C1803b c1803b = abstractC1711g.f13028e;
            if (b()) {
                v2.l lVar = (v2.l) v2.k.b().f13795a;
                boolean z3 = true;
                if (lVar != null) {
                    if (lVar.f13797L) {
                        boolean z4 = lVar.f13798M;
                        t tVar = (t) this.j.get(c1803b);
                        if (tVar != null) {
                            InterfaceC1708d interfaceC1708d = tVar.f13556f;
                            if (interfaceC1708d instanceof AbstractC1844f) {
                                AbstractC1844f abstractC1844f = (AbstractC1844f) interfaceC1708d;
                                if (abstractC1844f.f13778u != null && !abstractC1844f.g()) {
                                    C1842d a6 = y.a(tVar, abstractC1844f, i6);
                                    if (a6 != null) {
                                        tVar.f13565p++;
                                        z3 = a6.f13739M;
                                    }
                                }
                            }
                        }
                        z3 = z4;
                    }
                }
                long j6 = 0;
                if (z3) {
                    j = System.currentTimeMillis();
                } else {
                    j = 0;
                }
                if (z3) {
                    j6 = SystemClock.elapsedRealtime();
                }
                long j7 = j6;
                c1807f = this;
                yVar = new y(c1807f, i6, c1803b, j, j7);
                if (yVar == null) {
                    b3.o oVar = jVar.f6233a;
                    I2.e eVar = c1807f.f13532n;
                    eVar.getClass();
                    oVar.i(new ExecutorC1354b(eVar, 1), yVar);
                    return;
                }
                return;
            }
            yVar = null;
            c1807f = this;
            if (yVar == null) {
            }
        }
    }

    public final void h(s2.b bVar, int i6) {
        if (!c(bVar, i6)) {
            I2.e eVar = this.f13532n;
            eVar.sendMessage(eVar.obtainMessage(5, i6, 0, bVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0301  */
    /* JADX WARN: Type inference failed for: r14v0, types: [t2.g, x2.b] */
    /* JADX WARN: Type inference failed for: r3v42, types: [t2.g, x2.b] */
    /* JADX WARN: Type inference failed for: r3v53, types: [t2.g, x2.b] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        t tVar;
        boolean z3;
        Status status;
        s2.d[] g6;
        Context context = this.f13524e;
        Y.g gVar = this.f13531m;
        I2.e eVar = this.f13532n;
        ConcurrentHashMap concurrentHashMap = this.j;
        int i6 = message.what;
        long j = 300000;
        switch (i6) {
            case 1:
                if (true == ((Boolean) message.obj).booleanValue()) {
                    j = 10000;
                }
                this.f13520a = j;
                eVar.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    eVar.sendMessageDelayed(eVar.obtainMessage(12, (C1803b) it.next()), this.f13520a);
                }
                return true;
            case 2:
                throw AbstractC0025m0.f(message.obj);
            case 3:
                for (t tVar2 : concurrentHashMap.values()) {
                    v2.v.c(tVar2.f13566q.f13532n);
                    tVar2.f13564o = null;
                    tVar2.m();
                }
                return true;
            case 4:
            case 8:
            case 13:
                C1791A c1791a = (C1791A) message.obj;
                AbstractC1711g abstractC1711g = c1791a.f13482c;
                AbstractC1798H abstractC1798H = c1791a.f13480a;
                t tVar3 = (t) concurrentHashMap.get(abstractC1711g.f13028e);
                if (tVar3 == null) {
                    tVar3 = e(c1791a.f13482c);
                }
                if (tVar3.f13556f.m() && this.f13528i.get() != c1791a.f13481b) {
                    abstractC1798H.a(f13516p);
                    tVar3.q();
                    return true;
                }
                tVar3.n(abstractC1798H);
                return true;
            case 5:
                int i7 = message.arg1;
                s2.b bVar = (s2.b) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        tVar = (t) it2.next();
                        if (tVar.f13560k == i7) {
                        }
                    } else {
                        tVar = null;
                    }
                }
                if (tVar != null) {
                    int i8 = bVar.f12765L;
                    if (i8 == 13) {
                        this.f13525f.getClass();
                        AtomicBoolean atomicBoolean = s2.i.f12781a;
                        tVar.b(new Status(17, "Error resolution was canceled by the user, original error message: " + s2.b.c(i8) + ": " + bVar.f12767Q, null, null));
                        return true;
                    }
                    tVar.b(d(tVar.f13557g, bVar));
                    return true;
                }
                Log.wtf("GoogleApiManager", AbstractC0025m0.k("Could not find API instance ", i7, " while trying to fail enqueued calls."), new Exception());
                return true;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                if (context.getApplicationContext() instanceof Application) {
                    ComponentCallbacks2C1805d.a((Application) context.getApplicationContext());
                    ComponentCallbacks2C1805d componentCallbacks2C1805d = ComponentCallbacks2C1805d.f13511X;
                    s sVar = new s(this);
                    componentCallbacks2C1805d.getClass();
                    synchronized (componentCallbacks2C1805d) {
                        componentCallbacks2C1805d.f13514M.add(sVar);
                    }
                    AtomicBoolean atomicBoolean2 = componentCallbacks2C1805d.f13512H;
                    AtomicBoolean atomicBoolean3 = componentCallbacks2C1805d.f13513L;
                    if (!atomicBoolean3.get()) {
                        if (!C2.c.b()) {
                            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                            ActivityManager.getMyMemoryState(runningAppProcessInfo);
                            if (!atomicBoolean3.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                                atomicBoolean2.set(true);
                            }
                        } else {
                            z3 = true;
                            if (!z3) {
                                this.f13520a = 300000L;
                                return true;
                            }
                        }
                    }
                    z3 = atomicBoolean2.get();
                    if (!z3) {
                    }
                }
                return true;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                e((AbstractC1711g) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    t tVar4 = (t) concurrentHashMap.get(message.obj);
                    v2.v.c(tVar4.f13566q.f13532n);
                    if (tVar4.f13562m) {
                        tVar4.m();
                        return true;
                    }
                }
                return true;
            case 10:
                gVar.getClass();
                Y.b bVar2 = new Y.b(gVar);
                while (bVar2.hasNext()) {
                    t tVar5 = (t) concurrentHashMap.remove((C1803b) bVar2.next());
                    if (tVar5 != null) {
                        tVar5.q();
                    }
                }
                gVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    t tVar6 = (t) concurrentHashMap.get(message.obj);
                    C1807f c1807f = tVar6.f13566q;
                    v2.v.c(c1807f.f13532n);
                    boolean z4 = tVar6.f13562m;
                    if (z4) {
                        C1803b c1803b = tVar6.f13557g;
                        I2.e eVar2 = tVar6.f13566q.f13532n;
                        if (z4) {
                            eVar2.removeMessages(11, c1803b);
                            eVar2.removeMessages(9, c1803b);
                            tVar6.f13562m = false;
                        }
                        if (c1807f.f13525f.c(c1807f.f13524e, s2.f.f12778a) == 18) {
                            status = new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null);
                        } else {
                            status = new Status(22, "API failed to connect while resuming due to an unknown error.", null, null);
                        }
                        tVar6.b(status);
                        tVar6.f13556f.e("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    t tVar7 = (t) concurrentHashMap.get(message.obj);
                    v2.v.c(tVar7.f13566q.f13532n);
                    InterfaceC1708d interfaceC1708d = tVar7.f13556f;
                    if (interfaceC1708d.a() && tVar7.j.isEmpty()) {
                        io.sentry.util.q qVar = tVar7.f13558h;
                        if (((Map) qVar.f10417L).isEmpty() && ((Map) qVar.f10418M).isEmpty()) {
                            interfaceC1708d.e("Timing out service connection.");
                            return true;
                        }
                        tVar7.i();
                    }
                    return true;
                }
                return true;
            case 14:
                throw AbstractC0025m0.f(message.obj);
            case 15:
                u uVar = (u) message.obj;
                if (concurrentHashMap.containsKey(uVar.f13567a)) {
                    t tVar8 = (t) concurrentHashMap.get(uVar.f13567a);
                    if (tVar8.f13563n.contains(uVar) && !tVar8.f13562m) {
                        if (!tVar8.f13556f.a()) {
                            tVar8.m();
                            return true;
                        }
                        tVar8.e();
                        return true;
                    }
                }
                return true;
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                u uVar2 = (u) message.obj;
                if (concurrentHashMap.containsKey(uVar2.f13567a)) {
                    t tVar9 = (t) concurrentHashMap.get(uVar2.f13567a);
                    ArrayList arrayList = tVar9.f13563n;
                    C1807f c1807f2 = tVar9.f13566q;
                    LinkedList<AbstractC1798H> linkedList = tVar9.f13555e;
                    if (arrayList.remove(uVar2)) {
                        c1807f2.f13532n.removeMessages(15, uVar2);
                        c1807f2.f13532n.removeMessages(16, uVar2);
                        s2.d dVar = uVar2.f13568b;
                        ArrayList arrayList2 = new ArrayList(linkedList.size());
                        for (AbstractC1798H abstractC1798H2 : linkedList) {
                            if ((abstractC1798H2 instanceof x) && (g6 = ((x) abstractC1798H2).g(tVar9)) != null) {
                                int length = g6.length;
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= length) {
                                        break;
                                    }
                                    if (v2.v.k(g6[i9], dVar)) {
                                        if (i9 >= 0) {
                                            arrayList2.add(abstractC1798H2);
                                        }
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                        }
                        int size = arrayList2.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            AbstractC1798H abstractC1798H3 = (AbstractC1798H) arrayList2.get(i10);
                            linkedList.remove(abstractC1798H3);
                            abstractC1798H3.b(new t2.o(dVar));
                        }
                    }
                }
                return true;
            case 17:
                v2.m mVar = this.f13522c;
                if (mVar != null) {
                    if (mVar.f13801H > 0 || b()) {
                        if (this.f13523d == null) {
                            this.f13523d = new AbstractC1711g(this.f13524e, null, C1886b.f14042k, v2.n.f13803L, C1710f.f13021c);
                        }
                        this.f13523d.e(mVar);
                    }
                    this.f13522c = null;
                    return true;
                }
                return true;
            case 18:
                z zVar = (z) message.obj;
                long j6 = zVar.f13583c;
                C1847i c1847i = zVar.f13581a;
                int i11 = zVar.f13582b;
                if (j6 == 0) {
                    v2.m mVar2 = new v2.m(i11, Arrays.asList(c1847i));
                    if (this.f13523d == null) {
                        this.f13523d = new AbstractC1711g(this.f13524e, null, C1886b.f14042k, v2.n.f13803L, C1710f.f13021c);
                    }
                    this.f13523d.e(mVar2);
                    return true;
                }
                v2.m mVar3 = this.f13522c;
                if (mVar3 != null) {
                    List list = mVar3.f13802L;
                    if (mVar3.f13801H == i11 && (list == null || list.size() < zVar.f13584d)) {
                        v2.m mVar4 = this.f13522c;
                        if (mVar4.f13802L == null) {
                            mVar4.f13802L = new ArrayList();
                        }
                        mVar4.f13802L.add(c1847i);
                    } else {
                        eVar.removeMessages(17);
                        v2.m mVar5 = this.f13522c;
                        if (mVar5 != null) {
                            if (mVar5.f13801H > 0 || b()) {
                                if (this.f13523d == null) {
                                    this.f13523d = new AbstractC1711g(this.f13524e, null, C1886b.f14042k, v2.n.f13803L, C1710f.f13021c);
                                }
                                this.f13523d.e(mVar5);
                            }
                            this.f13522c = null;
                        }
                    }
                }
                if (this.f13522c == null) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(c1847i);
                    this.f13522c = new v2.m(i11, arrayList3);
                    eVar.sendMessageDelayed(eVar.obtainMessage(17), zVar.f13583c);
                    return true;
                }
                return true;
            case 19:
                this.f13521b = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i6);
                return false;
        }
    }
}
