package j$.util.stream;

import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class W extends Y implements C2 {

    /* renamed from: b, reason: collision with root package name */
    public final LongConsumer f11060b;

    public W(LongConsumer longConsumer, boolean z3) {
        super(z3);
        this.f11060b = longConsumer;
    }

    @Override // j$.util.stream.D2, java.util.function.LongConsumer
    public final void accept(long j) {
        this.f11060b.accept(j);
    }
}
