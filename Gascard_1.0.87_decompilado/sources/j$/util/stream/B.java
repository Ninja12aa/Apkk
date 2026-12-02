package j$.util.stream;

import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class B extends AbstractC1336x0 {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10906s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f10907t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B(AbstractC1231c abstractC1231c, int i6, Object obj, int i7) {
        super(abstractC1231c, i6);
        this.f10906s = i7;
        this.f10907t = obj;
    }

    @Override // j$.util.stream.AbstractC1231c
    public final D2 X(int i6, D2 d22) {
        switch (this.f10906s) {
            case 0:
                return new C1335x(this, d22, 3);
            case 1:
                return new C1242e0(this, d22, 3);
            case 2:
                return new C1311s0(this, d22, 1);
            case 3:
                return new C1321u0(this, d22);
            case 4:
                return new C1311s0(this, d22, 4);
            case 5:
                return new C1311s0(this, d22, 5);
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C1304q2(this, d22);
            default:
                return new C1301q(this, d22, 5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(AbstractC1341y0 abstractC1341y0, LongConsumer longConsumer) {
        super(abstractC1341y0, 0);
        this.f10906s = 5;
        this.f10907t = longConsumer;
    }
}
