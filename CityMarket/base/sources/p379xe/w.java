package p379xe;

import kotlinx.coroutines.channels.BufferOverflow;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p363we.K;
import p363we.M;
import p363we.U;
import p395ye.C;

/* JADX INFO: compiled from: AbstractSharedFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lkotlinx/coroutines/flow/internal/SubscriptionCountStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lkotlinx/coroutines/flow/SharedFlowImpl;", "initialValue", "<init>", "(I)V", "value", "getValue", "()Ljava/lang/Integer;", "increment", "", "delta", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class w extends K<Integer> implements U<Integer> {
    public w(int i10) {
        super(1, Integer.MAX_VALUE, BufferOverflow.DROP_OLDEST);
        f(Integer.valueOf(i10));
    }

    public final void w(int i10) {
        synchronized (this) {
            Object[] objArr = this.f36952h;
            Intrinsics.c(objArr);
            long jP = (this.f36953i + ((long) ((int) ((p() + ((long) this.f36955k)) - this.f36953i)))) - 1;
            C c10 = M.f36969a;
            f(Integer.valueOf(((Number) objArr[((int) jP) & (objArr.length - 1)]).intValue() + i10));
        }
    }
}
