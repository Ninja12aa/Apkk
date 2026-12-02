package s0;

import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class I extends AbstractC1903c {

    /* renamed from: Q, reason: collision with root package name */
    public Object f12624Q;

    /* renamed from: X, reason: collision with root package name */
    public Object f12625X;

    /* renamed from: Y, reason: collision with root package name */
    public L f12626Y;

    /* renamed from: Z, reason: collision with root package name */
    public /* synthetic */ Object f12627Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ J f12628a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f12629b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(J j, AbstractC1903c abstractC1903c) {
        super(abstractC1903c);
        this.f12628a0 = j;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        this.f12627Z = obj;
        this.f12629b0 |= Integer.MIN_VALUE;
        return this.f12628a0.b(null, this);
    }
}
