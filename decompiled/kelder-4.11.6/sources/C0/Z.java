package C0;

/* loaded from: classes.dex */
public final class Z extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public C0041b0 f598S;

    /* renamed from: T, reason: collision with root package name */
    public V f599T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f600U;

    /* renamed from: V, reason: collision with root package name */
    public /* synthetic */ Object f601V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ C0041b0 f602W;

    /* renamed from: X, reason: collision with root package name */
    public int f603X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(C0041b0 c0041b0, K4.c cVar) {
        super(cVar);
        this.f602W = c0041b0;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f601V = obj;
        this.f603X |= Integer.MIN_VALUE;
        return this.f602W.a(null, this);
    }
}
