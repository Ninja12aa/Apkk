package c0;

import Q7.C0240t;

/* renamed from: c0.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0514w extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public Object f9691a;

    /* renamed from: b, reason: collision with root package name */
    public C0468N f9692b;

    /* renamed from: c, reason: collision with root package name */
    public C0240t f9693c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f9694d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0468N f9695e;

    /* renamed from: f, reason: collision with root package name */
    public int f9696f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0514w(C0468N c0468n, B7.c cVar) {
        super(cVar);
        this.f9695e = c0468n;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f9694d = obj;
        this.f9696f |= Integer.MIN_VALUE;
        return C0468N.b(this.f9695e, null, this);
    }
}
