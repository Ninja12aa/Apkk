package S5;

import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends AbstractC1903c {

    /* renamed from: Q, reason: collision with root package name */
    public l f4112Q;

    /* renamed from: X, reason: collision with root package name */
    public Object f4113X;

    /* renamed from: Y, reason: collision with root package name */
    public /* synthetic */ Object f4114Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ l f4115Z;

    /* renamed from: a0, reason: collision with root package name */
    public int f4116a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, v5.e eVar) {
        super(eVar);
        this.f4115Z = lVar;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        this.f4114Y = obj;
        this.f4116a0 |= Integer.MIN_VALUE;
        return this.f4115Z.c(null, this);
    }
}
