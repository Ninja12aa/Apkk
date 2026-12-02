package kotlinx.atomicfu;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
final class TraceImpl extends TraceBase {
    private final TraceFormat format;
    private final AtomicInteger index;
    private final int mask;
    private final int size;
    private final Object[] trace;

    public TraceImpl(int i, TraceFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        this.format = format;
        if (i < 1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int highestOneBit = Integer.highestOneBit((i << 1) - 1);
        this.size = highestOneBit;
        this.mask = highestOneBit - 1;
        this.trace = new Object[highestOneBit];
        this.index = new AtomicInteger(0);
    }

    @Override // kotlinx.atomicfu.TraceBase
    public void append(Object event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.trace[this.index.getAndIncrement() & this.mask] = event;
    }

    @Override // kotlinx.atomicfu.TraceBase
    public void append(Object event1, Object event2) {
        Intrinsics.checkNotNullParameter(event1, "event1");
        Intrinsics.checkNotNullParameter(event2, "event2");
        int andAdd = this.index.getAndAdd(2);
        Object[] objArr = this.trace;
        int i = this.mask;
        objArr[andAdd & i] = event1;
        objArr[(andAdd + 1) & i] = event2;
    }

    @Override // kotlinx.atomicfu.TraceBase
    public void append(Object event1, Object event2, Object event3) {
        Intrinsics.checkNotNullParameter(event1, "event1");
        Intrinsics.checkNotNullParameter(event2, "event2");
        Intrinsics.checkNotNullParameter(event3, "event3");
        int andAdd = this.index.getAndAdd(3);
        Object[] objArr = this.trace;
        int i = this.mask;
        objArr[andAdd & i] = event1;
        objArr[(andAdd + 1) & i] = event2;
        objArr[(andAdd + 2) & i] = event3;
    }

    @Override // kotlinx.atomicfu.TraceBase
    public void append(Object event1, Object event2, Object event3, Object event4) {
        Intrinsics.checkNotNullParameter(event1, "event1");
        Intrinsics.checkNotNullParameter(event2, "event2");
        Intrinsics.checkNotNullParameter(event3, "event3");
        Intrinsics.checkNotNullParameter(event4, "event4");
        int andAdd = this.index.getAndAdd(4);
        Object[] objArr = this.trace;
        int i = this.mask;
        objArr[andAdd & i] = event1;
        objArr[(andAdd + 1) & i] = event2;
        objArr[(andAdd + 2) & i] = event3;
        objArr[(andAdd + 3) & i] = event4;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.index.get();
        int i2 = this.mask & i;
        int i3 = this.size;
        int i4 = 0;
        int i5 = i > i3 ? i - i3 : 0;
        int i6 = i2;
        do {
            Object obj = this.trace[i6];
            if (obj != null) {
                int i7 = i4 + 1;
                if (i4 > 0) {
                    sb.append('\n');
                }
                sb.append(this.format.format(i5, obj));
                i5++;
                i4 = i7;
            }
            i6 = (i6 + 1) & this.mask;
        } while (i6 != i2);
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
