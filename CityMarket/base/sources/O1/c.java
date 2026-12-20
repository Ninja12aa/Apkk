package O1;

import N1.C;
import N1.C0916d;
import N1.InterfaceC0917e;
import N1.s;
import N1.v;
import R1.d;
import R1.e;
import T1.m;
import V1.k;
import V1.r;
import V1.u;
import W1.n;
import W1.p;
import W1.q;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.WorkInfo$State;
import androidx.work.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GreedyScheduler.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements s, R1.c, InterfaceC0917e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f5428j = l.g("GreedyScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f5430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f5431c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f5433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5434f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f5437i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f5432d = new HashSet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v f5436h = new v();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f5435g = new Object();

    public c(@NonNull Context context, @NonNull C c10, @NonNull d dVar) {
        this.f5429a = context;
        this.f5430b = c10;
        this.f5431c = dVar;
    }

    public c(@NonNull Context context, @NonNull androidx.work.b bVar, @NonNull m mVar, @NonNull C c10) {
        this.f5429a = context;
        this.f5430b = c10;
        this.f5431c = new e(mVar, this);
        this.f5433e = new b(this, bVar.f16048e);
    }

    @Override // N1.s
    public final boolean a() {
        return false;
    }

    @Override // N1.InterfaceC0917e
    public final void b(@NonNull k kVar, boolean z10) {
        this.f5436h.b(kVar);
        synchronized (this.f5435g) {
            try {
                for (r rVar : this.f5432d) {
                    if (u.a(rVar).equals(kVar)) {
                        l.e().a(f5428j, "Stopping tracking for " + kVar);
                        this.f5432d.remove(rVar);
                        ((e) this.f5431c).b(this.f5432d);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // N1.s
    public final void c(@NonNull String str) {
        Runnable runnable;
        Boolean bool = this.f5437i;
        C c10 = this.f5430b;
        if (bool == null) {
            this.f5437i = Boolean.valueOf(n.a(this.f5429a, c10.f4882b));
        }
        boolean zBooleanValue = this.f5437i.booleanValue();
        String str2 = f5428j;
        if (!zBooleanValue) {
            l.e().f(str2, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.f5434f) {
            c10.f4886f.a(this);
            this.f5434f = true;
        }
        l.e().a(str2, "Cancelling work ID " + str);
        b bVar = this.f5433e;
        if (bVar != null && (runnable = (Runnable) bVar.f5427c.remove(str)) != null) {
            ((C0916d) bVar.f5426b).f4926a.removeCallbacks(runnable);
        }
        Iterator<N1.u> it = this.f5436h.c(str).iterator();
        while (it.hasNext()) {
            c10.f4884d.a(new q(c10, it.next(), false));
        }
    }

    @Override // R1.c
    public final void d(@NonNull ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            k kVarA = u.a((r) it.next());
            l.e().a(f5428j, "Constraints not met: Cancelling work ID " + kVarA);
            N1.u uVarB = this.f5436h.b(kVarA);
            if (uVarB != null) {
                C c10 = this.f5430b;
                c10.f4884d.a(new q(c10, uVarB, false));
            }
        }
    }

    @Override // R1.c
    public final void e(@NonNull List<r> list) {
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            k kVarA = u.a((r) it.next());
            v vVar = this.f5436h;
            if (!vVar.a(kVarA)) {
                l.e().a(f5428j, "Constraints met: Scheduling work ID " + kVarA);
                N1.u uVarD = vVar.d(kVarA);
                C c10 = this.f5430b;
                c10.f4884d.a(new p(c10, uVarD, null));
            }
        }
    }

    @Override // N1.s
    public final void f(@NonNull r... rVarArr) {
        if (this.f5437i == null) {
            this.f5437i = Boolean.valueOf(n.a(this.f5429a, this.f5430b.f4882b));
        }
        if (!this.f5437i.booleanValue()) {
            l.e().f(f5428j, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.f5434f) {
            this.f5430b.f4886f.a(this);
            this.f5434f = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (r spec : rVarArr) {
            if (!this.f5436h.a(u.a(spec))) {
                long jA = spec.a();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (spec.f8450b == WorkInfo$State.ENQUEUED) {
                    if (jCurrentTimeMillis < jA) {
                        b bVar = this.f5433e;
                        if (bVar != null) {
                            HashMap map = bVar.f5427c;
                            Runnable runnable = (Runnable) map.remove(spec.f8449a);
                            androidx.work.p pVar = bVar.f5426b;
                            if (runnable != null) {
                                ((C0916d) pVar).f4926a.removeCallbacks(runnable);
                            }
                            a aVar = new a(bVar, spec);
                            map.put(spec.f8449a, aVar);
                            ((C0916d) pVar).f4926a.postDelayed(aVar, spec.a() - System.currentTimeMillis());
                        }
                    } else if (spec.b()) {
                        androidx.work.c cVar = spec.f8458j;
                        if (cVar.f16063c) {
                            l.e().a(f5428j, "Ignoring " + spec + ". Requires device idle.");
                        } else if (cVar.f16068h.isEmpty()) {
                            hashSet.add(spec);
                            hashSet2.add(spec.f8449a);
                        } else {
                            l.e().a(f5428j, "Ignoring " + spec + ". Requires ContentUri triggers.");
                        }
                    } else if (!this.f5436h.a(u.a(spec))) {
                        l.e().a(f5428j, "Starting work for " + spec.f8449a);
                        C c10 = this.f5430b;
                        v vVar = this.f5436h;
                        vVar.getClass();
                        Intrinsics.checkNotNullParameter(spec, "spec");
                        c10.f4884d.a(new p(c10, vVar.d(u.a(spec)), null));
                    }
                }
            }
        }
        synchronized (this.f5435g) {
            try {
                if (!hashSet.isEmpty()) {
                    l.e().a(f5428j, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    this.f5432d.addAll(hashSet);
                    ((e) this.f5431c).b(this.f5432d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
