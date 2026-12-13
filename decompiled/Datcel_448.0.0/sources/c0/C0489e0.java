package c0;

/* renamed from: c0.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0489e0 extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public Z7.d f9619a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9620b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9621c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0493g0 f9622d;

    /* renamed from: e, reason: collision with root package name */
    public int f9623e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0489e0(C0493g0 c0493g0, B7.c cVar) {
        super(cVar);
        this.f9622d = c0493g0;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f9621c = obj;
        this.f9623e |= Integer.MIN_VALUE;
        return this.f9622d.c(null, this);
    }
}
