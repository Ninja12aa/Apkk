package S5;

import x5.AbstractC1903c;

/* loaded from: classes.dex */
public final class j extends AbstractC1903c {

    /* renamed from: Q, reason: collision with root package name */
    public /* synthetic */ Object f4106Q;

    /* renamed from: X, reason: collision with root package name */
    public int f4107X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ io.sentry.internal.debugmeta.b f4108Y;

    /* renamed from: Z, reason: collision with root package name */
    public io.sentry.internal.debugmeta.b f4109Z;

    /* renamed from: a0, reason: collision with root package name */
    public e f4110a0;

    /* renamed from: b0, reason: collision with root package name */
    public T5.k f4111b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(io.sentry.internal.debugmeta.b bVar, v5.e eVar) {
        super(eVar);
        this.f4108Y = bVar;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        this.f4106Q = obj;
        this.f4107X |= Integer.MIN_VALUE;
        return this.f4108Y.k(null, this);
    }
}
