package f5;

import c5.U;

/* loaded from: classes.dex */
public final class A extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public B f8815S;

    /* renamed from: T, reason: collision with root package name */
    public f f8816T;

    /* renamed from: U, reason: collision with root package name */
    public D f8817U;

    /* renamed from: V, reason: collision with root package name */
    public U f8818V;

    /* renamed from: W, reason: collision with root package name */
    public Object f8819W;

    /* renamed from: X, reason: collision with root package name */
    public /* synthetic */ Object f8820X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ B f8821Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f8822Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(B b2, I4.f fVar) {
        super(fVar);
        this.f8821Y = b2;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f8820X = obj;
        this.f8822Z |= Integer.MIN_VALUE;
        this.f8821Y.collect(null, this);
        return J4.a.f2168S;
    }
}
