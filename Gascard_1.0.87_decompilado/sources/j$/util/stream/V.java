package j$.util.stream;

import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class V extends Y implements B2 {

    /* renamed from: b, reason: collision with root package name */
    public final IntConsumer f11055b;

    public V(IntConsumer intConsumer, boolean z3) {
        super(z3);
        this.f11055b = intConsumer;
    }

    @Override // j$.util.stream.D2, java.util.function.IntConsumer
    public final void accept(int i6) {
        this.f11055b.accept(i6);
    }
}
