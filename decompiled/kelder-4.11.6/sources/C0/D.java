package C0;

/* loaded from: classes.dex */
public final class D extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public T f499S;

    /* renamed from: T, reason: collision with root package name */
    public int f500T;

    /* renamed from: U, reason: collision with root package name */
    public /* synthetic */ Object f501U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ T f502V;

    /* renamed from: W, reason: collision with root package name */
    public int f503W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(T t3, K4.c cVar) {
        super(cVar);
        this.f502V = t3;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f501U = obj;
        this.f503W |= Integer.MIN_VALUE;
        return this.f502V.h(this);
    }
}
