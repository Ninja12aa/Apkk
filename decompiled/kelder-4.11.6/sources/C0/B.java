package C0;

/* loaded from: classes.dex */
public final class B extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public T f490S;

    /* renamed from: T, reason: collision with root package name */
    public k5.d f491T;

    /* renamed from: U, reason: collision with root package name */
    public /* synthetic */ Object f492U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ T f493V;

    /* renamed from: W, reason: collision with root package name */
    public int f494W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(T t3, K4.c cVar) {
        super(cVar);
        this.f493V = t3;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f492U = obj;
        this.f494W |= Integer.MIN_VALUE;
        return T.d(this.f493V, this);
    }
}
