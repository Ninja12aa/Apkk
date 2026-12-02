package S5;

import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends AbstractC1903c {

    /* renamed from: Q, reason: collision with root package name */
    public R5.r f4084Q;

    /* renamed from: X, reason: collision with root package name */
    public /* synthetic */ Object f4085X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ c f4086Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f4087Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, AbstractC1903c abstractC1903c) {
        super(abstractC1903c);
        this.f4086Y = cVar;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        this.f4085X = obj;
        this.f4087Z |= Integer.MIN_VALUE;
        return this.f4086Y.a(null, this);
    }
}
