package O0;

import S0.i0;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final q f4918a;

    /* renamed from: b, reason: collision with root package name */
    public final W0.n f4919b;

    /* renamed from: c, reason: collision with root package name */
    public final i0 f4920c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f4921d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f4922e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f4923f;

    public r(s sVar, w wVar, int i9, InterfaceC0193d interfaceC0193d) {
        this.f4923f = sVar;
        this.f4919b = new W0.n(h.e.i(i9, "ExoPlayer:RtspMediaPeriod:RtspLoaderWrapper "));
        i0 i0Var = new i0(sVar.f4933a, null, null);
        this.f4920c = i0Var;
        this.f4918a = new q(sVar, wVar, i9, i0Var, interfaceC0193d);
        i0Var.f6082f = sVar.f4935c;
    }

    public final void a() {
        if (this.f4921d) {
            return;
        }
        this.f4918a.f4915b.f4850w = true;
        this.f4921d = true;
        s.a(this.f4923f);
    }
}
