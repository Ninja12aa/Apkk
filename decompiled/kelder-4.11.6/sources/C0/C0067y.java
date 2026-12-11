package C0;

/* renamed from: C0.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0067y extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public T f753S;

    /* renamed from: T, reason: collision with root package name */
    public k5.d f754T;

    /* renamed from: U, reason: collision with root package name */
    public /* synthetic */ Object f755U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ T f756V;

    /* renamed from: W, reason: collision with root package name */
    public int f757W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0067y(T t3, K4.c cVar) {
        super(cVar);
        this.f756V = t3;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f755U = obj;
        this.f757W |= Integer.MIN_VALUE;
        return T.b(this.f756V, this);
    }
}
