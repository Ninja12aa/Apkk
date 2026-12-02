package S5;

import x5.AbstractC1903c;

/* loaded from: classes.dex */
public final class h extends AbstractC1903c {

    /* renamed from: Q, reason: collision with root package name */
    public /* synthetic */ Object f4099Q;

    /* renamed from: X, reason: collision with root package name */
    public int f4100X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ i f4101Y;

    /* renamed from: Z, reason: collision with root package name */
    public Object f4102Z;

    /* renamed from: a0, reason: collision with root package name */
    public e f4103a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, v5.e eVar) {
        super(eVar);
        this.f4101Y = iVar;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        this.f4099Q = obj;
        this.f4100X |= Integer.MIN_VALUE;
        return this.f4101Y.k(null, this);
    }
}
