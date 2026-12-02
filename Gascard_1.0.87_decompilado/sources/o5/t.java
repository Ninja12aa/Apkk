package o5;

import x5.AbstractC1903c;

/* loaded from: classes.dex */
public final class t extends AbstractC1903c {

    /* renamed from: Q, reason: collision with root package name */
    public /* synthetic */ Object f12299Q;

    /* renamed from: X, reason: collision with root package name */
    public int f12300X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ u f12301Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, v5.e eVar) {
        super(eVar);
        this.f12301Y = uVar;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        this.f12299Q = obj;
        this.f12300X |= Integer.MIN_VALUE;
        return this.f12301Y.c(null, this);
    }
}
