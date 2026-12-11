package f5;

/* renamed from: f5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1326b extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public e5.r f8833S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f8834T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C1327c f8835U;

    /* renamed from: V, reason: collision with root package name */
    public int f8836V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1326b(C1327c c1327c, K4.c cVar) {
        super(cVar);
        this.f8835U = c1327c;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f8834T = obj;
        this.f8836V |= Integer.MIN_VALUE;
        return this.f8835U.c(null, this);
    }
}
