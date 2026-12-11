package C0;

/* renamed from: C0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0054k extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public C0058o f651S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f652T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C0058o f653U;

    /* renamed from: V, reason: collision with root package name */
    public int f654V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0054k(C0058o c0058o, K4.c cVar) {
        super(cVar);
        this.f653U = c0058o;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f652T = obj;
        this.f654V |= Integer.MIN_VALUE;
        return this.f653U.q(this);
    }
}
