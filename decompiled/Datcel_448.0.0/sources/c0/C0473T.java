package c0;

/* renamed from: c0.T, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0473T extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public C0475V f9568a;

    /* renamed from: b, reason: collision with root package name */
    public C0470P f9569b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9570c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f9571d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0475V f9572e;

    /* renamed from: f, reason: collision with root package name */
    public int f9573f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0473T(C0475V c0475v, B7.c cVar) {
        super(cVar);
        this.f9572e = c0475v;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f9571d = obj;
        this.f9573f |= Integer.MIN_VALUE;
        return this.f9572e.a(null, this);
    }
}
