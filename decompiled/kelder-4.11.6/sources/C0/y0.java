package C0;

/* loaded from: classes.dex */
public final class y0 extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public k5.d f758S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f759T;

    /* renamed from: U, reason: collision with root package name */
    public /* synthetic */ Object f760U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ A0 f761V;

    /* renamed from: W, reason: collision with root package name */
    public int f762W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(A0 a02, K4.c cVar) {
        super(cVar);
        this.f761V = a02;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f760U = obj;
        this.f762W |= Integer.MIN_VALUE;
        return this.f761V.e(null, this);
    }
}
