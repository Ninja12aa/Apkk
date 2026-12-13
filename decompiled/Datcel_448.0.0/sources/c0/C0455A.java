package c0;

import z7.InterfaceC1572f;

/* renamed from: c0.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0455A extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public C0468N f9483a;

    /* renamed from: b, reason: collision with root package name */
    public AbstractC0495h0 f9484b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9485c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f9486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0468N f9487e;

    /* renamed from: f, reason: collision with root package name */
    public int f9488f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0455A(C0468N c0468n, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.f9487e = c0468n;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f9486d = obj;
        this.f9488f |= Integer.MIN_VALUE;
        return C0468N.e(this.f9487e, false, this);
    }
}
