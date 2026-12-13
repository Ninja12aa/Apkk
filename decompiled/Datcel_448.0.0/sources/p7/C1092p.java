package p7;

import z7.InterfaceC1572f;

/* renamed from: p7.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1092p extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15058a;

    /* renamed from: b, reason: collision with root package name */
    public int f15059b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T7.l f15060c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1092p(T7.l lVar, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.f15060c = lVar;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f15058a = obj;
        this.f15059b |= Integer.MIN_VALUE;
        return this.f15060c.a(null, this);
    }
}
