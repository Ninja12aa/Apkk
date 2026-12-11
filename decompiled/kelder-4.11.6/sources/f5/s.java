package f5;

/* loaded from: classes.dex */
public final class s extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public /* synthetic */ Object f8892S;

    /* renamed from: T, reason: collision with root package name */
    public int f8893T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ l f8894U;

    /* renamed from: V, reason: collision with root package name */
    public p f8895V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(l lVar, I4.f fVar) {
        super(fVar);
        this.f8894U = lVar;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f8892S = obj;
        this.f8893T |= Integer.MIN_VALUE;
        return this.f8894U.collect(null, this);
    }
}
