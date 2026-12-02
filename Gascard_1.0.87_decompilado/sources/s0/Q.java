package s0;

import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Q extends AbstractC1903c {

    /* renamed from: Q, reason: collision with root package name */
    public X5.a f12644Q;

    /* renamed from: X, reason: collision with root package name */
    public /* synthetic */ Object f12645X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ O3.y f12646Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f12647Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(O3.y yVar, AbstractC1903c abstractC1903c) {
        super(abstractC1903c);
        this.f12646Y = yVar;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        this.f12645X = obj;
        this.f12647Z |= Integer.MIN_VALUE;
        return this.f12646Y.G(this);
    }
}
