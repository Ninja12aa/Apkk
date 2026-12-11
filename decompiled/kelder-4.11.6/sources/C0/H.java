package C0;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class H extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public Object f522S;

    /* renamed from: T, reason: collision with root package name */
    public Object f523T;

    /* renamed from: U, reason: collision with root package name */
    public Serializable f524U;

    /* renamed from: V, reason: collision with root package name */
    public kotlin.jvm.internal.u f525V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f526W;

    /* renamed from: X, reason: collision with root package name */
    public int f527X;

    /* renamed from: Y, reason: collision with root package name */
    public /* synthetic */ Object f528Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ T f529Z;

    /* renamed from: a0, reason: collision with root package name */
    public int f530a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(T t3, K4.c cVar) {
        super(cVar);
        this.f529Z = t3;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f528Y = obj;
        this.f530a0 |= Integer.MIN_VALUE;
        return T.f(this.f529Z, false, this);
    }
}
