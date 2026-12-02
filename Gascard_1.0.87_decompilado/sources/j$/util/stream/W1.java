package j$.util.stream;

import java.util.function.DoubleBinaryOperator;

/* loaded from: classes2.dex */
public final class W1 extends N1 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ DoubleBinaryOperator f11061h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ double f11062i;

    @Override // j$.util.stream.N1
    public final InterfaceC1264i2 L() {
        return new R1(this.f11062i, this.f11061h);
    }

    public W1(EnumC1329v3 enumC1329v3, DoubleBinaryOperator doubleBinaryOperator, double d6) {
        this.f11061h = doubleBinaryOperator;
        this.f11062i = d6;
    }
}
