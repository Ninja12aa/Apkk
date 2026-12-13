package T7;

import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class h extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6562a;

    /* renamed from: b, reason: collision with root package name */
    public int f6563b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f6564c;

    /* renamed from: d, reason: collision with root package name */
    public Object f6565d;

    /* renamed from: e, reason: collision with root package name */
    public e f6566e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.f6564c = iVar;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f6562a = obj;
        this.f6563b |= Integer.MIN_VALUE;
        return this.f6564c.E(null, this);
    }
}
