package f5;

/* loaded from: classes.dex */
public final class k extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public /* synthetic */ Object f8859S;

    /* renamed from: T, reason: collision with root package name */
    public int f8860T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ l f8861U;

    /* renamed from: V, reason: collision with root package name */
    public l f8862V;

    /* renamed from: W, reason: collision with root package name */
    public f f8863W;

    /* renamed from: X, reason: collision with root package name */
    public g5.i f8864X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, I4.f fVar) {
        super(fVar);
        this.f8861U = lVar;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f8859S = obj;
        this.f8860T |= Integer.MIN_VALUE;
        return this.f8861U.collect(null, this);
    }
}
