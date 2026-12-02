package S5;

import o5.C1523l;
import x5.AbstractC1903c;

/* loaded from: classes.dex */
public final class n extends AbstractC1903c {

    /* renamed from: Q, reason: collision with root package name */
    public C1523l f4125Q;

    /* renamed from: X, reason: collision with root package name */
    public /* synthetic */ Object f4126X;

    /* renamed from: Y, reason: collision with root package name */
    public int f4127Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ C1523l f4128Z;

    /* renamed from: a0, reason: collision with root package name */
    public Object f4129a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(C1523l c1523l, v5.e eVar) {
        super(eVar);
        this.f4128Z = c1523l;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        this.f4126X = obj;
        this.f4127Y |= Integer.MIN_VALUE;
        return this.f4128Z.c(null, this);
    }
}
