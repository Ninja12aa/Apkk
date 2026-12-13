package T7;

import Q7.InterfaceC0226g0;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class r extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public s f6599a;

    /* renamed from: b, reason: collision with root package name */
    public e f6600b;

    /* renamed from: c, reason: collision with root package name */
    public u f6601c;

    /* renamed from: d, reason: collision with root package name */
    public InterfaceC0226g0 f6602d;

    /* renamed from: e, reason: collision with root package name */
    public Object f6603e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f6604f;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ s f6605t;

    /* renamed from: u, reason: collision with root package name */
    public int f6606u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.f6605t = sVar;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f6604f = obj;
        this.f6606u |= Integer.MIN_VALUE;
        this.f6605t.E(null, this);
        return A7.a.f168a;
    }
}
