package j$.util.stream;

import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class U extends Y implements A2 {

    /* renamed from: b, reason: collision with root package name */
    public final DoubleConsumer f11052b;

    public U(DoubleConsumer doubleConsumer, boolean z3) {
        super(z3);
        this.f11052b = doubleConsumer;
    }

    @Override // j$.util.stream.D2, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        this.f11052b.accept(d6);
    }
}
