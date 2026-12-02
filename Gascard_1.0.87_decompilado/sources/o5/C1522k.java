package o5;

import x5.AbstractC1903c;

/* renamed from: o5.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1522k extends AbstractC1903c {

    /* renamed from: Q, reason: collision with root package name */
    public /* synthetic */ Object f12264Q;

    /* renamed from: X, reason: collision with root package name */
    public int f12265X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ C1523l f12266Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1522k(C1523l c1523l, v5.e eVar) {
        super(eVar);
        this.f12266Y = c1523l;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        this.f12264Q = obj;
        this.f12265X |= Integer.MIN_VALUE;
        return this.f12266Y.c(null, this);
    }
}
