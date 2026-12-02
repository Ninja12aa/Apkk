package o5;

import x5.AbstractC1903c;

/* loaded from: classes.dex */
public final class r extends AbstractC1903c {

    /* renamed from: Q, reason: collision with root package name */
    public /* synthetic */ Object f12293Q;

    /* renamed from: X, reason: collision with root package name */
    public int f12294X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ C1523l f12295Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C1523l c1523l, v5.e eVar) {
        super(eVar);
        this.f12295Y = c1523l;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        this.f12293Q = obj;
        this.f12294X |= Integer.MIN_VALUE;
        return this.f12295Y.c(null, this);
    }
}
