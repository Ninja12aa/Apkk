package C0;

import c5.C0760n;

/* loaded from: classes.dex */
public final class A extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public Object f481S;

    /* renamed from: T, reason: collision with root package name */
    public T f482T;

    /* renamed from: U, reason: collision with root package name */
    public C0760n f483U;

    /* renamed from: V, reason: collision with root package name */
    public /* synthetic */ Object f484V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ T f485W;

    /* renamed from: X, reason: collision with root package name */
    public int f486X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(T t3, K4.c cVar) {
        super(cVar);
        this.f485W = t3;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f484V = obj;
        this.f486X |= Integer.MIN_VALUE;
        return T.c(this.f485W, null, this);
    }
}
