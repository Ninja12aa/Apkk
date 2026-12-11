package C0;

/* loaded from: classes.dex */
public final class l0 extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public Object f665S;

    /* renamed from: T, reason: collision with root package name */
    public Object f666T;

    /* renamed from: U, reason: collision with root package name */
    public Object f667U;

    /* renamed from: V, reason: collision with root package name */
    public /* synthetic */ Object f668V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ n0 f669W;

    /* renamed from: X, reason: collision with root package name */
    public int f670X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(n0 n0Var, K4.c cVar) {
        super(cVar);
        this.f669W = n0Var;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f668V = obj;
        this.f670X |= Integer.MIN_VALUE;
        return this.f669W.b(null, this);
    }
}
