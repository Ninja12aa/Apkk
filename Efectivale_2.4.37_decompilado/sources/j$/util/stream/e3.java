package j$.util.stream;

import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class e3 extends g3 implements j$.util.z0 {
    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.c.b(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.c.i(this, consumer);
    }
}
