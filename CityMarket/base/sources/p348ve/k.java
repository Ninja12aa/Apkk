package p348ve;

import kotlinx.coroutines.channels.BufferOverflow;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k {
    public static c a(int i10, BufferOverflow bufferOverflow, Function1 function1, int i11) {
        c rVar;
        if ((i11 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        if (i10 != -2) {
            if (i10 == -1) {
                if (bufferOverflow == BufferOverflow.SUSPEND) {
                    return new r(1, BufferOverflow.DROP_OLDEST, function1);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            }
            if (i10 != 0) {
                if (i10 != Integer.MAX_VALUE) {
                    return bufferOverflow == BufferOverflow.SUSPEND ? new c(i10, function1) : new r(i10, bufferOverflow, function1);
                }
                return new c(Integer.MAX_VALUE, function1);
            }
            rVar = bufferOverflow == BufferOverflow.SUSPEND ? new c(0, function1) : new r(1, bufferOverflow, function1);
        } else if (bufferOverflow == BufferOverflow.SUSPEND) {
            h.f36760j3.getClass();
            rVar = new c(h.a.f36762b, function1);
        } else {
            rVar = new r(1, bufferOverflow, function1);
        }
        return rVar;
    }
}
