package R1;

import S1.h;
import T1.g;
import T1.m;
import V1.r;
import androidx.work.l;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkConstraintsTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\f¨\u0006\r"}, d2 = {"LR1/e;", "LR1/d;", "", "LR1/c;", "callback", "", "LS1/c;", "constraintControllers", "<init>", "(LR1/c;[LS1/c;)V", "LT1/m;", "trackers", "(LT1/m;LR1/c;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final c f6463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final S1.c<?>[] f6464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f6465c;

    public e(@Nullable c cVar, @NotNull S1.c<?>[] constraintControllers) {
        Intrinsics.checkNotNullParameter(constraintControllers, "constraintControllers");
        this.f6463a = cVar;
        this.f6464b = constraintControllers;
        this.f6465c = new Object();
    }

    public e(@NotNull m trackers, @Nullable c cVar) {
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        S1.a aVar = new S1.a(trackers.f7939a);
        S1.b bVar = new S1.b(trackers.f7940b);
        h hVar = new h(trackers.f7942d);
        g<b> gVar = trackers.f7941c;
        this(cVar, (S1.c<?>[]) new S1.c[]{aVar, bVar, hVar, new S1.d(gVar), new S1.g(gVar), new S1.f(gVar), new S1.e(gVar)});
    }

    public final boolean a(@NotNull String workSpecId) {
        S1.c<?> cVar;
        boolean z10;
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        synchronized (this.f6465c) {
            try {
                S1.c<?>[] cVarArr = this.f6464b;
                int length = cVarArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        cVar = null;
                        break;
                    }
                    cVar = cVarArr[i10];
                    cVar.getClass();
                    Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
                    Object obj = cVar.f6738d;
                    if (obj != null && cVar.c(obj) && cVar.f6737c.contains(workSpecId)) {
                        break;
                    }
                    i10++;
                }
                if (cVar != null) {
                    l.e().a(f.f6466a, "Work " + workSpecId + " constrained by " + cVar.getClass().getSimpleName());
                }
                z10 = cVar == null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public final void b(@NotNull Iterable<r> workSpecs) {
        Intrinsics.checkNotNullParameter(workSpecs, "workSpecs");
        synchronized (this.f6465c) {
            try {
                for (S1.c<?> cVar : this.f6464b) {
                    if (cVar.f6739e != null) {
                        cVar.f6739e = null;
                        cVar.e(null, cVar.f6738d);
                    }
                }
                for (S1.c<?> cVar2 : this.f6464b) {
                    cVar2.d(workSpecs);
                }
                for (S1.c<?> cVar3 : this.f6464b) {
                    if (cVar3.f6739e != this) {
                        cVar3.f6739e = this;
                        cVar3.e(this, cVar3.f6738d);
                    }
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.f6465c) {
            try {
                for (S1.c<?> cVar : this.f6464b) {
                    ArrayList arrayList = cVar.f6736b;
                    if (!arrayList.isEmpty()) {
                        arrayList.clear();
                        cVar.f6735a.b(cVar);
                    }
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
