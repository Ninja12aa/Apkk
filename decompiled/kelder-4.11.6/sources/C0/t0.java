package C0;

/* loaded from: classes.dex */
public final class t0 extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public C0058o f727S;

    /* renamed from: T, reason: collision with root package name */
    public k5.a f728T;

    /* renamed from: U, reason: collision with root package name */
    public /* synthetic */ Object f729U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ C0058o f730V;

    /* renamed from: W, reason: collision with root package name */
    public int f731W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(C0058o c0058o, K4.c cVar) {
        super(cVar);
        this.f730V = c0058o;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f729U = obj;
        this.f731W |= Integer.MIN_VALUE;
        return this.f730V.w(this);
    }
}
