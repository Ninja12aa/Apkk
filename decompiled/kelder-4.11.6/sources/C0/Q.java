package C0;

/* loaded from: classes.dex */
public final class Q extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public kotlin.jvm.internal.t f560S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f561T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ T f562U;

    /* renamed from: V, reason: collision with root package name */
    public int f563V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(T t3, K4.c cVar) {
        super(cVar);
        this.f562U = t3;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f561T = obj;
        this.f563V |= Integer.MIN_VALUE;
        return this.f562U.j(null, false, this);
    }
}
