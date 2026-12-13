package T7;

/* loaded from: classes.dex */
public final class b extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public S7.r f6547a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f6548b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f6549c;

    /* renamed from: d, reason: collision with root package name */
    public int f6550d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, B7.c cVar2) {
        super(cVar2);
        this.f6549c = cVar;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f6548b = obj;
        this.f6550d |= Integer.MIN_VALUE;
        return this.f6549c.a(null, this);
    }
}
