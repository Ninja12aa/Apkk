package j$.util.stream;

import java.util.function.BinaryOperator;
import java.util.function.LongFunction;

/* loaded from: classes2.dex */
public final class k2 extends l2 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f12693k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k2(u3 u3Var, j$.util.i1 i1Var, LongFunction longFunction, BinaryOperator binaryOperator, int i6) {
        super(u3Var, i1Var, longFunction, binaryOperator);
        this.f12693k = i6;
    }

    @Override // j$.util.stream.l2, j$.util.stream.d
    public final d c(j$.util.i1 i1Var) {
        switch (this.f12693k) {
            case 0:
                return new l2(this, i1Var);
            case 1:
                return new l2(this, i1Var);
            case 2:
                return new l2(this, i1Var);
            default:
                return new l2(this, i1Var);
        }
    }

    @Override // j$.util.stream.l2, j$.util.stream.d
    public final /* bridge */ /* synthetic */ Object a() {
        switch (this.f12693k) {
            case 0:
                return a();
            case 1:
                return a();
            case 2:
                return a();
            default:
                return a();
        }
    }
}
