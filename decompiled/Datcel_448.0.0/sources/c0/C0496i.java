package c0;

/* renamed from: c0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0496i extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public J5.B f9635a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f9636b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J5.B f9637c;

    /* renamed from: d, reason: collision with root package name */
    public int f9638d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0496i(J5.B b9, B7.c cVar) {
        super(cVar);
        this.f9637c = b9;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f9636b = obj;
        this.f9638d |= Integer.MIN_VALUE;
        return this.f9637c.p(this);
    }
}
