package f5;

/* loaded from: classes.dex */
public final class o extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public p f8876S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f8877T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ p f8878U;

    /* renamed from: V, reason: collision with root package name */
    public int f8879V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, I4.f fVar) {
        super(fVar);
        this.f8878U = pVar;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f8877T = obj;
        this.f8879V |= Integer.MIN_VALUE;
        return this.f8878U.emit(null, this);
    }
}
