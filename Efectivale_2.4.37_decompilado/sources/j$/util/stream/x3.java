package j$.util.stream;

import java.util.function.BinaryOperator;
import java.util.function.DoubleBinaryOperator;
import java.util.function.IntBinaryOperator;
import java.util.function.LongBinaryOperator;

/* loaded from: classes2.dex */
public final class x3 extends u3 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f12877h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f12878i;

    public /* synthetic */ x3(a7 a7Var, Object obj, int i6) {
        this.f12877h = i6;
        this.f12878i = obj;
    }

    @Override // j$.util.stream.u3
    public final p4 D0() {
        switch (this.f12877h) {
            case 0:
                return new o4((LongBinaryOperator) this.f12878i);
            case 1:
                return new a4((DoubleBinaryOperator) this.f12878i);
            case 2:
                return new f4((BinaryOperator) this.f12878i);
            default:
                return new l4((IntBinaryOperator) this.f12878i);
        }
    }
}
