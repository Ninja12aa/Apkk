package C0;

/* renamed from: C0.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0039a0 extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public C0041b0 f604S;

    /* renamed from: T, reason: collision with root package name */
    public Object f605T;

    /* renamed from: U, reason: collision with root package name */
    public Object f606U;

    /* renamed from: V, reason: collision with root package name */
    public C0045d0 f607V;

    /* renamed from: W, reason: collision with root package name */
    public /* synthetic */ Object f608W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ C0041b0 f609X;

    /* renamed from: Y, reason: collision with root package name */
    public int f610Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0039a0(C0041b0 c0041b0, K4.c cVar) {
        super(cVar);
        this.f609X = c0041b0;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f608W = obj;
        this.f610Y |= Integer.MIN_VALUE;
        return this.f609X.b(null, this);
    }
}
