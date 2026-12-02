package j$.util.stream;

import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class d3 extends g3 implements j$.util.w0 {
    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.c.a(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.c.h(this, consumer);
    }
}
