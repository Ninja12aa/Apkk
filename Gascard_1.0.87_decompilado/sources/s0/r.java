package s0;

import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r extends AbstractC1903c {

    /* renamed from: Q, reason: collision with root package name */
    public X5.c f12720Q;

    /* renamed from: X, reason: collision with root package name */
    public /* synthetic */ Object f12721X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ D f12722Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f12723Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(D d6, AbstractC1903c abstractC1903c) {
        super(abstractC1903c);
        this.f12722Y = d6;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        this.f12721X = obj;
        this.f12723Z |= Integer.MIN_VALUE;
        return D.a(this.f12722Y, this);
    }
}
