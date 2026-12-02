package j$.util.stream;

import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class A extends AbstractC1277l0 {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10902s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f10903t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A(AbstractC1231c abstractC1231c, int i6, Object obj, int i7) {
        super(abstractC1231c, i6);
        this.f10902s = i7;
        this.f10903t = obj;
    }

    @Override // j$.util.stream.AbstractC1231c
    public final D2 X(int i6, D2 d22) {
        switch (this.f10902s) {
            case 0:
                return new C1335x(this, d22, 2);
            case 1:
                return new C1242e0(this, d22, 1);
            case 2:
                return new C1242e0(this, d22, 2);
            case 3:
                return new C1257h0(this, d22);
            case 4:
                return new C1242e0(this, d22, 5);
            case 5:
                return new C1311s0(this, d22, 2);
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C1301q(this, d22, 4);
            default:
                return new C1304q2(this, d22);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(AbstractC1282m0 abstractC1282m0, IntConsumer intConsumer) {
        super(abstractC1282m0, 0);
        this.f10902s = 1;
        this.f10903t = intConsumer;
    }
}
