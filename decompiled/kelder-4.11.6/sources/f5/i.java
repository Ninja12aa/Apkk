package f5;

/* loaded from: classes.dex */
public final class i extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public /* synthetic */ Object f8852S;

    /* renamed from: T, reason: collision with root package name */
    public int f8853T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ j f8854U;

    /* renamed from: V, reason: collision with root package name */
    public Object f8855V;

    /* renamed from: W, reason: collision with root package name */
    public f f8856W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, I4.f fVar) {
        super(fVar);
        this.f8854U = jVar;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f8852S = obj;
        this.f8853T |= Integer.MIN_VALUE;
        return this.f8854U.collect(null, this);
    }
}
