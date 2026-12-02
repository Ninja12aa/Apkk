package j$.util.stream;

import java.util.function.Consumer;

/* renamed from: j$.util.stream.y, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1340y extends AbstractC1323u2 {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f11334s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f11335t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1340y(AbstractC1231c abstractC1231c, int i6, Object obj, int i7) {
        super(abstractC1231c, i6);
        this.f11334s = i7;
        this.f11335t = obj;
    }

    @Override // j$.util.stream.AbstractC1231c
    public final D2 X(int i6, D2 d22) {
        switch (this.f11334s) {
            case 0:
                return new C1335x(this, d22, 0);
            case 1:
                return new C1242e0(this, d22, 0);
            case 2:
                return new C1311s0(this, d22, 0);
            case 3:
                return new C1301q(this, d22, 1);
            default:
                return new C1301q(this, d22, 2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1340y(AbstractC1328v2 abstractC1328v2, Consumer consumer) {
        super(abstractC1328v2, 0);
        this.f11334s = 3;
        this.f11335t = consumer;
    }
}
