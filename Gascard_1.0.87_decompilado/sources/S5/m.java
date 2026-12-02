package S5;

import o5.C1523l;
import x5.AbstractC1903c;

/* loaded from: classes.dex */
public final class m extends AbstractC1903c {

    /* renamed from: Q, reason: collision with root package name */
    public /* synthetic */ Object f4121Q;

    /* renamed from: X, reason: collision with root package name */
    public int f4122X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ io.sentry.internal.debugmeta.b f4123Y;

    /* renamed from: Z, reason: collision with root package name */
    public C1523l f4124Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(io.sentry.internal.debugmeta.b bVar, v5.e eVar) {
        super(eVar);
        this.f4123Y = bVar;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        this.f4121Q = obj;
        this.f4122X |= Integer.MIN_VALUE;
        return this.f4123Y.k(null, this);
    }
}
