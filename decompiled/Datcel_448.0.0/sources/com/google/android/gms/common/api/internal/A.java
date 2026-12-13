package com.google.android.gms.common.api.internal;

import S0.C0272w;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC0571f;
import com.google.android.gms.common.internal.C0573h;
import com.google.android.gms.common.internal.C0583s;
import com.google.android.gms.internal.base.zao;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import u3.C1283b;
import u3.C1285d;
import w3.C1417c;
import x.C1427e;

/* loaded from: classes.dex */
public final class A implements com.google.android.gms.common.api.m, com.google.android.gms.common.api.n {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f9986a;

    /* renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.common.api.g f9987b;

    /* renamed from: c, reason: collision with root package name */
    public final C0542a f9988c;

    /* renamed from: d, reason: collision with root package name */
    public final C0564x f9989d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f9990e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f9991f;

    /* renamed from: k, reason: collision with root package name */
    public final int f9992k;
    public final I l;
    public boolean m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f9993n;

    /* renamed from: o, reason: collision with root package name */
    public C1283b f9994o;

    /* renamed from: p, reason: collision with root package name */
    public int f9995p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0548g f9996q;

    public A(C0548g c0548g, com.google.android.gms.common.api.l lVar) {
        Objects.requireNonNull(c0548g);
        this.f9996q = c0548g;
        this.f9986a = new LinkedList();
        this.f9990e = new HashSet();
        this.f9991f = new HashMap();
        this.f9993n = new ArrayList();
        this.f9994o = null;
        this.f9995p = 0;
        zao zaoVar = c0548g.f10056A;
        com.google.android.gms.common.api.g zaa = lVar.zaa(zaoVar.getLooper(), this);
        this.f9987b = zaa;
        this.f9988c = lVar.getApiKey();
        this.f9989d = new C0564x();
        this.f9992k = lVar.zab();
        if (zaa.requiresSignIn()) {
            this.l = lVar.zac(c0548g.f10062e, zaoVar);
        } else {
            this.l = null;
        }
    }

    public final void a() {
        C0548g c0548g = this.f9996q;
        com.google.android.gms.common.internal.D.c(c0548g.f10056A);
        this.f9994o = null;
        m(C1283b.f16530e);
        if (this.m) {
            zao zaoVar = c0548g.f10056A;
            C0542a c0542a = this.f9988c;
            zaoVar.removeMessages(11, c0542a);
            c0548g.f10056A.removeMessages(9, c0542a);
            this.m = false;
        }
        Iterator it = this.f9991f.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        f();
        k();
    }

    public final void b(int i9) {
        com.google.android.gms.common.internal.D.c(this.f9996q.f10056A);
        this.f9994o = null;
        this.m = true;
        String lastDisconnectMessage = this.f9987b.getLastDisconnectMessage();
        C0564x c0564x = this.f9989d;
        c0564x.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i9 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i9 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (lastDisconnectMessage != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(lastDisconnectMessage);
        }
        c0564x.a(new Status(20, sb.toString(), null, null), true);
        C0548g c0548g = this.f9996q;
        zao zaoVar = c0548g.f10056A;
        C0542a c0542a = this.f9988c;
        zaoVar.sendMessageDelayed(Message.obtain(zaoVar, 9, c0542a), 5000L);
        zao zaoVar2 = c0548g.f10056A;
        zaoVar2.sendMessageDelayed(Message.obtain(zaoVar2, 11, c0542a), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) c0548g.f10064t.f9451b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.f9991f.values().iterator();
        if (it.hasNext()) {
            U4.e.n(it.next());
            throw null;
        }
    }

    public final boolean c(C1283b c1283b) {
        synchronized (C0548g.f10054E) {
            try {
                C0548g c0548g = this.f9996q;
                if (c0548g.f10068x == null || !c0548g.f10069y.contains(this.f9988c)) {
                    return false;
                }
                DialogInterfaceOnCancelListenerC0565y dialogInterfaceOnCancelListenerC0565y = c0548g.f10068x;
                int i9 = this.f9992k;
                dialogInterfaceOnCancelListenerC0565y.getClass();
                S s5 = new S(c1283b, i9);
                AtomicReference atomicReference = dialogInterfaceOnCancelListenerC0565y.f10081b;
                while (true) {
                    if (atomicReference.compareAndSet(null, s5)) {
                        dialogInterfaceOnCancelListenerC0565y.f10082c.post(new T(dialogInterfaceOnCancelListenerC0565y, s5));
                        break;
                    }
                    if (atomicReference.get() != null) {
                        break;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0547f
    public final void d(int i9) {
        C0548g c0548g = this.f9996q;
        if (Looper.myLooper() == c0548g.f10056A.getLooper()) {
            b(i9);
        } else {
            c0548g.f10056A.post(new R.a(this, i9));
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0547f
    public final void e() {
        C0548g c0548g = this.f9996q;
        if (Looper.myLooper() == c0548g.f10056A.getLooper()) {
            a();
        } else {
            c0548g.f10056A.post(new C6.c(this));
        }
    }

    public final void f() {
        LinkedList linkedList = this.f9986a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            Q q4 = (Q) arrayList.get(i9);
            if (!this.f9987b.isConnected()) {
                return;
            }
            if (h(q4)) {
                linkedList.remove(q4);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0556o
    public final void g(C1283b c1283b) {
        o(c1283b, null);
    }

    public final boolean h(Q q4) {
        C1285d c1285d;
        if (q4 instanceof G) {
            G g2 = (G) q4;
            C1285d[] f9 = g2.f(this);
            if (f9 != null && f9.length != 0) {
                C1285d[] availableFeatures = this.f9987b.getAvailableFeatures();
                if (availableFeatures == null) {
                    availableFeatures = new C1285d[0];
                }
                C1427e c1427e = new C1427e(availableFeatures.length);
                for (C1285d c1285d2 : availableFeatures) {
                    c1427e.put(c1285d2.f16538a, Long.valueOf(c1285d2.h()));
                }
                int length = f9.length;
                for (int i9 = 0; i9 < length; i9++) {
                    c1285d = f9[i9];
                    Long l = (Long) c1427e.get(c1285d.f16538a);
                    if (l == null || l.longValue() < c1285d.h()) {
                        break;
                    }
                }
            }
            c1285d = null;
            if (c1285d != null) {
                String name = this.f9987b.getClass().getName();
                String str = c1285d.f16538a;
                long h9 = c1285d.h();
                StringBuilder sb = new StringBuilder(name.length() + 53 + String.valueOf(str).length() + 2 + String.valueOf(h9).length() + 2);
                sb.append(name);
                sb.append(" could not execute call because it requires feature (");
                sb.append(str);
                sb.append(", ");
                sb.append(h9);
                sb.append(").");
                Log.w("GoogleApiManager", sb.toString());
                C0548g c0548g = this.f9996q;
                if (!c0548g.f10057B || !g2.g(this)) {
                    g2.b(new com.google.android.gms.common.api.w(c1285d));
                    return true;
                }
                B b9 = new B(this.f9988c, c1285d);
                ArrayList arrayList = this.f9993n;
                int indexOf = arrayList.indexOf(b9);
                if (indexOf >= 0) {
                    B b10 = (B) arrayList.get(indexOf);
                    c0548g.f10056A.removeMessages(15, b10);
                    c0548g.f10056A.sendMessageDelayed(Message.obtain(c0548g.f10056A, 15, b10), 5000L);
                } else {
                    arrayList.add(b9);
                    c0548g.f10056A.sendMessageDelayed(Message.obtain(c0548g.f10056A, 15, b9), 5000L);
                    c0548g.f10056A.sendMessageDelayed(Message.obtain(c0548g.f10056A, 16, b9), 120000L);
                    C1283b c1283b = new C1283b(2, null);
                    if (c(c1283b)) {
                        String str2 = c1285d.f16538a;
                        long h10 = c1285d.h();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 61 + String.valueOf(h10).length());
                        sb2.append("A dialog should be displayed for missing feature: ");
                        sb2.append(str2);
                        sb2.append(", version: ");
                        sb2.append(h10);
                        Log.w("GoogleApiManager", sb2.toString());
                    } else if (c0548g.g(c1283b, this.f9992k)) {
                        String str3 = c1285d.f16538a;
                        long h11 = c1285d.h();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 55 + String.valueOf(h11).length());
                        sb3.append("Notification displayed for missing feature: ");
                        sb3.append(str3);
                        sb3.append(", version: ");
                        sb3.append(h11);
                        Log.w("GoogleApiManager", sb3.toString());
                    }
                }
                return false;
            }
            com.google.android.gms.common.api.g gVar = this.f9987b;
            q4.c(this.f9989d, gVar.requiresSignIn());
            try {
                q4.d(this);
                return true;
            } catch (DeadObjectException unused) {
                d(1);
                gVar.disconnect("DeadObjectException thrown while running ApiCallRunner.");
            }
        } else {
            com.google.android.gms.common.api.g gVar2 = this.f9987b;
            q4.c(this.f9989d, gVar2.requiresSignIn());
            try {
                q4.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                d(1);
                gVar2.disconnect("DeadObjectException thrown while running ApiCallRunner.");
            }
        }
        return true;
    }

    public final void i(Status status, RuntimeException runtimeException, boolean z8) {
        com.google.android.gms.common.internal.D.c(this.f9996q.f10056A);
        if ((status == null) == (runtimeException == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f9986a.iterator();
        while (it.hasNext()) {
            Q q4 = (Q) it.next();
            if (!z8 || q4.f10029a == 2) {
                if (status != null) {
                    q4.a(status);
                } else {
                    q4.b(runtimeException);
                }
                it.remove();
            }
        }
    }

    public final void j(Status status) {
        com.google.android.gms.common.internal.D.c(this.f9996q.f10056A);
        i(status, null, false);
    }

    public final void k() {
        C0548g c0548g = this.f9996q;
        zao zaoVar = c0548g.f10056A;
        C0542a c0542a = this.f9988c;
        zaoVar.removeMessages(12, c0542a);
        zao zaoVar2 = c0548g.f10056A;
        zaoVar2.sendMessageDelayed(zaoVar2.obtainMessage(12, c0542a), c0548g.f10058a);
    }

    public final boolean l(boolean z8) {
        com.google.android.gms.common.internal.D.c(this.f9996q.f10056A);
        com.google.android.gms.common.api.g gVar = this.f9987b;
        if (!gVar.isConnected() || !this.f9991f.isEmpty()) {
            return false;
        }
        C0564x c0564x = this.f9989d;
        if (((Map) c0564x.f10078a).isEmpty() && ((Map) c0564x.f10079b).isEmpty()) {
            gVar.disconnect("Timing out service connection.");
            return true;
        }
        if (!z8) {
            return false;
        }
        k();
        return false;
    }

    public final void m(C1283b c1283b) {
        HashSet hashSet = this.f9990e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (com.google.android.gms.common.internal.D.j(c1283b, C1283b.f16530e)) {
                this.f9987b.getEndpointPackageName();
            }
            throw null;
        }
    }

    public final void n(C1283b c1283b) {
        com.google.android.gms.common.internal.D.c(this.f9996q.f10056A);
        com.google.android.gms.common.api.g gVar = this.f9987b;
        String name = gVar.getClass().getName();
        String valueOf = String.valueOf(c1283b);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        gVar.disconnect(sb.toString());
        o(c1283b, null);
    }

    public final void o(C1283b c1283b, RuntimeException runtimeException) {
        M3.a aVar;
        C0548g c0548g = this.f9996q;
        com.google.android.gms.common.internal.D.c(c0548g.f10056A);
        I i9 = this.l;
        if (i9 != null && (aVar = i9.f10017f) != null) {
            aVar.disconnect();
        }
        com.google.android.gms.common.internal.D.c(this.f9996q.f10056A);
        this.f9994o = null;
        SparseIntArray sparseIntArray = (SparseIntArray) c0548g.f10064t.f9451b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        m(c1283b);
        if ((this.f9987b instanceof C1417c) && c1283b.f16532b != 24) {
            c0548g.f10059b = true;
            zao zaoVar = c0548g.f10056A;
            zaoVar.sendMessageDelayed(zaoVar.obtainMessage(19), 300000L);
        }
        int i10 = c1283b.f16532b;
        if (i10 == 4) {
            j(C0548g.f10053D);
            return;
        }
        if (i10 == 25) {
            j(C0548g.c(this.f9988c, c1283b));
            return;
        }
        LinkedList linkedList = this.f9986a;
        if (linkedList.isEmpty()) {
            this.f9994o = c1283b;
            return;
        }
        if (runtimeException != null) {
            com.google.android.gms.common.internal.D.c(c0548g.f10056A);
            i(null, runtimeException, false);
            return;
        }
        if (!c0548g.f10057B) {
            j(C0548g.c(this.f9988c, c1283b));
            return;
        }
        C0542a c0542a = this.f9988c;
        i(C0548g.c(c0542a, c1283b), null, true);
        if (linkedList.isEmpty() || c(c1283b) || c0548g.g(c1283b, this.f9992k)) {
            return;
        }
        if (c1283b.f16532b == 18) {
            this.m = true;
        }
        if (!this.m) {
            j(C0548g.c(c0542a, c1283b));
        } else {
            zao zaoVar2 = c0548g.f10056A;
            zaoVar2.sendMessageDelayed(Message.obtain(zaoVar2, 9, c0542a), 5000L);
        }
    }

    public final void p(Q q4) {
        com.google.android.gms.common.internal.D.c(this.f9996q.f10056A);
        boolean isConnected = this.f9987b.isConnected();
        LinkedList linkedList = this.f9986a;
        if (isConnected) {
            if (h(q4)) {
                k();
                return;
            } else {
                linkedList.add(q4);
                return;
            }
        }
        linkedList.add(q4);
        C1283b c1283b = this.f9994o;
        if (c1283b == null || c1283b.f16532b == 0 || c1283b.f16533c == null) {
            r();
        } else {
            o(c1283b, null);
        }
    }

    public final void q() {
        com.google.android.gms.common.internal.D.c(this.f9996q.f10056A);
        Status status = C0548g.f10052C;
        j(status);
        this.f9989d.a(status, false);
        for (AbstractC0554m abstractC0554m : (AbstractC0554m[]) this.f9991f.keySet().toArray(new AbstractC0554m[0])) {
            p(new P(4, new TaskCompletionSource()));
        }
        m(new C1283b(4));
        com.google.android.gms.common.api.g gVar = this.f9987b;
        if (gVar.isConnected()) {
            gVar.onUserSignOut(new Y6.f(this));
        }
    }

    public final void r() {
        C0548g c0548g = this.f9996q;
        com.google.android.gms.common.internal.D.c(c0548g.f10056A);
        com.google.android.gms.common.api.g gVar = this.f9987b;
        if (gVar.isConnected() || gVar.isConnecting()) {
            return;
        }
        try {
            int e02 = c0548g.f10064t.e0(c0548g.f10062e, gVar);
            if (e02 != 0) {
                C1283b c1283b = new C1283b(e02, null);
                String name = gVar.getClass().getName();
                String c1283b2 = c1283b.toString();
                StringBuilder sb = new StringBuilder(name.length() + 35 + c1283b2.length());
                sb.append("The service for ");
                sb.append(name);
                sb.append(" is not available: ");
                sb.append(c1283b2);
                Log.w("GoogleApiManager", sb.toString());
                o(c1283b, null);
                return;
            }
            C0272w c0272w = new C0272w(c0548g, gVar, this.f9988c);
            if (gVar.requiresSignIn()) {
                I i9 = this.l;
                com.google.android.gms.common.internal.D.g(i9);
                M3.a aVar = i9.f10017f;
                if (aVar != null) {
                    aVar.disconnect();
                }
                Integer valueOf = Integer.valueOf(System.identityHashCode(i9));
                C0573h c0573h = i9.f10016e;
                c0573h.f10154g = valueOf;
                Handler handler = i9.f10013b;
                Looper looper = handler.getLooper();
                i9.f10017f = (M3.a) i9.f10014c.buildClient(i9.f10012a, looper, c0573h, (Object) c0573h.f10153f, (com.google.android.gms.common.api.m) i9, (com.google.android.gms.common.api.n) i9);
                i9.f10018k = c0272w;
                Set set = i9.f10015d;
                if (set == null || set.isEmpty()) {
                    handler.post(new C6.c(i9));
                } else {
                    M3.a aVar2 = i9.f10017f;
                    aVar2.getClass();
                    aVar2.connect(new C0583s((AbstractC0571f) aVar2));
                }
            }
            try {
                gVar.connect(c0272w);
            } catch (SecurityException e9) {
                o(new C1283b(10), e9);
            }
        } catch (IllegalStateException e10) {
            o(new C1283b(10), e10);
        }
    }
}
