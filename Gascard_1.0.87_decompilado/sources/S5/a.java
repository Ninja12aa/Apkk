package S5;

import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends AbstractC1903c {

    /* renamed from: Q, reason: collision with root package name */
    public T5.k f4080Q;

    /* renamed from: X, reason: collision with root package name */
    public /* synthetic */ Object f4081X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ A.j f4082Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f4083Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(A.j jVar, v5.e eVar) {
        super(eVar);
        this.f4082Y = jVar;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        this.f4081X = obj;
        this.f4083Z |= Integer.MIN_VALUE;
        return this.f4082Y.k(null, this);
    }
}
