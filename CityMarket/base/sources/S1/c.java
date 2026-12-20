package S1;

import V1.r;
import androidx.work.l;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConstraintController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LS1/c;", "T", "LR1/a;", "LT1/g;", "tracker", "<init>", "(LT1/g;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class c<T> implements R1.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final T1.g<T> f6735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ArrayList f6736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ArrayList f6737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public T f6738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public R1.e f6739e;

    public c(@NotNull T1.g<T> tracker) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.f6735a = tracker;
        this.f6736b = new ArrayList();
        this.f6737c = new ArrayList();
    }

    @Override // R1.a
    public final void a(T t10) {
        this.f6738d = t10;
        e(this.f6739e, t10);
    }

    public abstract boolean b(@NotNull r rVar);

    public abstract boolean c(T t10);

    public final void d(@NotNull Iterable<r> workSpecs) {
        Intrinsics.checkNotNullParameter(workSpecs, "workSpecs");
        this.f6736b.clear();
        this.f6737c.clear();
        ArrayList arrayList = this.f6736b;
        for (r rVar : workSpecs) {
            if (b(rVar)) {
                arrayList.add(rVar);
            }
        }
        ArrayList arrayList2 = this.f6736b;
        ArrayList arrayList3 = this.f6737c;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((r) it.next()).f8449a);
        }
        if (this.f6736b.isEmpty()) {
            this.f6735a.b(this);
        } else {
            T1.g<T> gVar = this.f6735a;
            gVar.getClass();
            Intrinsics.checkNotNullParameter(this, "listener");
            synchronized (gVar.f7930c) {
                try {
                    if (gVar.f7931d.add(this)) {
                        if (gVar.f7931d.size() == 1) {
                            gVar.f7932e = gVar.a();
                            l.e().a(T1.h.f7933a, gVar.getClass().getSimpleName() + ": initial state = " + gVar.f7932e);
                            gVar.d();
                        }
                        a(gVar.f7932e);
                    }
                    Unit unit = Unit.f31176a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        e(this.f6739e, this.f6738d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(R1.e eVar, Object obj) {
        ArrayList workSpecs = this.f6736b;
        if (workSpecs.isEmpty() || eVar == null) {
            return;
        }
        if (obj == 0 || c(obj)) {
            Intrinsics.checkNotNullParameter(workSpecs, "workSpecs");
            synchronized (eVar.f6465c) {
                R1.c cVar = eVar.f6463a;
                if (cVar != null) {
                    cVar.d(workSpecs);
                    Unit unit = Unit.f31176a;
                }
            }
            return;
        }
        Intrinsics.checkNotNullParameter(workSpecs, "workSpecs");
        synchronized (eVar.f6465c) {
            try {
                ArrayList<r> arrayList = new ArrayList();
                for (T t10 : workSpecs) {
                    if (eVar.a(((r) t10).f8449a)) {
                        arrayList.add(t10);
                    }
                }
                for (r rVar : arrayList) {
                    l.e().a(R1.f.f6466a, "Constraints met for " + rVar);
                }
                R1.c cVar2 = eVar.f6463a;
                if (cVar2 != null) {
                    cVar2.e(arrayList);
                    Unit unit2 = Unit.f31176a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
