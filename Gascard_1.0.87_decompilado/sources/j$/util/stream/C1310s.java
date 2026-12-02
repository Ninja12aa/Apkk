package j$.util.stream;

import java.util.function.DoubleBinaryOperator;

/* renamed from: j$.util.stream.s, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1310s implements DoubleBinaryOperator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11261a;

    @Override // java.util.function.DoubleBinaryOperator
    public final double applyAsDouble(double d6, double d7) {
        switch (this.f11261a) {
            case 0:
                return Math.min(d6, d7);
            default:
                return Math.max(d6, d7);
        }
    }
}
