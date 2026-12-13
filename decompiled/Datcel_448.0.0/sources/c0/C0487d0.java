package c0;

/* renamed from: c0.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0487d0 extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public Object f9610a;

    /* renamed from: b, reason: collision with root package name */
    public Z7.d f9611b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9612c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0493g0 f9613d;

    /* renamed from: e, reason: collision with root package name */
    public int f9614e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0487d0(C0493g0 c0493g0, B7.c cVar) {
        super(cVar);
        this.f9613d = c0493g0;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f9612c = obj;
        this.f9614e |= Integer.MIN_VALUE;
        return this.f9613d.b(null, this);
    }
}
