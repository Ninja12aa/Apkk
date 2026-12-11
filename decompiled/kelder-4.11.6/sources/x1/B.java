package x1;

/* loaded from: classes.dex */
public final class B extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public R4.l f12401S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f12402T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ D f12403U;

    /* renamed from: V, reason: collision with root package name */
    public int f12404V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(D d4, K4.c cVar) {
        super(cVar);
        this.f12403U = d4;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f12402T = obj;
        this.f12404V |= Integer.MIN_VALUE;
        return this.f12403U.b(null, null, 0, null, this);
    }
}
