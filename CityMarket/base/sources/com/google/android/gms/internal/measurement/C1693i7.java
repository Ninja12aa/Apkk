package com.google.android.gms.internal.measurement;

import S5.C1178s3;
import S5.RunnableC1116j5;
import android.os.Bundle;
import android.os.SystemClock;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1693i7 extends S5.G1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile C1574b7 f18066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile C1574b7 f18067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C1574b7 f18068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f18069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public B5 f18070g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f18071h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile C1574b7 f18072i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C1574b7 f18073j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f18074k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f18075l;

    public C1693i7(C1178s3 c1178s3) {
        super(c1178s3);
        this.f18075l = new Object();
        this.f18069f = new ConcurrentHashMap();
    }

    @Override // S5.G1
    public final boolean j() {
        return false;
    }

    public final void k(String str, C1574b7 c1574b7, boolean z10) {
        C1574b7 c1574b8;
        C1574b7 c1574b9 = this.f18066c == null ? this.f18067d : this.f18066c;
        if (c1574b7.f17902b == null) {
            c1574b8 = new C1574b7(c1574b7.f17901a, str != null ? p(str) : null, c1574b7.f17903c, c1574b7.f17905e, c1574b7.f17906f, c1574b7.f17907g);
        } else {
            c1574b8 = c1574b7;
        }
        this.f18067d = this.f18066c;
        this.f18066c = c1574b8;
        C1178s3 c1178s3 = this.f7124a;
        c1178s3.f7585k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        v10.q(new RunnableC1608d7(this, c1574b8, c1574b9, jElapsedRealtime, z10));
    }

    public final void l(C1574b7 c1574b7, boolean z10, long j10) {
        C1178s3 c1178s3 = this.f7124a;
        S5.E0 e10 = c1178s3.f7588n;
        C1178s3.j(e10);
        c1178s3.f7585k.getClass();
        e10.j(SystemClock.elapsedRealtime());
        boolean z11 = c1574b7 != null && c1574b7.f17904d;
        C1743l7 c1743l7 = c1178s3.f7582h;
        C1178s3.l(c1743l7);
        if (!c1743l7.f18138f.h(j10, z11, z10) || c1574b7 == null) {
            return;
        }
        c1574b7.f17904d = false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r12v0 ??, still in use, count: 1, list:
          (r12v0 ?? I:java.lang.Object) from 0x0037: INVOKE (r1v0 ?? I:java.util.concurrent.ConcurrentHashMap), (r0v1 ?? I:java.lang.Object), (r12v0 ?? I:java.lang.Object) VIRTUAL call: java.util.concurrent.ConcurrentHashMap.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public final com.google.android.gms.internal.measurement.C1574b7 m(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r12v0 ??, still in use, count: 1, list:
          (r12v0 ?? I:java.lang.Object) from 0x0037: INVOKE (r1v0 ?? I:java.util.concurrent.ConcurrentHashMap), (r0v1 ?? I:java.lang.Object), (r12v0 ?? I:java.lang.Object) VIRTUAL call: java.util.concurrent.ConcurrentHashMap.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r14v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public final C1574b7 n(boolean z10) {
        h();
        g();
        if (!z10) {
            return this.f18068e;
        }
        C1574b7 c1574b7 = this.f18068e;
        return c1574b7 != null ? c1574b7 : this.f18073j;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    public final void o(C1574b7 c1574b7, C1574b7 c1574b8, long j10, boolean z10, Bundle bundle) {
        boolean z11;
        p370x5.b bVar;
        long j11;
        g();
        boolean z12 = false;
        if (c1574b8 != null) {
            if (c1574b8.f17903c == c1574b7.f17903c && Objects.equals(c1574b8.f17902b, c1574b7.f17902b) && Objects.equals(c1574b8.f17901a, c1574b7.f17901a)) {
                z11 = false;
            } else {
                z11 = true;
            }
        } else {
            z11 = true;
        }
        if (z10 && this.f18068e != null) {
            z12 = true;
        }
        C1178s3 c1178s3 = this.f7124a;
        if (z11) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            S5.z6.i0(c1574b7, bundle2, true);
            if (c1574b8 != null) {
                String str = c1574b8.f17901a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = c1574b8.f17902b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", c1574b8.f17903c);
            }
            if (z12) {
                C1743l7 c1743l7 = c1178s3.f7582h;
                C1178s3.l(c1743l7);
                C1557a7 c1557a7 = c1743l7.f18138f;
                long j12 = j10 - c1557a7.f17877c;
                c1557a7.f17877c = j10;
                if (j12 > 0) {
                    S5.z6 z6Var = c1178s3.f7583i;
                    C1178s3.k(z6Var);
                    z6Var.V(bundle2, j12);
                }
            }
            if (!c1178s3.f7578d.u()) {
                bundle2.putLong("_mst", 1L);
            }
            boolean z13 = c1574b7.f17905e;
            String str3 = true != z13 ? "auto" : "app";
            p370x5.b bVar2 = c1178s3.f7585k;
            bVar2.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z13) {
                bVar = bVar2;
                long j13 = c1574b7.f17906f;
                if (j13 != 0) {
                    jCurrentTimeMillis = j13;
                }
            } else {
                bVar = bVar2;
            }
            bVar.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (z13) {
                long j14 = c1574b7.f17907g;
                if (j14 != 0) {
                    j11 = j14;
                }
                S5.R4 r10 = c1178s3.f7587m;
                C1178s3.l(r10);
                r10.s(str3, "_vs", bundle2, jCurrentTimeMillis, j11);
            }
            j11 = jElapsedRealtime;
            S5.R4 r11 = c1178s3.f7587m;
            C1178s3.l(r11);
            r11.s(str3, "_vs", bundle2, jCurrentTimeMillis, j11);
        }
        if (z12) {
            l(this.f18068e, true, j10);
        }
        this.f18068e = c1574b7;
        if (c1574b7.f17905e) {
            this.f18073j = c1574b7;
        }
        S5.H5 h5Q = c1178s3.q();
        h5Q.g();
        h5Q.h();
        h5Q.v(new RunnableC1116j5(h5Q, c1574b7));
    }

    public final String p(String str) {
        String[] strArrSplit = str.split("\\.");
        int length = strArrSplit.length;
        String str2 = length > 0 ? strArrSplit[length - 1] : "";
        int length2 = str2.length();
        C1178s3 c1178s3 = this.f7124a;
        c1178s3.f7578d.getClass();
        if (length2 <= 500) {
            return str2;
        }
        c1178s3.f7578d.getClass();
        return str2.substring(0, 500);
    }

    public final void q(B5 b10, Bundle bundle) {
        Bundle bundle2;
        if (!this.f7124a.f7578d.u() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f18069f.put(Integer.valueOf(b10.f17294a), new C1574b7(bundle2.getString(Constants.NAME), bundle2.getString("referrer_name"), bundle2.getLong("id"), false, 0L, 0L));
    }
}
