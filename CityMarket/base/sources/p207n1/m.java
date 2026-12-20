package p207n1;

import N3.c;
import android.app.Activity;
import androidx.appcompat.widget.Toolbar;
import androidx.room.RoomDatabase;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p240p2.b;
import p320u2.a;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f33505b;

    public /* synthetic */ m(Object obj, int i10) {
        this.f33504a = i10;
        this.f33505b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l.d dVarC;
        boolean z10;
        int i10 = 1;
        switch (this.f33504a) {
            case 0:
                n this$0 = (n) this.f33505b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                l lVar = this$0.f33507b;
                n.a observer = this$0.f33510e;
                if (observer == null) {
                    Intrinsics.l("observer");
                    throw null;
                }
                lVar.getClass();
                Intrinsics.checkNotNullParameter(observer, "observer");
                synchronized (lVar.f33490k) {
                    dVarC = lVar.f33490k.c(observer);
                }
                if (dVarC != null) {
                    l.b bVar = lVar.f33489j;
                    int[] iArr = dVarC.f33500b;
                    int[] tableIds = Arrays.copyOf(iArr, iArr.length);
                    bVar.getClass();
                    Intrinsics.checkNotNullParameter(tableIds, "tableIds");
                    synchronized (bVar) {
                        try {
                            z10 = false;
                            for (int i11 : tableIds) {
                                long[] jArr = bVar.f33494a;
                                long j10 = jArr[i11];
                                jArr[i11] = j10 - 1;
                                if (j10 == 1) {
                                    bVar.f33497d = true;
                                    z10 = true;
                                }
                            }
                            Unit unit = Unit.f31176a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (z10) {
                        RoomDatabase roomDatabase = lVar.f33480a;
                        if (roomDatabase.l()) {
                            lVar.e(roomDatabase.h().c0());
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                b bVar2 = (b) this.f33505b;
                Activity value = bVar2.f34385d;
                if (value != null) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    bVar2.f34383b.set(value);
                    Iterator it = bVar2.f34384c.iterator();
                    while (it.hasNext()) {
                        ((Function1) it.next()).invoke(value);
                    }
                    return;
                }
                return;
            case 2:
                ((Toolbar) this.f33505b).m();
                return;
            case 3:
                ((a) this.f33505b).f36506a.a(new c(i10));
                return;
            default:
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = p376xb.a.f37401f;
                p376xb.a this$1 = (p376xb.a) this.f33505b;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                this$1.a("deadline");
                return;
        }
    }
}
