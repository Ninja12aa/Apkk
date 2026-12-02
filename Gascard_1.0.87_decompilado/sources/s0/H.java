package s0;

import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class H extends AbstractC1903c {

    /* renamed from: Q, reason: collision with root package name */
    public boolean f12619Q;

    /* renamed from: X, reason: collision with root package name */
    public F f12620X;

    /* renamed from: Y, reason: collision with root package name */
    public /* synthetic */ Object f12621Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ J f12622Z;

    /* renamed from: a0, reason: collision with root package name */
    public int f12623a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(J j, AbstractC1903c abstractC1903c) {
        super(abstractC1903c);
        this.f12622Z = j;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        this.f12621Y = obj;
        this.f12623a0 |= Integer.MIN_VALUE;
        return this.f12622Z.a(null, this);
    }
}
