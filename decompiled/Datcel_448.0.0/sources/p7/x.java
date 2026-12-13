package p7;

import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class x extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15093a;

    /* renamed from: b, reason: collision with root package name */
    public int f15094b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1089m f15095c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(C1089m c1089m, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.f15095c = c1089m;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f15093a = obj;
        this.f15094b |= Integer.MIN_VALUE;
        return this.f15095c.a(null, this);
    }
}
