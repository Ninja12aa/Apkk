package c0;

import z7.InterfaceC1572f;

/* renamed from: c0.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0509r extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f9675a;

    /* renamed from: b, reason: collision with root package name */
    public int f9676b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0510s f9677c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0509r(C0510s c0510s, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.f9677c = c0510s;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f9675a = obj;
        this.f9676b |= Integer.MIN_VALUE;
        return this.f9677c.a(null, this);
    }
}
