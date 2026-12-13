package T7;

import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class a extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public U7.m f6543a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f6544b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ L5.c f6545c;

    /* renamed from: d, reason: collision with root package name */
    public int f6546d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(L5.c cVar, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.f6545c = cVar;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f6544b = obj;
        this.f6546d |= Integer.MIN_VALUE;
        return this.f6545c.E(null, this);
    }
}
