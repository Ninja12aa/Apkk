package C0;

/* loaded from: classes.dex */
public final class x0 extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public Object f748S;

    /* renamed from: T, reason: collision with root package name */
    public k5.d f749T;

    /* renamed from: U, reason: collision with root package name */
    public /* synthetic */ Object f750U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ A0 f751V;

    /* renamed from: W, reason: collision with root package name */
    public int f752W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(A0 a02, K4.c cVar) {
        super(cVar);
        this.f751V = a02;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f750U = obj;
        this.f752W |= Integer.MIN_VALUE;
        return this.f751V.b(null, this);
    }
}
