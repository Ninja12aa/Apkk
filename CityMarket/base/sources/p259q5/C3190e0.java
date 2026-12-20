package p259q5;

import T5.f;
import W5.C1246k;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.datastore.preferences.protobuf.C1443e;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p227o5.C3125b;
import p227o5.C3127d;
import p243p5.a;
import p243p5.g;
import p243p5.h;
import p243p5.r;
import p275r5.AbstractC3234c;
import p275r5.C3236e;
import p275r5.C3246o;
import p275r5.C3247p;
import p307t5.j;

/* JADX INFO: renamed from: q5.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3190e0 implements h.b, h.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedList f35083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a.f f35084f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3183b f35085g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C3224w f35086h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashSet f35087i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f35088j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f35089k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final B0 f35090l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f35091m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f35092n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C3125b f35093o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f35094p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C3191f f35095q;

    /* JADX WARN: Multi-variable type inference failed */
    public C3190e0(C3191f c3191f, g gVar) {
        Objects.requireNonNull(c3191f);
        this.f35095q = c3191f;
        this.f35083e = new LinkedList();
        this.f35087i = new HashSet();
        this.f35088j = new HashMap();
        this.f35092n = new ArrayList();
        this.f35093o = null;
        this.f35094p = 0;
        Looper looper = c3191f.f35113n.getLooper();
        C3236e.a aVarE = gVar.e();
        C3236e c3236e = new C3236e(aVarE.f35561a, aVarE.f35562b, null, 0, null, aVarE.f35563c, aVarE.f35564d, aVarE.f35565e, false);
        a.AbstractC0435a abstractC0435a = gVar.f34424d.f34404a;
        C3247p.h(abstractC0435a);
        a.f fVarB = abstractC0435a.b(gVar.f34421a, looper, c3236e, gVar.f34425e, this, this);
        p402z5.a aVar = gVar.f34423c;
        if (aVar != null && (fVarB instanceof AbstractC3234c)) {
            ((AbstractC3234c) fVarB).f35544y = aVar;
        } else if (aVar == null || !(fVarB instanceof ServiceConnectionC3205m)) {
            String str = gVar.f34422b;
            if (str != null && (fVarB instanceof AbstractC3234c)) {
                ((AbstractC3234c) fVarB).f35543x = str;
            }
            if (str != null && (fVarB instanceof ServiceConnectionC3205m)) {
                ((ServiceConnectionC3205m) fVarB).getClass();
            }
        } else {
            ((ServiceConnectionC3205m) fVarB).getClass();
        }
        this.f35084f = fVarB;
        this.f35085g = gVar.f34426f;
        this.f35086h = new C3224w();
        this.f35089k = gVar.f34428h;
        if (!fVarB.q()) {
            this.f35090l = null;
            return;
        }
        Context context = c3191f.f35104e;
        F5.h hVar = c3191f.f35113n;
        C3236e.a aVarE2 = gVar.e();
        this.f35090l = new B0(context, hVar, new C3236e(aVarE2.f35561a, aVarE2.f35562b, null, 0, null, aVarE2.f35563c, aVarE2.f35564d, aVarE2.f35565e, false));
    }

    @Override // p259q5.InterfaceC3189e
    public final void M3(Bundle bundle) {
        C3191f c3191f = this.f35095q;
        if (Looper.myLooper() == c3191f.f35113n.getLooper()) {
            a();
        } else {
            c3191f.f35113n.post(new RunnableC3182a0(this));
        }
    }

    public final void a() {
        a.f fVar = this.f35084f;
        C3191f c3191f = this.f35095q;
        C3247p.d(c3191f.f35113n);
        this.f35093o = null;
        j(C3125b.f33886f);
        if (this.f35091m) {
            F5.h hVar = c3191f.f35113n;
            C3183b c3183b = this.f35085g;
            hVar.removeMessages(11, c3183b);
            c3191f.f35113n.removeMessages(9, c3183b);
            this.f35091m = false;
        }
        Iterator it = this.f35088j.values().iterator();
        while (it.hasNext()) {
            AbstractC3209o abstractC3209o = ((C3223v0) it.next()).f35185a;
            if (k(abstractC3209o.f35147b) != null) {
                it.remove();
            } else {
                try {
                    abstractC3209o.a(fVar, new C1246k<>());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    fVar.d("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException e10) {
                    e = e10;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                } catch (RuntimeException e11) {
                    e = e11;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                }
            }
        }
        d();
        h();
    }

    public final void b(int i10) {
        C3247p.d(this.f35095q.f35113n);
        this.f35093o = null;
        this.f35091m = true;
        String strN = this.f35084f.n();
        C3224w c3224w = this.f35086h;
        c3224w.getClass();
        StringBuilder sb2 = new StringBuilder("The connection to Google Play services was lost");
        if (i10 == 1) {
            sb2.append(" due to service disconnection.");
        } else if (i10 == 3) {
            sb2.append(" due to dead object exception.");
        }
        if (strN != null) {
            sb2.append(" Last reason for disconnect: ");
            sb2.append(strN);
        }
        c3224w.a(true, new Status(20, sb2.toString()));
        C3191f c3191f = this.f35095q;
        F5.h hVar = c3191f.f35113n;
        C3183b c3183b = this.f35085g;
        hVar.sendMessageDelayed(Message.obtain(hVar, 9, c3183b), 5000L);
        F5.h hVar2 = c3191f.f35113n;
        hVar2.sendMessageDelayed(Message.obtain(hVar2, 11, c3183b), 120000L);
        SparseIntArray sparseIntArray = c3191f.f35106g.f35488a;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.f35088j.values().iterator();
        while (it.hasNext()) {
            ((C3223v0) it.next()).f35187c.run();
        }
    }

    public final boolean c(@NonNull C3125b c3125b) {
        synchronized (C3191f.f35098r) {
            try {
                C3191f c3191f = this.f35095q;
                if (c3191f.f35110k == null || !c3191f.f35111l.contains(this.f35085g)) {
                    return false;
                }
                C3226x c3226x = c3191f.f35110k;
                int i10 = this.f35089k;
                c3226x.getClass();
                O0 o10 = new O0(c3125b, i10);
                AtomicReference atomicReference = c3226x.f34990c;
                do {
                    if (atomicReference.compareAndSet(null, o10)) {
                        c3226x.f34991d.post(new Q0(c3226x, o10));
                        break;
                    }
                } while (atomicReference.get() == null);
                c3191f.f35105f.h(c3191f.f35104e, c3125b, true);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        LinkedList linkedList = this.f35083e;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            M0 m1 = (M0) arrayList.get(i10);
            if (!this.f35084f.isConnected()) {
                return;
            }
            if (e(m1)) {
                linkedList.remove(m1);
            }
        }
    }

    public final boolean e(M0 m1) {
        if (!(m1 instanceof AbstractC3215r0)) {
            a.f fVar = this.f35084f;
            m1.c(this.f35086h, fVar.q());
            try {
                m1.d(this);
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                fVar.d("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        AbstractC3215r0 abstractC3215r0 = (AbstractC3215r0) m1;
        C3127d c3127dK = k(abstractC3215r0.f(this));
        if (c3127dK == null) {
            a.f fVar2 = this.f35084f;
            m1.c(this.f35086h, fVar2.q());
            try {
                m1.d(this);
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                fVar2.d("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        String name = this.f35084f.getClass().getName();
        String str = c3127dK.f33895a;
        long jT = c3127dK.t();
        int length = name.length();
        StringBuilder sb2 = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(jT).length() + 2);
        Dc.a.q(sb2, name, " could not execute call because it requires feature (", str, ", ");
        sb2.append(jT);
        sb2.append(").");
        Log.w("GoogleApiManager", sb2.toString());
        C3191f c3191f = this.f35095q;
        if (!c3191f.f35114o || !abstractC3215r0.g(this)) {
            abstractC3215r0.b(new r(c3127dK));
            return true;
        }
        int iH = abstractC3215r0.h(this);
        C3192f0 c3192f0 = new C3192f0(this.f35085g, c3127dK, null);
        ArrayList arrayList = this.f35092n;
        int iIndexOf = arrayList.indexOf(c3192f0);
        if (iIndexOf >= 0) {
            C3192f0 c3192f1 = (C3192f0) arrayList.get(iIndexOf);
            c3191f.f35113n.removeMessages(15, c3192f1);
            c3191f.f35113n.sendMessageDelayed(Message.obtain(c3191f.f35113n, 15, c3192f1), 5000L);
            return false;
        }
        arrayList.add(c3192f0);
        c3191f.f35113n.sendMessageDelayed(Message.obtain(c3191f.f35113n, 15, c3192f0), 5000L);
        c3191f.f35113n.sendMessageDelayed(Message.obtain(c3191f.f35113n, 16, c3192f0), 120000L);
        C3125b c3125b = new C3125b(2, null, null, Integer.valueOf(iH));
        if (c(c3125b)) {
            String str2 = c3127dK.f33895a;
            long jT2 = c3127dK.t();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str2).length() + 61 + String.valueOf(jT2).length());
            sb3.append("A dialog should be displayed for missing feature: ");
            sb3.append(str2);
            sb3.append(", version: ");
            sb3.append(jT2);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        if (!c3191f.g(c3125b, this.f35089k)) {
            return false;
        }
        String str3 = c3127dK.f33895a;
        long jT3 = c3127dK.t();
        StringBuilder sb4 = new StringBuilder(String.valueOf(str3).length() + 55 + String.valueOf(jT3).length());
        sb4.append("Notification displayed for missing feature: ");
        sb4.append(str3);
        sb4.append(", version: ");
        sb4.append(jT3);
        Log.w("GoogleApiManager", sb4.toString());
        return false;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z10) {
        C3247p.d(this.f35095q.f35113n);
        if ((status == null) == (runtimeException == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f35083e.iterator();
        while (it.hasNext()) {
            M0 m1 = (M0) it.next();
            if (!z10 || m1.f34953a == 2) {
                if (status != null) {
                    m1.a(status);
                } else {
                    m1.b(runtimeException);
                }
                it.remove();
            }
        }
    }

    public final void g(Status status) {
        C3247p.d(this.f35095q.f35113n);
        f(status, null, false);
    }

    public final void h() {
        C3191f c3191f = this.f35095q;
        F5.h hVar = c3191f.f35113n;
        C3183b c3183b = this.f35085g;
        hVar.removeMessages(12, c3183b);
        F5.h hVar2 = c3191f.f35113n;
        hVar2.sendMessageDelayed(hVar2.obtainMessage(12, c3183b), c3191f.f35100a);
    }

    public final boolean i(boolean z10) {
        C3247p.d(this.f35095q.f35113n);
        a.f fVar = this.f35084f;
        if (!fVar.isConnected() || !this.f35088j.isEmpty()) {
            return false;
        }
        C3224w c3224w = this.f35086h;
        if (c3224w.f35188a.isEmpty() && c3224w.f35189b.isEmpty()) {
            fVar.d("Timing out service connection.");
            return true;
        }
        if (!z10) {
            return false;
        }
        h();
        return false;
    }

    public final void j(C3125b c3125b) {
        HashSet hashSet = this.f35087i;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((N0) it.next()).a(this.f35085g, c3125b, C3246o.a(c3125b, C3125b.f33886f) ? this.f35084f.h() : null);
        }
        hashSet.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C3127d k(C3127d[] c3127dArr) {
        if (c3127dArr != null && c3127dArr.length != 0) {
            C3127d[] c3127dArrM = this.f35084f.m();
            if (c3127dArrM == null) {
                c3127dArrM = new C3127d[0];
            }
            p080f0.a aVar = new p080f0.a(c3127dArrM.length);
            for (C3127d c3127d : c3127dArrM) {
                aVar.put(c3127d.f33895a, Long.valueOf(c3127d.t()));
            }
            for (C3127d c3127d2 : c3127dArr) {
                Long l9 = (Long) aVar.get(c3127d2.f33895a);
                if (l9 == null || l9.longValue() < c3127d2.t()) {
                    return c3127d2;
                }
            }
        }
        return null;
    }

    @Override // p259q5.InterfaceC3207n
    public final void l(@NonNull C3125b c3125b) {
        n(c3125b, null);
    }

    public final void m(@NonNull C3125b c3125b) {
        C3247p.d(this.f35095q.f35113n);
        a.f fVar = this.f35084f;
        String name = fVar.getClass().getName();
        String strValueOf = String.valueOf(c3125b);
        fVar.d(C1443e.o(new StringBuilder(name.length() + 25 + strValueOf.length()), "onSignInFailed for ", name, " with ", strValueOf));
        n(c3125b, null);
    }

    public final void n(@NonNull C3125b c3125b, RuntimeException runtimeException) {
        f fVar;
        C3191f c3191f = this.f35095q;
        C3247p.d(c3191f.f35113n);
        B0 b10 = this.f35090l;
        if (b10 != null && (fVar = b10.f34919j) != null) {
            fVar.disconnect();
        }
        C3247p.d(this.f35095q.f35113n);
        this.f35093o = null;
        SparseIntArray sparseIntArray = c3191f.f35106g.f35488a;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        j(c3125b);
        if ((this.f35084f instanceof j) && c3125b.f33888b != 24) {
            c3191f.f35101b = true;
            F5.h hVar = c3191f.f35113n;
            hVar.sendMessageDelayed(hVar.obtainMessage(19), 300000L);
        }
        int i10 = c3125b.f33888b;
        if (i10 == 4) {
            g(C3191f.f35097q);
            return;
        }
        if (i10 == 25) {
            g(C3191f.c(this.f35085g, c3125b));
            return;
        }
        LinkedList linkedList = this.f35083e;
        if (linkedList.isEmpty()) {
            this.f35093o = c3125b;
            return;
        }
        if (runtimeException != null) {
            C3247p.d(c3191f.f35113n);
            f(null, runtimeException, false);
            return;
        }
        if (!c3191f.f35114o) {
            g(C3191f.c(this.f35085g, c3125b));
            return;
        }
        C3183b c3183b = this.f35085g;
        f(C3191f.c(c3183b, c3125b), null, true);
        if (linkedList.isEmpty() || c(c3125b) || c3191f.g(c3125b, this.f35089k)) {
            return;
        }
        if (c3125b.f33888b == 18) {
            this.f35091m = true;
        }
        if (!this.f35091m) {
            g(C3191f.c(c3183b, c3125b));
        } else {
            F5.h hVar2 = c3191f.f35113n;
            hVar2.sendMessageDelayed(Message.obtain(hVar2, 9, c3183b), 5000L);
        }
    }

    public final void o(M0 m1) {
        C3247p.d(this.f35095q.f35113n);
        boolean zIsConnected = this.f35084f.isConnected();
        LinkedList linkedList = this.f35083e;
        if (zIsConnected) {
            if (e(m1)) {
                h();
                return;
            } else {
                linkedList.add(m1);
                return;
            }
        }
        linkedList.add(m1);
        C3125b c3125b = this.f35093o;
        if (c3125b == null || !c3125b.t()) {
            q();
        } else {
            n(this.f35093o, null);
        }
    }

    @Override // p259q5.InterfaceC3189e
    public final void onConnectionSuspended(int i10) {
        C3191f c3191f = this.f35095q;
        if (Looper.myLooper() == c3191f.f35113n.getLooper()) {
            b(i10);
        } else {
            c3191f.f35113n.post(new RunnableC3184b0(this, i10));
        }
    }

    public final void p() {
        C3247p.d(this.f35095q.f35113n);
        Status status = C3191f.f35096p;
        g(status);
        C3224w c3224w = this.f35086h;
        c3224w.getClass();
        c3224w.a(false, status);
        for (C3201k.a aVar : (C3201k.a[]) this.f35088j.keySet().toArray(new C3201k.a[0])) {
            o(new L0(aVar, new C1246k()));
        }
        j(new C3125b(4));
        a.f fVar = this.f35084f;
        if (fVar.isConnected()) {
            fVar.a(new C3188d0(this));
        }
    }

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
    public final void q() {
        C3191f c3191f = this.f35095q;
        C3247p.d(c3191f.f35113n);
        a.f fVar = this.f35084f;
        if (fVar.isConnected() || fVar.isConnecting()) {
            return;
        }
        try {
            int iA = c3191f.f35106g.a(c3191f.f35104e, fVar);
            if (iA != 0) {
                C3125b c3125b = new C3125b(iA, null);
                String name = fVar.getClass().getName();
                String string = c3125b.toString();
                StringBuilder sb2 = new StringBuilder(name.length() + 35 + string.length());
                sb2.append("The service for ");
                sb2.append(name);
                sb2.append(" is not available: ");
                sb2.append(string);
                Log.w("GoogleApiManager", sb2.toString());
                n(c3125b, null);
                return;
            }
            C3196h0 c3196h0 = new C3196h0(c3191f, fVar, this.f35085g);
            if (fVar.q()) {
                B0 b10 = this.f35090l;
                C3247p.h(b10);
                f fVar2 = b10.f34919j;
                if (fVar2 != null) {
                    fVar2.disconnect();
                }
                Integer numValueOf = Integer.valueOf(System.identityHashCode(b10));
                C3236e c3236e = b10.f34918i;
                c3236e.f35560h = numValueOf;
                Handler handler = b10.f34915f;
                Looper looper = handler.getLooper();
                b10.f34919j = (f) b10.f34916g.b(b10.f34914e, looper, c3236e, c3236e.f35559g, b10, b10);
                b10.f34920k = c3196h0;
                Set set = b10.f34917h;
                if (set == null || set.isEmpty()) {
                    handler.post(new RunnableC3231z0(b10));
                } else {
                    b10.f34919j.c();
                }
            }
            try {
                fVar.j(c3196h0);
            } catch (SecurityException e10) {
                n(new C3125b(10), e10);
            }
        } catch (IllegalStateException e11) {
            n(new C3125b(10), e11);
        }
    }
}
