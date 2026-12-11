package E0;

/* loaded from: classes.dex */
public final class c extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public d f1232S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f1233T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ d f1234U;

    /* renamed from: V, reason: collision with root package name */
    public int f1235V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, K4.c cVar) {
        super(cVar);
        this.f1234U = dVar;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f1233T = obj;
        this.f1235V |= Integer.MIN_VALUE;
        return this.f1234U.a(null, this);
    }
}
