package p231o9;

import androidx.fragment.app.ComponentCallbacksC1470g;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f;
import androidx.fragment.app.q;
import androidx.fragment.app.t;
import com.onesignal.common.threading.N;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApplicationService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lo9/f;", "Landroidx/fragment/app/t$k;", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class f extends t.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f33982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N f33983b;

    public f(t tVar, N n10) {
        this.f33982a = tVar;
        this.f33983b = n10;
    }

    @Override // androidx.fragment.app.t.k
    public final void a(@NotNull t fm, @NotNull ComponentCallbacksC1470g fragmentDetached) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(fragmentDetached, "fragmentDetached");
        if (fragmentDetached instanceof DialogInterfaceOnCancelListenerC1469f) {
            q qVar = this.f33982a.f15165p;
            qVar.getClass();
            Intrinsics.checkNotNullParameter(this, "cb");
            synchronized (qVar.f15121b) {
                try {
                    int size = qVar.f15121b.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (qVar.f15121b.get(i10).f15122a == this) {
                            qVar.f15121b.remove(i10);
                            break;
                        }
                    }
                    Unit unit = Unit.f31176a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f33983b.b();
        }
    }
}
