package c0;

import java.io.Serializable;

/* renamed from: c0.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0458D extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public Object f9497a;

    /* renamed from: b, reason: collision with root package name */
    public Object f9498b;

    /* renamed from: c, reason: collision with root package name */
    public Serializable f9499c;

    /* renamed from: d, reason: collision with root package name */
    public kotlin.jvm.internal.r f9500d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f9501e;

    /* renamed from: f, reason: collision with root package name */
    public int f9502f;

    /* renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f9503t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ C0468N f9504u;

    /* renamed from: v, reason: collision with root package name */
    public int f9505v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0458D(C0468N c0468n, B7.c cVar) {
        super(cVar);
        this.f9504u = c0468n;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f9503t = obj;
        this.f9505v |= Integer.MIN_VALUE;
        return C0468N.f(this.f9504u, false, this);
    }
}
