package j$.util.stream;

import java.util.function.LongConsumer;
import java.util.function.LongPredicate;

/* loaded from: classes2.dex */
public final class o1 extends q1 implements j5 {
    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        l((Long) obj);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.com.android.tools.r8.a.h(this, longConsumer);
    }

    @Override // j$.util.stream.j5
    public final /* synthetic */ void l(Long l6) {
        u3.I(this, l6);
    }

    @Override // j$.util.stream.q1, j$.util.stream.k5, java.util.function.LongConsumer
    public final void accept(long j6) {
        if (this.f12770a) {
            return;
        }
        LongPredicate longPredicate = null;
        longPredicate.test(j6);
        throw null;
    }
}
