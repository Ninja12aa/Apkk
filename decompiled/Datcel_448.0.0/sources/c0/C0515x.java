package c0;

/* renamed from: c0.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0515x extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public C0468N f9697a;

    /* renamed from: b, reason: collision with root package name */
    public Z7.d f9698b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9699c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0468N f9700d;

    /* renamed from: e, reason: collision with root package name */
    public int f9701e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0515x(C0468N c0468n, B7.c cVar) {
        super(cVar);
        this.f9700d = c0468n;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f9699c = obj;
        this.f9701e |= Integer.MIN_VALUE;
        return C0468N.d(this.f9700d, this);
    }
}
