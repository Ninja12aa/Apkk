package j$.util.stream;

import java.util.function.DoubleBinaryOperator;

/* loaded from: classes2.dex */
public final class d4 extends u3 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ DoubleBinaryOperator f12600h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ double f12601i;

    @Override // j$.util.stream.u3
    public final p4 D0() {
        return new y3(this.f12601i, this.f12600h);
    }

    public d4(a7 a7Var, DoubleBinaryOperator doubleBinaryOperator, double d6) {
        this.f12600h = doubleBinaryOperator;
        this.f12601i = d6;
    }
}
