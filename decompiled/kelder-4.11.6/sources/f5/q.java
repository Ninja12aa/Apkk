package f5;

/* loaded from: classes.dex */
public final class q extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public r f8883S;

    /* renamed from: T, reason: collision with root package name */
    public Object f8884T;

    /* renamed from: U, reason: collision with root package name */
    public /* synthetic */ Object f8885U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ r f8886V;

    /* renamed from: W, reason: collision with root package name */
    public int f8887W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, I4.f fVar) {
        super(fVar);
        this.f8886V = rVar;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f8885U = obj;
        this.f8887W |= Integer.MIN_VALUE;
        return this.f8886V.emit(null, this);
    }
}
