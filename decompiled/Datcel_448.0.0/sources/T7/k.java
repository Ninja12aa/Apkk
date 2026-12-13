package T7;

import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class k extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public l f6575a;

    /* renamed from: b, reason: collision with root package name */
    public Object f6576b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f6577c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f6578d;

    /* renamed from: e, reason: collision with root package name */
    public int f6579e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.f6578d = lVar;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f6577c = obj;
        this.f6579e |= Integer.MIN_VALUE;
        return this.f6578d.a(null, this);
    }
}
