package o5;

import x5.AbstractC1903c;

/* renamed from: o5.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1526o extends AbstractC1903c {

    /* renamed from: Q, reason: collision with root package name */
    public /* synthetic */ Object f12279Q;

    /* renamed from: X, reason: collision with root package name */
    public int f12280X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ S5.l f12281Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1526o(S5.l lVar, v5.e eVar) {
        super(eVar);
        this.f12281Y = lVar;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        this.f12279Q = obj;
        this.f12280X |= Integer.MIN_VALUE;
        return this.f12281Y.c(null, this);
    }
}
