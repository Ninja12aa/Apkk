package p363we;

import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p316te.C3289l;
import p379xe.b;
import p379xe.d;

/* JADX INFO: compiled from: SharedFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0000\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J'\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u000e2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0002\u0010\u000fR\u0012\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/flow/SharedFlowSlot;", "Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "Lkotlinx/coroutines/flow/SharedFlowImpl;", "<init>", "()V", "index", "", "cont", "Lkotlin/coroutines/Continuation;", "", "allocateLocked", "", "flow", "freeLocked", "", "(Lkotlinx/coroutines/flow/SharedFlowImpl;)[Lkotlin/coroutines/Continuation;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class N extends d<K<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f36970a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public C3289l f36971b;

    @Override // p379xe.d
    public final boolean a(b bVar) {
        K k10 = (K) bVar;
        if (this.f36970a >= 0) {
            return false;
        }
        long j10 = k10.f36953i;
        if (j10 < k10.f36954j) {
            k10.f36954j = j10;
        }
        this.f36970a = j10;
        return true;
    }

    @Override // p379xe.d
    public final p045cd.b[] b(b bVar) {
        long j10 = this.f36970a;
        this.f36970a = -1L;
        this.f36971b = null;
        return ((K) bVar).v(j10);
    }
}
