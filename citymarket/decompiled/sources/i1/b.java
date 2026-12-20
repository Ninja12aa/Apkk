package i1;

import android.os.Build;
import android.text.TextUtils;
import androidx.work.e;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import androidx.work.o;
import androidx.work.u;
import androidx.work.w;
import h1.p;
import h1.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class b implements Runnable {

    /* renamed from: c, reason: collision with root package name */
    private static final String f28888c = androidx.work.l.f("EnqueueRunnable");

    /* renamed from: a, reason: collision with root package name */
    private final a1.g f28889a;

    /* renamed from: b, reason: collision with root package name */
    private final a1.c f28890b = new a1.c();

    public b(a1.g gVar) {
        this.f28889a = gVar;
    }

    private static boolean b(a1.g gVar) {
        boolean c10 = c(gVar.g(), gVar.f(), (String[]) a1.g.l(gVar).toArray(new String[0]), gVar.d(), gVar.b());
        gVar.k();
        return c10;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d6 A[LOOP:5: B:85:0x01d0->B:87:0x01d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ff A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean c(a1.j jVar, List list, String[] strArr, String str, androidx.work.f fVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        Iterator it;
        long j10;
        int i10;
        Iterator it2;
        boolean z14;
        h1.b bVar;
        a1.j jVar2 = jVar;
        String[] strArr2 = strArr;
        long currentTimeMillis = System.currentTimeMillis();
        WorkDatabase q10 = jVar.q();
        boolean z15 = strArr2 != null && strArr2.length > 0;
        if (z15) {
            z10 = true;
            z11 = false;
            z12 = false;
            for (String str2 : strArr2) {
                h1.p m10 = q10.B().m(str2);
                if (m10 == null) {
                    androidx.work.l.c().b(f28888c, String.format("Prerequisite %s doesn't exist; not enqueuing", str2), new Throwable[0]);
                    return false;
                }
                u uVar = m10.f28360b;
                z10 &= uVar == u.SUCCEEDED;
                if (uVar == u.FAILED) {
                    z12 = true;
                } else if (uVar == u.CANCELLED) {
                    z11 = true;
                }
            }
        } else {
            z10 = true;
            z11 = false;
            z12 = false;
        }
        boolean z16 = !TextUtils.isEmpty(str);
        if (z16 && !z15) {
            List<p.b> c10 = q10.B().c(str);
            if (!c10.isEmpty()) {
                if (fVar != androidx.work.f.APPEND && fVar != androidx.work.f.APPEND_OR_REPLACE) {
                    if (fVar == androidx.work.f.KEEP) {
                        Iterator it3 = c10.iterator();
                        while (it3.hasNext()) {
                            u uVar2 = ((p.b) it3.next()).f28378b;
                            if (uVar2 == u.ENQUEUED || uVar2 == u.RUNNING) {
                                return false;
                            }
                        }
                    }
                    a.c(str, jVar2, false).run();
                    h1.q B = q10.B();
                    Iterator it4 = c10.iterator();
                    while (it4.hasNext()) {
                        B.delete(((p.b) it4.next()).f28377a);
                    }
                    z13 = true;
                    it = list.iterator();
                    while (it.hasNext()) {
                        w wVar = (w) it.next();
                        h1.p d10 = wVar.d();
                        if (z15 && !z10) {
                            d10.f28360b = z12 ? u.FAILED : z11 ? u.CANCELLED : u.BLOCKED;
                        } else if (d10.d()) {
                            j10 = currentTimeMillis;
                            d10.f28372n = 0L;
                            i10 = Build.VERSION.SDK_INT;
                            if ((i10 >= 23 && i10 <= 25) || (i10 <= 22 && h(jVar2, "androidx.work.impl.background.gcm.GcmScheduler"))) {
                                g(d10);
                            }
                            if (d10.f28360b == u.ENQUEUED) {
                                z13 = true;
                            }
                            q10.B().h(d10);
                            if (z15) {
                                for (String str3 : strArr2) {
                                    q10.t().d(new h1.a(wVar.b(), str3));
                                }
                            }
                            it2 = wVar.c().iterator();
                            while (it2.hasNext()) {
                                q10.C().b(new s((String) it2.next(), wVar.b()));
                            }
                            if (z16) {
                                q10.z().a(new h1.j(str, wVar.b()));
                            }
                            jVar2 = jVar;
                            currentTimeMillis = j10;
                        } else {
                            d10.f28372n = currentTimeMillis;
                        }
                        j10 = currentTimeMillis;
                        i10 = Build.VERSION.SDK_INT;
                        if (i10 >= 23) {
                            g(d10);
                            if (d10.f28360b == u.ENQUEUED) {
                            }
                            q10.B().h(d10);
                            if (z15) {
                            }
                            it2 = wVar.c().iterator();
                            while (it2.hasNext()) {
                            }
                            if (z16) {
                            }
                            jVar2 = jVar;
                            currentTimeMillis = j10;
                        }
                        g(d10);
                        if (d10.f28360b == u.ENQUEUED) {
                        }
                        q10.B().h(d10);
                        if (z15) {
                        }
                        it2 = wVar.c().iterator();
                        while (it2.hasNext()) {
                        }
                        if (z16) {
                        }
                        jVar2 = jVar;
                        currentTimeMillis = j10;
                    }
                    return z13;
                }
                h1.b t10 = q10.t();
                List arrayList = new ArrayList();
                for (p.b bVar2 : c10) {
                    if (t10.c(bVar2.f28377a)) {
                        bVar = t10;
                    } else {
                        u uVar3 = bVar2.f28378b;
                        bVar = t10;
                        boolean z17 = (uVar3 == u.SUCCEEDED) & z10;
                        if (uVar3 == u.FAILED) {
                            z12 = true;
                        } else if (uVar3 == u.CANCELLED) {
                            z11 = true;
                        }
                        arrayList.add(bVar2.f28377a);
                        z10 = z17;
                    }
                    t10 = bVar;
                }
                if (fVar == androidx.work.f.APPEND_OR_REPLACE && (z11 || z12)) {
                    h1.q B2 = q10.B();
                    Iterator it5 = B2.c(str).iterator();
                    while (it5.hasNext()) {
                        B2.delete(((p.b) it5.next()).f28377a);
                    }
                    arrayList = Collections.emptyList();
                    z14 = false;
                    z11 = false;
                } else {
                    z14 = z12;
                }
                strArr2 = (String[]) arrayList.toArray(strArr2);
                z15 = strArr2.length > 0;
                z12 = z14;
            }
        }
        z13 = false;
        it = list.iterator();
        while (it.hasNext()) {
        }
        return z13;
    }

    private static boolean e(a1.g gVar) {
        List<a1.g> e10 = gVar.e();
        boolean z10 = false;
        if (e10 != null) {
            boolean z11 = false;
            for (a1.g gVar2 : e10) {
                if (gVar2.j()) {
                    androidx.work.l.c().h(f28888c, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", gVar2.c())), new Throwable[0]);
                } else {
                    z11 |= e(gVar2);
                }
            }
            z10 = z11;
        }
        return b(gVar) | z10;
    }

    private static void g(h1.p pVar) {
        androidx.work.c cVar = pVar.f28368j;
        String str = pVar.f28361c;
        if (str.equals(ConstraintTrackingWorker.class.getName())) {
            return;
        }
        if (cVar.f() || cVar.i()) {
            e.a aVar = new e.a();
            aVar.c(pVar.f28363e).h("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
            pVar.f28361c = ConstraintTrackingWorker.class.getName();
            pVar.f28363e = aVar.a();
        }
    }

    private static boolean h(a1.j jVar, String str) {
        try {
            Class<?> cls = Class.forName(str);
            Iterator it = jVar.p().iterator();
            while (it.hasNext()) {
                if (cls.isAssignableFrom(((a1.e) it.next()).getClass())) {
                    return true;
                }
            }
        } catch (ClassNotFoundException unused) {
        }
        return false;
    }

    public boolean a() {
        WorkDatabase q10 = this.f28889a.g().q();
        q10.c();
        try {
            boolean e10 = e(this.f28889a);
            q10.r();
            return e10;
        } finally {
            q10.g();
        }
    }

    public androidx.work.o d() {
        return this.f28890b;
    }

    public void f() {
        a1.j g10 = this.f28889a.g();
        a1.f.b(g10.k(), g10.q(), g10.p());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f28889a.h()) {
                throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.f28889a));
            }
            if (a()) {
                g.a(this.f28889a.g().j(), RescheduleReceiver.class, true);
                f();
            }
            this.f28890b.a(androidx.work.o.f5194a);
        } catch (Throwable th) {
            this.f28890b.a(new o.b.a(th));
        }
    }
}
