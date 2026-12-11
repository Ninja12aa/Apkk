package C0;

/* renamed from: C0.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0063u extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public /* synthetic */ Object f732S;

    /* renamed from: T, reason: collision with root package name */
    public int f733T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C0064v f734U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0063u(C0064v c0064v, I4.f fVar) {
        super(fVar);
        this.f734U = c0064v;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f732S = obj;
        this.f733T |= Integer.MIN_VALUE;
        return this.f734U.emit(null, this);
    }
}
