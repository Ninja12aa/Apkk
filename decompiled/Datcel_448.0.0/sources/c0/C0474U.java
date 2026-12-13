package c0;

/* renamed from: c0.U, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0474U extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public C0475V f9574a;

    /* renamed from: b, reason: collision with root package name */
    public Object f9575b;

    /* renamed from: c, reason: collision with root package name */
    public Object f9576c;

    /* renamed from: d, reason: collision with root package name */
    public C0477X f9577d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f9578e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0475V f9579f;

    /* renamed from: t, reason: collision with root package name */
    public int f9580t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0474U(C0475V c0475v, B7.c cVar) {
        super(cVar);
        this.f9579f = c0475v;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f9578e = obj;
        this.f9580t |= Integer.MIN_VALUE;
        return this.f9579f.b(null, this);
    }
}
