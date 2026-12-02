package j$.util.stream;

import java.util.function.DoubleConsumer;

/* renamed from: j$.util.stream.z, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1345z extends G {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f11340s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f11341t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1345z(AbstractC1231c abstractC1231c, int i6, Object obj, int i7) {
        super(abstractC1231c, i6);
        this.f11340s = i7;
        this.f11341t = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1345z(H h6, DoubleConsumer doubleConsumer) {
        super(h6, 0);
        this.f11340s = 3;
        this.f11341t = doubleConsumer;
    }

    @Override // j$.util.stream.AbstractC1231c
    public final D2 X(int i6, D2 d22) {
        switch (this.f11340s) {
            case 0:
                return new C1335x(this, d22, 1);
            case 1:
                return new C(this, d22);
            case 2:
                return new C1335x(this, d22, 4);
            case 3:
                return new C1335x(this, d22, 5);
            case 4:
                return new C1242e0(this, d22, 4);
            case 5:
                return new C1311s0(this, d22, 3);
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C1301q(this, d22, 6);
            default:
                return new C1304q2(this, d22);
        }
    }
}
