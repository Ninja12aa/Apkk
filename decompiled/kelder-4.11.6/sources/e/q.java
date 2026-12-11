package e;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final S0.e f8493a;

    /* renamed from: b, reason: collision with root package name */
    public final G4.s f8494b;

    /* renamed from: c, reason: collision with root package name */
    public final G4.s f8495c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f8496d;

    /* renamed from: e, reason: collision with root package name */
    public S0.c f8497e;

    /* renamed from: f, reason: collision with root package name */
    public final r f8498f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f8499g;

    public q(r rVar, S0.e eVar) {
        boolean isEnabled = rVar.isEnabled();
        this.f8493a = eVar;
        G4.s sVar = G4.s.f1729S;
        this.f8494b = sVar;
        this.f8495c = sVar;
        this.f8496d = isEnabled;
        this.f8498f = rVar;
        this.f8499g = true;
    }

    public final void a() {
        S0.c cVar = this.f8497e;
        if (cVar == null || !cVar.f3010c.remove(this)) {
            return;
        }
        S0.g gVar = cVar.f3009b;
        gVar.getClass();
        if (equals(gVar.f3021f)) {
            if (gVar.f3022g == -1) {
                this.f8498f.handleOnBackCancelled();
            }
            gVar.f3021f = null;
            gVar.f3022g = 0;
            gVar.f3023h = null;
        }
        gVar.f3019d.remove(this);
        gVar.f3020e.remove(this);
        this.f8497e = null;
        gVar.b();
    }

    public final void b(boolean z2) {
        S0.g gVar;
        this.f8499g = z2;
        boolean z6 = z2 && this.f8498f.isEnabled();
        if (this.f8496d == z6) {
            return;
        }
        this.f8496d = z6;
        S0.c cVar = this.f8497e;
        if (cVar == null || (gVar = cVar.f3009b) == null) {
            return;
        }
        gVar.b();
    }
}
