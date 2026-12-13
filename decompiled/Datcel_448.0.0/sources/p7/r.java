package p7;

import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class r extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15066a;

    /* renamed from: b, reason: collision with root package name */
    public int f15067b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1089m f15068c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C1089m c1089m, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.f15068c = c1089m;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f15066a = obj;
        this.f15067b |= Integer.MIN_VALUE;
        return this.f15068c.a(null, this);
    }
}
