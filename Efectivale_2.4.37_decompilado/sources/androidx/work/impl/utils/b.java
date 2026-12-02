package androidx.work.impl.utils;

import android.os.Build;
import android.text.TextUtils;
import androidx.work.Operation;
import androidx.work.d;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.k;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import androidx.work.o;
import androidx.work.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b implements Runnable {

    /* renamed from: f, reason: collision with root package name */
    private static final String f5238f = androidx.work.i.f("EnqueueRunnable");

    /* renamed from: b, reason: collision with root package name */
    private final k0.e f5239b;

    /* renamed from: e, reason: collision with root package name */
    private final k0.b f5240e = new k0.b();

    public b(k0.e eVar) {
        this.f5239b = eVar;
    }

    private static boolean b(k0.e eVar) {
        boolean c7 = c(eVar.g(), eVar.f(), (String[]) k0.e.l(eVar).toArray(new String[0]), eVar.d(), eVar.b());
        eVar.k();
        return c7;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean c(k0.g gVar, List list, String[] strArr, String str, androidx.work.e eVar) {
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        Iterator it;
        boolean z10;
        boolean z11;
        String[] strArr2 = strArr;
        long currentTimeMillis = System.currentTimeMillis();
        WorkDatabase q6 = gVar.q();
        boolean z12 = true;
        if (strArr2 != null && strArr2.length > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            z7 = true;
            z8 = false;
            z9 = false;
            for (String str2 : strArr2) {
                androidx.work.impl.model.k n6 = q6.B().n(str2);
                if (n6 == null) {
                    androidx.work.i.c().b(f5238f, String.format("Prerequisite %s doesn't exist; not enqueuing", str2), new Throwable[0]);
                    return false;
                }
                o oVar = n6.f5171b;
                if (oVar == o.SUCCEEDED) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z7 &= z11;
                if (oVar == o.FAILED) {
                    z9 = true;
                } else if (oVar == o.CANCELLED) {
                    z8 = true;
                }
            }
        } else {
            z7 = true;
            z8 = false;
            z9 = false;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        if (!isEmpty && !z6) {
            List<k.b> d6 = q6.B().d(str);
            if (!d6.isEmpty()) {
                if (eVar != androidx.work.e.APPEND && eVar != androidx.work.e.APPEND_OR_REPLACE) {
                    if (eVar == androidx.work.e.KEEP) {
                        Iterator it2 = d6.iterator();
                        while (it2.hasNext()) {
                            o oVar2 = ((k.b) it2.next()).f5189b;
                            if (oVar2 == o.ENQUEUED || oVar2 == o.RUNNING) {
                                return false;
                            }
                        }
                    }
                    a.c(str, gVar, false).run();
                    WorkSpecDao B = q6.B();
                    Iterator it3 = d6.iterator();
                    while (it3.hasNext()) {
                        B.a(((k.b) it3.next()).f5188a);
                    }
                    it = list.iterator();
                    while (it.hasNext()) {
                        q qVar = (q) it.next();
                        androidx.work.impl.model.k c7 = qVar.c();
                        if (z6 && !z7) {
                            if (z9) {
                                c7.f5171b = o.FAILED;
                            } else if (z8) {
                                c7.f5171b = o.CANCELLED;
                            } else {
                                c7.f5171b = o.BLOCKED;
                            }
                        } else if (!c7.d()) {
                            c7.f5183n = currentTimeMillis;
                        } else {
                            c7.f5183n = 0L;
                        }
                        if (Build.VERSION.SDK_INT <= 25) {
                            g(c7);
                        }
                        if (c7.f5171b == o.ENQUEUED) {
                            z12 = true;
                        }
                        q6.B().g(c7);
                        if (z6) {
                            int length = strArr2.length;
                            int i6 = 0;
                            while (i6 < length) {
                                q6.t().a(new androidx.work.impl.model.a(qVar.a(), strArr2[i6]));
                                i6++;
                                strArr2 = strArr2;
                                it = it;
                            }
                        }
                        String[] strArr3 = strArr2;
                        Iterator it4 = it;
                        Iterator it5 = qVar.b().iterator();
                        while (it5.hasNext()) {
                            q6.C().a(new androidx.work.impl.model.m((String) it5.next(), qVar.a()));
                        }
                        if (!isEmpty) {
                            q6.z().a(new androidx.work.impl.model.g(str, qVar.a()));
                        }
                        strArr2 = strArr3;
                        it = it4;
                    }
                    return z12;
                }
                DependencyDao t6 = q6.t();
                List arrayList = new ArrayList();
                for (k.b bVar : d6) {
                    if (!t6.d(bVar.f5188a)) {
                        o oVar3 = bVar.f5189b;
                        if (oVar3 == o.SUCCEEDED) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean z13 = z10 & z7;
                        if (oVar3 == o.FAILED) {
                            z9 = true;
                        } else if (oVar3 == o.CANCELLED) {
                            z8 = true;
                        }
                        arrayList.add(bVar.f5188a);
                        z7 = z13;
                    }
                }
                if (eVar == androidx.work.e.APPEND_OR_REPLACE && (z8 || z9)) {
                    WorkSpecDao B2 = q6.B();
                    Iterator it6 = B2.d(str).iterator();
                    while (it6.hasNext()) {
                        B2.a(((k.b) it6.next()).f5188a);
                    }
                    arrayList = Collections.EMPTY_LIST;
                    z8 = false;
                    z9 = false;
                }
                strArr2 = (String[]) arrayList.toArray(strArr2);
                if (strArr2.length > 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
        }
        z12 = false;
        it = list.iterator();
        while (it.hasNext()) {
        }
        return z12;
    }

    private static boolean e(k0.e eVar) {
        List<k0.e> e6 = eVar.e();
        boolean z6 = false;
        if (e6 != null) {
            boolean z7 = false;
            for (k0.e eVar2 : e6) {
                if (!eVar2.j()) {
                    z7 |= e(eVar2);
                } else {
                    androidx.work.i.c().h(f5238f, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", eVar2.c())), new Throwable[0]);
                }
            }
            z6 = z7;
        }
        return b(eVar) | z6;
    }

    private static void g(androidx.work.impl.model.k kVar) {
        androidx.work.b bVar = kVar.f5179j;
        String str = kVar.f5172c;
        if (!str.equals(ConstraintTrackingWorker.class.getName())) {
            if (bVar.f() || bVar.i()) {
                d.a aVar = new d.a();
                aVar.c(kVar.f5174e).h("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
                kVar.f5172c = ConstraintTrackingWorker.class.getName();
                kVar.f5174e = aVar.a();
            }
        }
    }

    public boolean a() {
        WorkDatabase q6 = this.f5239b.g().q();
        q6.c();
        try {
            boolean e6 = e(this.f5239b);
            q6.r();
            return e6;
        } finally {
            q6.g();
        }
    }

    public Operation d() {
        return this.f5240e;
    }

    public void f() {
        k0.g g6 = this.f5239b.g();
        k0.d.b(g6.k(), g6.q(), g6.p());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!this.f5239b.h()) {
                if (a()) {
                    e.a(this.f5239b.g().j(), RescheduleReceiver.class, true);
                    f();
                }
                this.f5240e.a(Operation.f4931a);
                return;
            }
            throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.f5239b));
        } catch (Throwable th) {
            this.f5240e.a(new Operation.b.a(th));
        }
    }
}
