package j$.util.stream;

import java.util.function.BinaryOperator;

/* renamed from: j$.util.stream.b1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1228b1 implements BinaryOperator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11113a;

    public /* synthetic */ C1228b1(int i6) {
        this.f11113a = i6;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f11113a) {
            case 0:
                return new Y0((Q0) obj, (Q0) obj2);
            case 1:
                return new Y0((S0) obj, (S0) obj2);
            case 2:
                return new Y0((U0) obj, (U0) obj2);
            default:
                return new Y0((W0) obj, (W0) obj2);
        }
    }
}
