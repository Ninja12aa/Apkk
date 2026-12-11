package C0;

/* loaded from: classes.dex */
public final class E extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public T f505S;

    /* renamed from: T, reason: collision with root package name */
    public B0 f506T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f507U;

    /* renamed from: V, reason: collision with root package name */
    public /* synthetic */ Object f508V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ T f509W;

    /* renamed from: X, reason: collision with root package name */
    public int f510X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(T t3, I4.f fVar) {
        super(fVar);
        this.f509W = t3;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f508V = obj;
        this.f510X |= Integer.MIN_VALUE;
        return T.e(this.f509W, false, this);
    }
}
