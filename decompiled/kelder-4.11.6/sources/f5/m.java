package f5;

/* loaded from: classes.dex */
public final class m extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public /* synthetic */ Object f8868S;

    /* renamed from: T, reason: collision with root package name */
    public int f8869T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ l f8870U;

    /* renamed from: V, reason: collision with root package name */
    public l f8871V;

    /* renamed from: W, reason: collision with root package name */
    public f f8872W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(l lVar, I4.f fVar) {
        super(fVar);
        this.f8870U = lVar;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f8868S = obj;
        this.f8869T |= Integer.MIN_VALUE;
        return this.f8870U.collect(null, this);
    }
}
