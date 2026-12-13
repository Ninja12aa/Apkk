package p7;

import z7.InterfaceC1572f;

/* renamed from: p7.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1088l extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15044a;

    /* renamed from: b, reason: collision with root package name */
    public int f15045b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1089m f15046c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1088l(C1089m c1089m, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.f15046c = c1089m;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f15044a = obj;
        this.f15045b |= Integer.MIN_VALUE;
        return this.f15046c.a(null, this);
    }
}
