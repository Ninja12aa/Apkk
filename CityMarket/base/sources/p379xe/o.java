package p379xe;

import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.EmptyCoroutineContext;
import p316te.C0;
import p363we.InterfaceC3325e;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface o<T> extends InterfaceC3325e<T> {
    static /* synthetic */ InterfaceC3325e a(o oVar, C0 c10, int i10, BufferOverflow bufferOverflow, int i11) {
        CoroutineContext coroutineContext = c10;
        if ((i11 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f31215a;
        }
        if ((i11 & 2) != 0) {
            i10 = -3;
        }
        if ((i11 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return oVar.b(coroutineContext, i10, bufferOverflow);
    }

    @NotNull
    InterfaceC3325e<T> b(@NotNull CoroutineContext coroutineContext, int i10, @NotNull BufferOverflow bufferOverflow);
}
