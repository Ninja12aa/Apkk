package com.google.android.gms.common.api.internal;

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
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC0577l;
import com.google.android.gms.common.internal.C0582q;
import com.google.android.gms.common.internal.C0583s;
import com.google.android.gms.common.internal.C0584t;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.internal.base.zad;
import com.google.android.gms.internal.base.zak;
import com.google.android.gms.internal.base.zao;
import com.google.android.gms.internal.common.zzaa;
import com.google.android.gms.internal.common.zzi;
import com.google.android.gms.internal.common.zzj;
import com.google.android.gms.internal.common.zzz;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import u3.C1283b;
import u3.C1285d;
import u3.C1287f;
import v0.C1360c;
import w3.C1416b;
import x.C1423a;
import x.C1428f;

/* renamed from: com.google.android.gms.common.api.internal.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0548g implements Handler.Callback {

    /* renamed from: C, reason: collision with root package name */
    public static final Status f10052C = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* renamed from: D, reason: collision with root package name */
    public static final Status f10053D = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* renamed from: E, reason: collision with root package name */
    public static final Object f10054E = new Object();

    /* renamed from: F, reason: collision with root package name */
    public static C0548g f10055F;

    /* renamed from: A, reason: collision with root package name */
    public final zao f10056A;

    /* renamed from: B, reason: collision with root package name */
    public volatile boolean f10057B;

    /* renamed from: a, reason: collision with root package name */
    public long f10058a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10059b;

    /* renamed from: c, reason: collision with root package name */
    public com.google.android.gms.common.internal.u f10060c;

    /* renamed from: d, reason: collision with root package name */
    public C1416b f10061d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f10062e;

    /* renamed from: f, reason: collision with root package name */
    public final C1287f f10063f;

    /* renamed from: t, reason: collision with root package name */
    public final b5.m f10064t;

    /* renamed from: u, reason: collision with root package name */
    public final AtomicInteger f10065u;

    /* renamed from: v, reason: collision with root package name */
    public final AtomicInteger f10066v;

    /* renamed from: w, reason: collision with root package name */
    public final ConcurrentHashMap f10067w;

    /* renamed from: x, reason: collision with root package name */
    public DialogInterfaceOnCancelListenerC0565y f10068x;

    /* renamed from: y, reason: collision with root package name */
    public final C1428f f10069y;

    /* renamed from: z, reason: collision with root package name */
    public final C1428f f10070z;

    public C0548g(Context context, Looper looper) {
        C1287f c1287f = C1287f.f16542d;
        this.f10058a = 10000L;
        this.f10059b = false;
        this.f10065u = new AtomicInteger(1);
        this.f10066v = new AtomicInteger(0);
        this.f10067w = new ConcurrentHashMap(5, 0.75f, 1);
        this.f10068x = null;
        this.f10069y = new C1428f(0);
        this.f10070z = new C1428f(0);
        this.f10057B = true;
        this.f10062e = context;
        zao zaoVar = new zao(looper, this);
        this.f10056A = zaoVar;
        this.f10063f = c1287f;
        this.f10064t = new b5.m(7);
        PackageManager packageManager = context.getPackageManager();
        if (B3.b.f428e == null) {
            B3.b.f428e = Boolean.valueOf(B3.b.d() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (B3.b.f428e.booleanValue()) {
            this.f10057B = false;
        }
        zaoVar.sendMessage(zaoVar.obtainMessage(6));
    }

    public static void a() {
        synchronized (f10054E) {
            try {
                C0548g c0548g = f10055F;
                if (c0548g != null) {
                    c0548g.f10066v.incrementAndGet();
                    zao zaoVar = c0548g.f10056A;
                    zaoVar.sendMessageAtFrontOfQueue(zaoVar.obtainMessage(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Status c(C0542a c0542a, C1283b c1283b) {
        String str = c0542a.f10044b.f9985c;
        String valueOf = String.valueOf(c1283b);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), c1283b.f16533c, c1283b);
    }

    public static C0548g d(Context context) {
        C0548g c0548g;
        HandlerThread handlerThread;
        synchronized (f10054E) {
            if (f10055F == null) {
                synchronized (AbstractC0577l.f10177a) {
                    try {
                        handlerThread = AbstractC0577l.f10179c;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            AbstractC0577l.f10179c = handlerThread2;
                            handlerThread2.start();
                            handlerThread = AbstractC0577l.f10179c;
                        }
                    } finally {
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = C1287f.f16541c;
                f10055F = new C0548g(applicationContext, looper);
            }
            c0548g = f10055F;
        }
        return c0548g;
    }

    public final A b(com.google.android.gms.common.api.l lVar) {
        ConcurrentHashMap concurrentHashMap = this.f10067w;
        C0542a apiKey = lVar.getApiKey();
        A a2 = (A) concurrentHashMap.get(apiKey);
        if (a2 == null) {
            a2 = new A(this, lVar);
            concurrentHashMap.put(apiKey, a2);
        }
        if (a2.f9987b.requiresSignIn()) {
            this.f10070z.add(apiKey);
        }
        a2.r();
        return a2;
    }

    public final void e(DialogInterfaceOnCancelListenerC0565y dialogInterfaceOnCancelListenerC0565y) {
        synchronized (f10054E) {
            try {
                if (this.f10068x != dialogInterfaceOnCancelListenerC0565y) {
                    this.f10068x = dialogInterfaceOnCancelListenerC0565y;
                    this.f10069y.clear();
                }
                this.f10069y.addAll(dialogInterfaceOnCancelListenerC0565y.f10084e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean f() {
        int i9;
        if (this.f10059b) {
            return false;
        }
        C0584t c0584t = (C0584t) C0583s.b().f10194a;
        if (c0584t != null && !c0584t.f10196b) {
            return false;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.f10064t.f9451b;
        synchronized (sparseIntArray) {
            i9 = sparseIntArray.get(203400000, -1);
        }
        return i9 == -1 || i9 == 0;
    }

    public final boolean g(C1283b c1283b, int i9) {
        boolean booleanValue;
        boolean isInstantApp;
        PendingIntent activity;
        Boolean bool;
        C1287f c1287f = this.f10063f;
        Context context = this.f10062e;
        c1287f.getClass();
        synchronized (D3.c.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = D3.c.f1427a;
            if (context2 != null && (bool = D3.c.f1428b) != null && context2 == applicationContext) {
                booleanValue = bool.booleanValue();
            }
            D3.c.f1428b = null;
            if (B3.b.d()) {
                isInstantApp = applicationContext.getPackageManager().isInstantApp();
                D3.c.f1428b = Boolean.valueOf(isInstantApp);
            } else {
                try {
                    context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                    D3.c.f1428b = Boolean.TRUE;
                } catch (ClassNotFoundException unused) {
                    D3.c.f1428b = Boolean.FALSE;
                }
            }
            D3.c.f1427a = applicationContext;
            booleanValue = D3.c.f1428b.booleanValue();
        }
        if (booleanValue) {
            return false;
        }
        int i10 = c1283b.f16532b;
        if (i10 == 0 || (activity = c1283b.f16533c) == null) {
            Intent a2 = c1287f.a(i10, context, null);
            activity = a2 != null ? PendingIntent.getActivity(context, 0, a2, 201326592) : null;
        }
        if (activity == null) {
            return false;
        }
        int i11 = c1283b.f16532b;
        int i12 = GoogleApiActivity.f9970b;
        Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
        intent.putExtra("pending_intent", activity);
        intent.putExtra("failing_client_id", i9);
        intent.putExtra("notify_manager", true);
        c1287f.g(context, i11, PendingIntent.getActivity(context, 0, intent, zak.zaa | 134217728));
        return true;
    }

    public final void h(C1283b c1283b, int i9) {
        if (g(c1283b, i9)) {
            return;
        }
        zao zaoVar = this.f10056A;
        zaoVar.sendMessage(zaoVar.obtainMessage(5, i9, 0, c1283b));
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        A a2;
        boolean z8;
        boolean isIsolated;
        C1285d[] f9;
        long j9;
        int i9;
        int i10 = message.what;
        zao zaoVar = this.f10056A;
        ConcurrentHashMap concurrentHashMap = this.f10067w;
        com.google.android.gms.common.internal.v vVar = com.google.android.gms.common.internal.v.f10202a;
        switch (i10) {
            case 1:
                this.f10058a = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                zaoVar.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    zaoVar.sendMessageDelayed(zaoVar.obtainMessage(12, (C0542a) it.next()), this.f10058a);
                }
                return true;
            case 2:
                message.obj.getClass();
                throw new ClassCastException();
            case 3:
                for (A a4 : concurrentHashMap.values()) {
                    com.google.android.gms.common.internal.D.c(a4.f9996q.f10056A);
                    a4.f9994o = null;
                    a4.r();
                }
                return true;
            case 4:
            case 8:
            case 13:
                H h9 = (H) message.obj;
                com.google.android.gms.common.api.l lVar = h9.f10011c;
                A a6 = (A) concurrentHashMap.get(lVar.getApiKey());
                if (a6 == null) {
                    a6 = b(lVar);
                }
                boolean requiresSignIn = a6.f9987b.requiresSignIn();
                Q q4 = h9.f10009a;
                if (!requiresSignIn || this.f10066v.get() == h9.f10010b) {
                    a6.p(q4);
                    return true;
                }
                q4.a(f10052C);
                a6.q();
                return true;
            case 5:
                int i11 = message.arg1;
                C1283b c1283b = (C1283b) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        a2 = (A) it2.next();
                        if (a2.f9992k == i11) {
                        }
                    } else {
                        a2 = null;
                    }
                }
                if (a2 == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i11).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i11);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i12 = c1283b.f16532b;
                if (i12 != 13) {
                    a2.j(c(a2.f9988c, c1283b));
                    return true;
                }
                this.f10063f.getClass();
                AtomicBoolean atomicBoolean = u3.j.f16546a;
                String i13 = C1283b.i(i12);
                int length = String.valueOf(i13).length();
                String str = c1283b.f16534d;
                StringBuilder sb2 = new StringBuilder(length + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(i13);
                sb2.append(": ");
                sb2.append(str);
                a2.j(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                Context context = this.f10062e;
                if (context.getApplicationContext() instanceof Application) {
                    ComponentCallbacks2C0544c.b((Application) context.getApplicationContext());
                    ComponentCallbacks2C0544c componentCallbacks2C0544c = ComponentCallbacks2C0544c.f10047e;
                    componentCallbacks2C0544c.a(new U4.g(this));
                    AtomicBoolean atomicBoolean2 = componentCallbacks2C0544c.f10049b;
                    boolean z9 = atomicBoolean2.get();
                    AtomicBoolean atomicBoolean3 = componentCallbacks2C0544c.f10048a;
                    if (!z9) {
                        Boolean bool = B3.b.f431h;
                        if (bool == null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                isIsolated = Process.isIsolated();
                                bool = Boolean.valueOf(isIsolated);
                            } else {
                                try {
                                    Object zza = zzj.zza(Process.class, "isIsolated", new zzi[0]);
                                    Object[] objArr = new Object[0];
                                    if (zza == null) {
                                        throw new zzaa(zzz.zza("expected a non-null reference", objArr));
                                    }
                                    bool = (Boolean) zza;
                                } catch (ReflectiveOperationException unused) {
                                    bool = Boolean.FALSE;
                                }
                            }
                            B3.b.f431h = bool;
                        }
                        if (bool.booleanValue()) {
                            z8 = true;
                            if (!z8) {
                                this.f10058a = 300000L;
                            }
                        } else {
                            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                            ActivityManager.getMyMemoryState(runningAppProcessInfo);
                            if (!atomicBoolean2.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                                atomicBoolean3.set(true);
                            }
                        }
                    }
                    z8 = atomicBoolean3.get();
                    if (!z8) {
                    }
                }
                return true;
            case 7:
                b((com.google.android.gms.common.api.l) message.obj);
                return true;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                if (concurrentHashMap.containsKey(message.obj)) {
                    A a9 = (A) concurrentHashMap.get(message.obj);
                    com.google.android.gms.common.internal.D.c(a9.f9996q.f10056A);
                    if (a9.m) {
                        a9.r();
                        return true;
                    }
                }
                return true;
            case 10:
                C1428f c1428f = this.f10070z;
                c1428f.getClass();
                C1423a c1423a = new C1423a(c1428f);
                while (c1423a.hasNext()) {
                    A a10 = (A) concurrentHashMap.remove((C0542a) c1423a.next());
                    if (a10 != null) {
                        a10.q();
                    }
                }
                c1428f.clear();
                return true;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                if (concurrentHashMap.containsKey(message.obj)) {
                    A a11 = (A) concurrentHashMap.get(message.obj);
                    C0548g c0548g = a11.f9996q;
                    com.google.android.gms.common.internal.D.c(c0548g.f10056A);
                    boolean z10 = a11.m;
                    if (z10) {
                        if (z10) {
                            C0548g c0548g2 = a11.f9996q;
                            zao zaoVar2 = c0548g2.f10056A;
                            C0542a c0542a = a11.f9988c;
                            zaoVar2.removeMessages(11, c0542a);
                            c0548g2.f10056A.removeMessages(9, c0542a);
                            a11.m = false;
                        }
                        a11.j(c0548g.f10063f.c(c0548g.f10062e, u3.g.f16543a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        a11.f9987b.disconnect("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ((A) concurrentHashMap.get(message.obj)).l(true);
                    return true;
                }
                return true;
            case 14:
                z zVar = (z) message.obj;
                C0542a c0542a2 = zVar.f10086a;
                boolean containsKey = concurrentHashMap.containsKey(c0542a2);
                TaskCompletionSource taskCompletionSource = zVar.f10087b;
                if (containsKey) {
                    taskCompletionSource.setResult(Boolean.valueOf(((A) concurrentHashMap.get(c0542a2)).l(false)));
                    return true;
                }
                taskCompletionSource.setResult(Boolean.FALSE);
                return true;
            case 15:
                B b9 = (B) message.obj;
                if (concurrentHashMap.containsKey(b9.f9997a)) {
                    A a12 = (A) concurrentHashMap.get(b9.f9997a);
                    if (a12.f9993n.contains(b9) && !a12.m) {
                        if (a12.f9987b.isConnected()) {
                            a12.f();
                            return true;
                        }
                        a12.r();
                        return true;
                    }
                }
                return true;
            case 16:
                B b10 = (B) message.obj;
                if (concurrentHashMap.containsKey(b10.f9997a)) {
                    A a13 = (A) concurrentHashMap.get(b10.f9997a);
                    if (a13.f9993n.remove(b10)) {
                        C0548g c0548g3 = a13.f9996q;
                        c0548g3.f10056A.removeMessages(15, b10);
                        c0548g3.f10056A.removeMessages(16, b10);
                        LinkedList linkedList = a13.f9986a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        Iterator it3 = linkedList.iterator();
                        while (true) {
                            boolean hasNext = it3.hasNext();
                            C1285d c1285d = b10.f9998b;
                            if (hasNext) {
                                Q q5 = (Q) it3.next();
                                if ((q5 instanceof G) && (f9 = ((G) q5).f(a13)) != null) {
                                    int length2 = f9.length;
                                    int i14 = 0;
                                    while (true) {
                                        if (i14 >= length2) {
                                            break;
                                        }
                                        if (!com.google.android.gms.common.internal.D.j(f9[i14], c1285d)) {
                                            i14++;
                                        } else if (i14 >= 0) {
                                            arrayList.add(q5);
                                        }
                                    }
                                }
                            } else {
                                int size = arrayList.size();
                                for (int i15 = 0; i15 < size; i15++) {
                                    Q q9 = (Q) arrayList.get(i15);
                                    linkedList.remove(q9);
                                    q9.b(new com.google.android.gms.common.api.w(c1285d));
                                }
                            }
                        }
                    }
                }
                return true;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                com.google.android.gms.common.internal.u uVar = this.f10060c;
                if (uVar != null) {
                    if (uVar.f10200a > 0 || f()) {
                        if (this.f10061d == null) {
                            this.f10061d = new C1416b(this.f10062e, null, C1416b.f17290a, vVar, com.google.android.gms.common.api.k.f10088c);
                        }
                        C1416b c1416b = this.f10061d;
                        c1416b.getClass();
                        O6.B a14 = AbstractC0562v.a();
                        a14.f5049e = new C1285d[]{zad.zaa};
                        a14.f5047c = false;
                        a14.f5048d = new C1360c(uVar);
                        c1416b.doBestEffortWrite(a14.a());
                    }
                    this.f10060c = null;
                    return true;
                }
                return true;
            case 18:
                F f10 = (F) message.obj;
                long j10 = f10.f10007c;
                C0582q c0582q = f10.f10005a;
                int i16 = f10.f10006b;
                if (j10 == 0) {
                    com.google.android.gms.common.internal.u uVar2 = new com.google.android.gms.common.internal.u(i16, Arrays.asList(c0582q));
                    if (this.f10061d == null) {
                        this.f10061d = new C1416b(this.f10062e, null, C1416b.f17290a, vVar, com.google.android.gms.common.api.k.f10088c);
                    }
                    C1416b c1416b2 = this.f10061d;
                    c1416b2.getClass();
                    O6.B a15 = AbstractC0562v.a();
                    a15.f5049e = new C1285d[]{zad.zaa};
                    a15.f5047c = false;
                    a15.f5048d = new C1360c(uVar2);
                    c1416b2.doBestEffortWrite(a15.a());
                    return true;
                }
                com.google.android.gms.common.internal.u uVar3 = this.f10060c;
                if (uVar3 != null) {
                    List list = uVar3.f10201b;
                    if (uVar3.f10200a != i16 || (list != null && list.size() >= f10.f10008d)) {
                        zaoVar.removeMessages(17);
                        com.google.android.gms.common.internal.u uVar4 = this.f10060c;
                        if (uVar4 != null) {
                            if (uVar4.f10200a > 0 || f()) {
                                if (this.f10061d == null) {
                                    i9 = i16;
                                    j9 = j10;
                                    this.f10061d = new C1416b(this.f10062e, null, C1416b.f17290a, vVar, com.google.android.gms.common.api.k.f10088c);
                                } else {
                                    j9 = j10;
                                    i9 = i16;
                                }
                                C1416b c1416b3 = this.f10061d;
                                c1416b3.getClass();
                                O6.B a16 = AbstractC0562v.a();
                                a16.f5049e = new C1285d[]{zad.zaa};
                                a16.f5047c = false;
                                a16.f5048d = new C1360c(uVar4);
                                c1416b3.doBestEffortWrite(a16.a());
                            } else {
                                j9 = j10;
                                i9 = i16;
                            }
                            this.f10060c = null;
                            if (this.f10060c == null) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(c0582q);
                                this.f10060c = new com.google.android.gms.common.internal.u(i9, arrayList2);
                                zaoVar.sendMessageDelayed(zaoVar.obtainMessage(17), j9);
                                return true;
                            }
                            return true;
                        }
                    } else {
                        com.google.android.gms.common.internal.u uVar5 = this.f10060c;
                        if (uVar5.f10201b == null) {
                            uVar5.f10201b = new ArrayList();
                        }
                        uVar5.f10201b.add(c0582q);
                    }
                }
                j9 = j10;
                i9 = i16;
                if (this.f10060c == null) {
                }
                return true;
            case 19:
                this.f10059b = false;
                return true;
            default:
                StringBuilder sb3 = new StringBuilder(String.valueOf(i10).length() + 20);
                sb3.append("Unknown message id: ");
                sb3.append(i10);
                Log.w("GoogleApiManager", sb3.toString());
                return false;
        }
    }
}
