package c0;

/* renamed from: c0.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0512u extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public C0468N f9684a;

    /* renamed from: b, reason: collision with root package name */
    public Z7.d f9685b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9686c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0468N f9687d;

    /* renamed from: e, reason: collision with root package name */
    public int f9688e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0512u(C0468N c0468n, B7.c cVar) {
        super(cVar);
        this.f9687d = c0468n;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f9686c = obj;
        this.f9688e |= Integer.MIN_VALUE;
        return C0468N.a(this.f9687d, this);
    }
}
