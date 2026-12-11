package f5;

/* loaded from: classes.dex */
public final class t extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public p f8896S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f8897T;

    /* renamed from: U, reason: collision with root package name */
    public int f8898U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ p f8899V;

    /* renamed from: W, reason: collision with root package name */
    public Object f8900W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(p pVar, I4.f fVar) {
        super(fVar);
        this.f8899V = pVar;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f8897T = obj;
        this.f8898U |= Integer.MIN_VALUE;
        return this.f8899V.emit(null, this);
    }
}
