package u;

import B.C0015f0;
import B.C0028p;
import D.AbstractC0097o;
import D.InterfaceC0110v;

/* loaded from: classes.dex */
public final class L extends AbstractC0097o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11885a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.concurrent.futures.k f11886b;

    public /* synthetic */ L(int i5, androidx.concurrent.futures.k kVar) {
        this.f11885a = i5;
        this.f11886b = kVar;
    }

    @Override // D.AbstractC0097o
    public final void a(int i5) {
        switch (this.f11885a) {
            case 0:
                this.f11886b.d(new C0015f0("Capture request is cancelled because camera is closed", null));
                break;
            default:
                androidx.concurrent.futures.k kVar = this.f11886b;
                if (kVar != null) {
                    kVar.d(new C0028p("Camera is closed", 0));
                    break;
                }
                break;
        }
    }

    @Override // D.AbstractC0097o
    public final void b(int i5, InterfaceC0110v interfaceC0110v) {
        switch (this.f11885a) {
            case 0:
                this.f11886b.b(null);
                break;
            default:
                androidx.concurrent.futures.k kVar = this.f11886b;
                B5.a.b("FocusMeteringControl", "triggerAePrecapture: triggering capture request completed");
                kVar.b(null);
                break;
        }
    }

    @Override // D.AbstractC0097o
    public final void c(int i5, D.r rVar) {
        switch (this.f11885a) {
            case 0:
                this.f11886b.d(new C0015f0("Capture request failed with reason ".concat("ERROR"), null));
                break;
            default:
                this.f11886b.d(new C0028p(2));
                break;
        }
    }
}
