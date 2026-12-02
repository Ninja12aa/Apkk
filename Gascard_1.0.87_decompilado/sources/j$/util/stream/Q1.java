package j$.util.stream;

import java.util.function.BinaryOperator;
import java.util.function.DoubleBinaryOperator;
import java.util.function.IntBinaryOperator;
import java.util.function.LongBinaryOperator;

/* loaded from: classes2.dex */
public final class Q1 extends N1 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f11023h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f11024i;

    public /* synthetic */ Q1(EnumC1329v3 enumC1329v3, Object obj, int i6) {
        this.f11023h = i6;
        this.f11024i = obj;
    }

    @Override // j$.util.stream.N1
    public final InterfaceC1264i2 L() {
        switch (this.f11023h) {
            case 0:
                return new C1259h2((LongBinaryOperator) this.f11024i);
            case 1:
                return new T1((DoubleBinaryOperator) this.f11024i);
            case 2:
                return new Y1((BinaryOperator) this.f11024i);
            default:
                return new C1244e2((IntBinaryOperator) this.f11024i);
        }
    }
}
